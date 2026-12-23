package collectionframework;
import java.util.LinkedHashMap;
import java.util.Map;
public class linkedhashmap1{
	public static void main(String[] args) {
		LinkedHashMap <Integer,String> s=new LinkedHashMap<>();
		s.put(101,"jaya");
		s.put(102, "sara");
		s.put(103, "riya");
		s.put(104, "priya");
		System.out.println(s);
		System.out.println(s.containsKey(101));
		System.out.println(s.containsValue("sara"));
		s.remove(104);
		System.out.println(s);
		s.remove("jaya");
		System.out.println(s);
		System.out.println(s.size());
		s.replace(101, "diya");
		System.out.println(s);
		s.getOrDefault(101,"jaya");
		System.out.println(s);
		Object[] keys=s.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=s.get(key);
			System.out.println("Id" + key + "Name" + value);
		}
		s.clear();
		System.out.println(s);
	}

}