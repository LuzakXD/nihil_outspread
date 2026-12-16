package com.lzk.nihiloutspread.blocks.e;

import net.minecraft.util.StringRepresentable;

public enum TriplePlantPart implements StringRepresentable {
	BOTTOM("bottom"), MIDDLE("middle"), TOP("top");

	private final String name;

	TriplePlantPart(String name) {
		this.name = name;
	}

	@Override
	public String getSerializedName() {
		return this.name;
	}
}