import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {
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
		List<String> result = list.stream().filter(city -> city.startsWith("M")).collect(Collectors.toList());
		System.out.println(result);
		
	}
}
