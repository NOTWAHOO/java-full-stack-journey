

public class Driver {

	public static void main(String[] args) {
		// Store the price --> container(box) which holds integer value
		int price [] = {422,46848,5498,100,500,600,800,999,714};
		
		// Process --> find the price value above 1000
		for (int index = 0; index < price.length; index++)
		{	
			int currentPrice = price[index];
			//System.out.println(" Current Price is : " +currentPrice);
			
			if(currentPrice > 1000)
			{
				System.out.println(currentPrice);
			}
		}
	}

}
