package collectionframework;
import java.util.LinkedHashMap;
public class linkedhashmap {
		public static void main(String[] args) {
			LinkedHashMap <String ,Integer> name=new LinkedHashMap<>();
			name.put("Chethana",111);
			name.put("Lucky",222);
			name.put("Eshana",333);
			name.put("Eshan",444);
			System.out.println(name);
			System.out.println(name.containsValue(444));
			System.out.println(name.containsKey("Lucky"));
			name.remove("Eshan");
			System.out.println(name);
			name.replace("Eshana",111);
			System.out.println(name);
			name.getOrDefault("Eshan",444);
			System.out.println(name);
			name.clear();
			System.out.println(name);
			
			
			
			
		}

	}
