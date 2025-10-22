import java.util.EnumMap;
import java.util.Map;

public class Test {
	
	public enum Days
	{
		 Monday, Tuesday, Wednesday, Thursday  
	};

	public static void main(String[] args) {
		
		EnumMap<Days,String> Em=new EnumMap<Days,String>(Days.class);
		
		Em.put(Days.Monday,"1");
		Em.put(Days.Tuesday,"2");
		Em.put(Days.Wednesday,"3");
		Em.put(Days.Thursday,"4");
		
		for(Map.Entry m:Em.entrySet())
		{
			System.out.println(m.getKey()+" "+m.getValue());
		}
		
		
	}

}
