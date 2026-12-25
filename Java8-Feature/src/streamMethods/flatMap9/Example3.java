package streamMethods.flatMap9;

import java.util.function.Supplier;
import java.util.stream.Stream;

public class Example3 {

	public static void main(String[] args) {

		Stream<String> stringStream = Stream.of("A", "B", "C", "D");

		stringStream.forEach(a -> System.out.println(a));

		//Stream<String> stringStream2 = stringStream;
		//stringStream2.forEach(a -> System.out.println(a)); //error

		Supplier<Stream<String>> streamSupplier = () -> Stream.of("A", "B", "C", "D");
		
		streamSupplier.get().forEach(a -> System.out.println(a));

		// Error not throws because each time get() creates new stream.
		streamSupplier.get().forEach(a -> System.out.println(a));

	}

}
