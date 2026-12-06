package com.captrojo.crwg.util.func;

@FunctionalInterface
public interface TriArgIntProvider<A, B, C> {
	@SuppressWarnings("rawtypes")
	public static TriArgIntProvider createDefaultIfNecessary(
		final int i, final TriArgIntProvider prov
	) {
		if (prov != null) {
			return prov;
		}
		return (Object a, Object b, Object c) -> {
			return i;
		};
	}

	int getInt(A a, B b, C c);
}
