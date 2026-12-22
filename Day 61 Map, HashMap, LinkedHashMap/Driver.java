import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {

	public static void main(String[] args) 
	{
		Set<String> set = new HashSet<String>();	//HashMap
		set.add("xyz");	//hashmap --> key = xyz , value ? --> dummy value
		System.out.println();
		
		// Storing Key (Key will be unique) and Value (can be duplicate)
		Map <String, String> map  = new HashMap<String , String>();	//default capacity --> 16
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "Gandhinagar1");
		map.put("GJ", "Gandhinagar1");
		map.put("PB", "CG");
		map.put("HR", "CG");
		
		System.out.println(map);
	}

}
