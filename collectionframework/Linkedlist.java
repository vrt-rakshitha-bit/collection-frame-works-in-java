package collectionframework;
import java.util.*;
public class Linkedlist {
	public static void main(String args[]) {
		LinkedList <String> play = new LinkedList <>();
		play.add("song 1");
		play.add("song 2");
		play.add("song 3");
		System.out.println(play);
		play.remove("song 2");
		System.out.println(play);
		play.addFirst("song 3");
		play.addLast("song 1");
		
		System.out.println(play);
		System.out.println(play.contains(" song 1"));
	}

	

}
