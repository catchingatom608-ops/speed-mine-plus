package com.catchingatom608.speedmineplus.settings;

import net.minecraft.block.Block;

/**
 * One "block -> haste level" exception.
 */
public class BlockHasteEntry {
    public final Block block;
    public int level;

    public BlockHasteEntry(Block block, int level) {
        this.block = block;
        this.level = level;
    }
}
