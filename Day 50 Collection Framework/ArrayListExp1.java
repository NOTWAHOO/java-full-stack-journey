

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {
		// Create a container which will hold something (Objects)
		
		ArrayList<String> learners = new ArrayList<String>();
		// Storing the data
		learners.add(" Stephen ");
		learners.add(" Akash ");
		learners.add(" Sam ");
		learners.add(" Stephen ");
		learners.add(" Annish ");
		learners.add(" Asha ");
		learners.add( null);
		learners.add( null );
		//read the data from container / arraylist
		System.out.println(learners);
	}

}
