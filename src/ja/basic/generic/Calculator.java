package ja.basic.generic;

public class Calculator<T extends Number> {
	public double add(T a, T b) {
		return a.doubleValue() + b.doubleValue();
	}

	public static <T extends Number> double subtract(T a, T b) {
		return a.doubleValue() - b.doubleValue();
	}
}
