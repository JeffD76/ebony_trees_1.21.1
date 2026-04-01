package net.jeffd76.ebonytrees.worldgen.tree.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.jeffd76.ebonytrees.worldgen.tree.ModTrunkPlacerTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class EbonyTrunkPlacer extends TrunkPlacer {

    public static final MapCodec<EbonyTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(inst ->
            trunkPlacerParts(inst)
                    .and(Codec.BOOL.fieldOf("isWorldGen").forGetter(p -> p.isWorldGen))
                    .apply(inst, EbonyTrunkPlacer::new));

    // ==================== CONSTANTS ====================
    private static final float BUTTRESS_CHANCE = 0.85f;
    private static final float ROOT_CHANCE = 0.9f;
    private static final float CROWN_BUTTRESS_CHANCE = 0.7f;
    private static final float ROOT_CONTINUATION_BASE = 0.95f;
    private static final float ROOT_DIRECTION_CHANGE_CHANCE = 0.4f;
    private static final float ROOT_DOWNWARD_CHANCE = 0.2f;

    private static final int MAX_ROOT_SEGMENTS = 6;
    private static final int CROWN_BUTTRESS_OFFSET = 1;

    private static final Direction[] HORIZONTAL_DIRECTIONS = {
            Direction.NORTH,
            Direction.SOUTH,
            Direction.EAST,
            Direction.WEST
    };

    private final boolean isWorldGen;

    public EbonyTrunkPlacer(int pBaseHeight, int pHeightRandA, int pHeightRandB, boolean isWorldGen) {
        super(pBaseHeight, pHeightRandA, pHeightRandB);
        this.isWorldGen = isWorldGen;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTrunkPlacerTypes.EBONY_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader pLevel, BiConsumer<BlockPos, BlockState> pBlockSetter,
                                                            RandomSource pRandom, int pFreeTreeHeight, BlockPos pPos, TreeConfiguration pConfig) {
        setDirtAt(pLevel, pBlockSetter, pRandom, pPos.below(), pConfig);

        // Calculate tree dimensions
        int height = getTreeHeight(pRandom);
        int crownButtressStart = height - CROWN_BUTTRESS_OFFSET;

        // Determine features
        boolean hasRoots = pRandom.nextFloat() < ROOT_CHANCE && isWorldGen;
        boolean hasButtresses = pRandom.nextFloat() < BUTTRESS_CHANCE;
        boolean hasCrownButtresses = pRandom.nextFloat() < CROWN_BUTTRESS_CHANCE;

        // Build roots
        if (hasRoots) {
            addArsStyleRoots(pLevel, pRandom, pPos, pBlockSetter, pConfig);
        }

        // Build trunk
        for (int i = 0; i < height; i++) {
            BlockPos currentPos = pPos.above(i);
            placeLog(pLevel, pBlockSetter, pRandom, currentPos, pConfig);

            if (hasButtresses && i == 0) {
                addButtressStructure(pLevel, pBlockSetter, pRandom, currentPos, pConfig, true);
            }
            if (hasCrownButtresses && i == crownButtressStart) {
                addButtressStructure(pLevel, pBlockSetter, pRandom, currentPos, pConfig, false);
            }
        }

        // Generate branches
        List<FoliagePlacer.FoliageAttachment> attachments = new ArrayList<>();
        BlockPos branchOrigin = pPos.above(crownButtressStart + 1);

        int maxRise = 0; // Track highest branch tip
        boolean swapLengths = pRandom.nextBoolean();
        int northSouthLength = swapLengths ? 2 : 3;
        int eastWestLength = swapLengths ? 3 : 2;

        for (Direction direction : HORIZONTAL_DIRECTIONS) {
            int branchLength = (direction == Direction.NORTH || direction == Direction.SOUTH)
                    ? northSouthLength
                    : eastWestLength;

            Direction.Axis branchAxis = direction.getAxis();

            // Place horizontal logs
            for (int i = 1; i <= branchLength; i++) {
                BlockPos logPos = branchOrigin.relative(direction, i);
                placeLogWithAxis(pLevel, pBlockSetter, pRandom, logPos, pConfig, branchAxis);
            }

            // Add diagonal steps at the end
            int rise = 1 + pRandom.nextInt(2);
            maxRise = Math.max(maxRise, rise); // Track maximum rise
            for (int i = 1; i <= rise; i++) {
                BlockPos logPos = branchOrigin.relative(direction, branchLength + i).above(i);
                placeLogWithAxis(pLevel, pBlockSetter, pRandom, logPos, pConfig, branchAxis);
            }

            attachments.add(new FoliagePlacer.FoliageAttachment(
                    branchOrigin.relative(direction, branchLength + rise).above(rise), 0, false));
        }

// Extend trunk up to match highest branch tip
        for (int i = 1; i <= maxRise; i++) {
            placeLog(pLevel, pBlockSetter, pRandom, branchOrigin.above(i), pConfig);
        }

        // Add foliage attachments along trunk extension to connect canopy
        for (int i = 1; i <= maxRise; i++) {
            attachments.add(new FoliagePlacer.FoliageAttachment(branchOrigin.above(i), 0, false));
        }

        if (attachments.isEmpty()) {
            attachments.add(new FoliagePlacer.FoliageAttachment(pPos.above(height - 2), 0, false));
        }

        return attachments;
    }

    // ==================== LOG PLACEMENT ====================
    private void placeLogWithAxis(LevelSimulatedReader pLevel, BiConsumer<BlockPos, BlockState> pBlockSetter,
                                  RandomSource pRandom, BlockPos pos, TreeConfiguration pConfig, Direction.Axis axis) {
        if (!pLevel.isStateAtPosition(pos, BlockBehaviour.BlockStateBase::canBeReplaced)) return;

        BlockState logState = pConfig.trunkProvider.getState(pRandom, pos);
        if (axis != null && logState.hasProperty(RotatedPillarBlock.AXIS)) {
            logState = logState.setValue(RotatedPillarBlock.AXIS, axis);
        }
        pBlockSetter.accept(pos, logState);
    }

    // ==================== ROOT SYSTEM ====================
    private void addArsStyleRoots(LevelSimulatedReader pLevel, RandomSource pRandom, BlockPos pPos,
                                  BiConsumer<BlockPos, BlockState> pBlockSetter, TreeConfiguration pConfig) {
        if (pRandom.nextFloat() >= 0.9f) return;

        BlockPos rootPos = pPos.below();
        if (!isValidForRoot(pLevel, rootPos)) return;

        placeLog(pLevel, pBlockSetter, pRandom, rootPos, pConfig);

        for (Direction direction : HORIZONTAL_DIRECTIONS) {
            if (pRandom.nextFloat() < 0.85f) {
                placeWindingRoot(pLevel, pRandom, rootPos.relative(direction), pBlockSetter, pConfig, direction);
            }
        }

        for (int i = 0; i < HORIZONTAL_DIRECTIONS.length; i++) {
            if (pRandom.nextFloat() < 0.75f) {
                Direction dir1 = HORIZONTAL_DIRECTIONS[i];
                Direction dir2 = HORIZONTAL_DIRECTIONS[(i + 1) % HORIZONTAL_DIRECTIONS.length];
                BlockPos diagonalPos = rootPos.relative(dir1).relative(dir2);
                if (isValidForRoot(pLevel, diagonalPos)) {
                    placeWindingRoot(pLevel, pRandom, diagonalPos, pBlockSetter, pConfig, dir1);
                }
            }
        }

        for (int i = 0; i < 2 + pRandom.nextInt(2) && isValidForRoot(pLevel, rootPos.below()); i++) {
            rootPos = rootPos.below();
            placeLog(pLevel, pBlockSetter, pRandom, rootPos, pConfig);
        }
    }

    private void placeWindingRoot(LevelSimulatedReader pLevel, RandomSource pRandom, BlockPos startPos,
                                  BiConsumer<BlockPos, BlockState> pBlockSetter, TreeConfiguration pConfig, Direction initialDirection) {
        if (!isValidForRoot(pLevel, startPos)) return;

        placeLogWithAxis(pLevel, pBlockSetter, pRandom, startPos, pConfig, initialDirection.getAxis());

        BlockPos currentPos = startPos;
        Direction currentDirection = initialDirection;

        for (int segment = 0; segment < MAX_ROOT_SEGMENTS; segment++) {
            if (pRandom.nextFloat() >= ROOT_CONTINUATION_BASE - segment * 0.15f) break;

            if (pRandom.nextFloat() < ROOT_DIRECTION_CHANGE_CHANCE) {
                currentDirection = pRandom.nextBoolean() ?
                        currentDirection.getCounterClockWise() : currentDirection.getClockWise();
            }

            currentPos = currentPos.relative(currentDirection);

            if (pRandom.nextFloat() < ROOT_DOWNWARD_CHANCE && isValidForRoot(pLevel, currentPos.below())) {
                currentPos = currentPos.below();
            }

            if (!isValidForRoot(pLevel, currentPos)) break;
            placeLogWithAxis(pLevel, pBlockSetter, pRandom, currentPos, pConfig, currentDirection.getAxis());
        }
    }

    private boolean isValidForRoot(LevelSimulatedReader pLevel, BlockPos pos) {
        return pLevel.isStateAtPosition(pos, state ->
                state.canBeReplaced() ||
                        state.is(BlockTags.DIRT) ||
                        state.is(BlockTags.SAND));
    }

    // ==================== BUTTRESS SYSTEM ====================
    private void addButtressStructure(LevelSimulatedReader pLevel, BiConsumer<BlockPos, BlockState> pBlockSetter,
                                      RandomSource pRandom, BlockPos pPos, TreeConfiguration pConfig, boolean upward) {
        for (Direction direction : HORIZONTAL_DIRECTIONS) {
            if (pRandom.nextFloat() < BUTTRESS_CHANCE) {
                int buttressSize = 1 + pRandom.nextInt(3);
                BlockPos buttressBasePos = pPos.relative(direction);
                for (int i = 0; i < buttressSize; i++) {
                    BlockPos buttressPos = upward ? buttressBasePos.above(i) : buttressBasePos.below(i);
                    placeLog(pLevel, pBlockSetter, pRandom, buttressPos, pConfig);
                }
            }
        }
    }
}