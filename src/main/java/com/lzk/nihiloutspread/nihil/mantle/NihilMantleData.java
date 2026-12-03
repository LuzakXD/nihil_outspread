package com.lzk.nihiloutspread.nihil.mantle;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class NihilMantleData extends SavedData {
	private static final String DATA_NAME = "nihil_mantle_cycle";

	private int localTime = 0;

	public int getLocalTime() {
		return localTime;
	}

	public void setLocalTime(int t) {
		this.localTime = Math.floorMod(t, NihilMantleCycle.TOTAL_CYCLE);
		setDirty();
	}

	public void tickPassive() {
		this.localTime = Math.floorMod(this.localTime + 1, NihilMantleCycle.TOTAL_CYCLE);
	}

	public int advance(int ticks) {
		setLocalTime(localTime + ticks);
		return localTime;
	}

	@Override
	public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
		tag.putInt("LocalTime", localTime);
		return tag;
	}

	public static NihilMantleData load(CompoundTag tag, HolderLookup.Provider registries) {
		NihilMantleData data = new NihilMantleData();
		data.localTime = Math.floorMod(tag.getInt("LocalTime"), NihilMantleCycle.TOTAL_CYCLE);
		return data;
	}

	public static NihilMantleData get(MinecraftServer server) {
		return server.overworld().getDataStorage().computeIfAbsent(
				new SavedData.Factory<>(NihilMantleData::new, NihilMantleData::load),
				DATA_NAME);
	}
}