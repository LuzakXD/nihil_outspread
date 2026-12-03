package com.lzk.nihiloutspread.nihil.mantle;

import net.minecraft.network.chat.Component;

public enum NihilMantle {
	BLUE_MOON(16800, "soul"),
	RED_MOON(12000, "blood"),
	ECLIPSE(9600, "gaze");

	public final int duration;
	private final String literal;

	NihilMantle(int duration, String literal) {
		this.duration = duration;
		this.literal = literal;
	}

	public String getLiteral() {
		return literal;
	}

	public String getTranslationKey() {
		return "mantle.nihil_outspread." + literal;
	}

	public Component getDisplayName() {
		return Component.translatable(getTranslationKey());
	}

	public NihilMantle next() {
		return values()[(ordinal() + 1) % values().length];
	}

	public NihilMantle previous() {
		return values()[(ordinal() - 1 + values().length) % values().length];
	}

	public static NihilMantle fromLiteral(String literal) {
		for (NihilMantle m : values()) {
			if (m.literal.equalsIgnoreCase(literal))
				return m;
		}
		return null;
	}
}