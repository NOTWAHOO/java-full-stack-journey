import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver1 {
	public static void main(String[] args) {
		//	Storage
		List<String> list = new ArrayList<String>();
		
		list.add("BLR");
		list.add("CH");
		list.add("Hyderabad");
		list.add("Mumbai");
		list.add("Ahmedabad");
		list.add("Mysore");
		
		// Processing --> bussiness logic
		for(String city : list)
		{
			if (city.startsWith("M"))
			{
				System.out.println(city);
			}
		}
		// java 8 onwards --> Stream API (introduce)
		Stream<String> stream = list.stream();
		
		// Transformed all the element to lower case
		
		Stream<String> transformedStream = stream.map(city -> city.toLowerCase());
		
		// find the city start with "m"
		Stream<String> filteredStream = transformedStream.filter(c -> c.startsWith("m"));
		
		List<String> result = filteredStream.collect(Collectors.toList());
		System.out.println(result);
		
	}
}
