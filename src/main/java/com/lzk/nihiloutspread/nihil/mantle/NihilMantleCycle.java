package com.lzk.nihiloutspread.nihil.mantle;

public final class NihilMantleCycle {
	public static final int TOTAL_CYCLE;
	public static final int TRANSITION_TICKS = 1800;

	static {
		int total = 0;
		for (NihilMantle m : NihilMantle.values())
			total += m.duration;
		TOTAL_CYCLE = total;
	}

	private NihilMantleCycle() {
	}

	public static MantleWeights weightsAt(int localTime) {
		int t = Math.floorMod(localTime, TOTAL_CYCLE);

		int accum = 0;
		for (NihilMantle mantle : NihilMantle.values()) {
			int end = accum + mantle.duration;
			if (t < end) {
				return slotWeights(t - accum, mantle);
			}
			accum = end;
		}
		return MantleWeights.full(NihilMantle.BLUE_MOON);
	}

	public static int middleOf(NihilMantle mantle) {
		int accum = 0;
		for (NihilMantle m : NihilMantle.values()) {
			if (m == mantle)
				return accum + m.duration / 2;
			accum += m.duration;
		}
		return 0;
	}

	public static int startOf(NihilMantle mantle) {
		int accum = 0;
		for (NihilMantle m : NihilMantle.values()) {
			if (m == mantle)
				return accum;
			accum += m.duration;
		}
		return 0;
	}

	private static MantleWeights slotWeights(int slotTime, NihilMantle mantle) {
		int duration = mantle.duration;
		int half = Math.min(TRANSITION_TICKS, duration / 2) / 2;

		if (slotTime < half) {
			float f = slotTime / (float) half;
			return MantleWeights.blend(
					mantle.previous(), 0.5F - 0.5F * f,
					mantle, 0.5F + 0.5F * f);
		}
		if (slotTime > duration - half) {
			float f = (duration - slotTime) / (float) half;
			return MantleWeights.blend(
					mantle, 0.5F + 0.5F * f,
					mantle.next(), 0.5F - 0.5F * f);
		}
		return MantleWeights.full(mantle);
	}

	public record MantleWeights(float soul, float blood, float gaze) {
		public static MantleWeights full(NihilMantle mantle) {
			return new MantleWeights(
					mantle == NihilMantle.BLUE_MOON ? 1 : 0,
					mantle == NihilMantle.RED_MOON ? 1 : 0,
					mantle == NihilMantle.ECLIPSE ? 1 : 0);
		}

		public static MantleWeights blend(NihilMantle a, float aw, NihilMantle b, float bw) {
			float soul = 0, blood = 0, gaze = 0;
			if (a == NihilMantle.BLUE_MOON)
				soul += aw;
			else if (a == NihilMantle.RED_MOON)
				blood += aw;
			else
				gaze += aw;

			if (b == NihilMantle.BLUE_MOON)
				soul += bw;
			else if (b == NihilMantle.RED_MOON)
				blood += bw;
			else
				gaze += bw;

			return new MantleWeights(soul, blood, gaze);
		}

		public NihilMantle dominant() {
			if (gaze > soul && gaze > blood)
				return NihilMantle.ECLIPSE;
			if (blood > soul)
				return NihilMantle.RED_MOON;
			return NihilMantle.BLUE_MOON;
		}
	}
}