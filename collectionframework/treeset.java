package collectionframework;
	import java.util.*;
	public class treeset {
		public static void main(String[] args) {
			TreeSet<Integer> Mark=new TreeSet<>();
			Mark.add(20);
			Mark.add(30);
			Mark.add(40);
			Mark.add(50);
			Mark.add(60);
			System.out.println(Mark);
			Mark.add(10);
			Mark.add(70);
			System.out.println(Mark);
			System.out.println("Highest mark: "+Mark.last());
			Mark.remove(50);
			System.out.println(Mark);
			
			
		}
}