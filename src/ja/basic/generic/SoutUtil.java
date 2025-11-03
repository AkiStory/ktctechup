package ja.basic.generic;

import java.util.List;

//메소드에 제네릭을 써서 어떤 타입이 오든 출력하는 유틸리티 함수
public class SoutUtil {
	public static <T> void print(T[] array) { // 반환 타입 앞에 <>를 적어야 함
		for (T element : array) {
			System.out.println(element);
		}
	}

	public static <T> void print(List<?> list) {
		for (Object element : list) {
			System.out.println(element);
		}
	}
}
