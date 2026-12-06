package com.captrojo.crwg.util.func;

@FunctionalInterface
public interface TriArgFloatProvider<A, B, C> {
	@SuppressWarnings("rawtypes")
	public static TriArgFloatProvider createDefaultIfNecessary(
		final float f, final TriArgFloatProvider prov
	) {
		if (prov != null) {
			return prov;
		}
		return (Object a, Object b, Object c) -> {
			return f;
		};
	}

	float getFloat(A a, B b, C c);
}
