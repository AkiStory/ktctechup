package ja.basic.generic;

import java.util.ArrayList;
import java.util.List;

public class GenericMain {
	static void main(String[] args) {
		// Generic => 타입을 외부에서 정해서 사용한다. <Type>
		// <T> , <E> , <K,V> => <TYPE> => ReferenceType만
		// 타입을 미리 정하지 않고, 나중에 정해서 사용할 수 있는 문법
		// 클래스, 메서드, 인터페이스에 적용 가능 + 컬렉션
		List<String> drinks = List.of("콜라", "사이다", "환타");

		// for (int i = 0; i < drinks.size(); i++){
		// 	String drink = drinks.get(i);
		// 	System.out.println(drink);
		// }
		List<Person> persons = List.of(
			new Person("민수", 30),
			new Person("철수", 22),
			new Person("진수", 25)
		);

		for (Person person : persons) {
			System.out.println(person.name() + ", " + person.age());
		}

		var box1 = new Box<>("철수");
		var box2 = new Box<>(3);

		var nameBoxes = new ArrayList<Box<String>>();
		nameBoxes.add(new Box<>("철수"));
		nameBoxes.add(new Box<>("진수"));

		var quantityBoxes = new ArrayList<Box<Integer>>();
		quantityBoxes.add(new Box<>(1));
		quantityBoxes.add(new Box<>(3));

		SoutUtil.print(nameBoxes.toArray());
		SoutUtil.print(quantityBoxes.toArray());

		var result1 = new Calculator<Integer>().add(1, 2);
		var result2 = Calculator.subtract(1, 2);
		System.out.println(result1);
		System.out.println(result2);

		// Generic에도 Object같은 슈퍼가 존재
		// 와일드카드 <?>
		// 타입스크립트 any
		List<Double> doubleList = List.of(1.1, 2.2, 3.3);
		List<String> stringList = List.of("a", "b", "c");
		SoutUtil.print(doubleList);
		SoutUtil.print(stringList);
	}
}
