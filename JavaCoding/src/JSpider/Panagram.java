package JSpider;

import java.util.HashSet;
import java.util.Set;

public class Panagram {
	public static boolean isPanagram(String str) {
		String str1=str.replaceAll(" ", "");
		str1=str1.toLowerCase();
		Set<Character>set1=new HashSet<>();
		for(int i=0;i<str1.length();i++) {
			char ch=str1.charAt(i);
			if(ch>='a'&&ch<='z') {
				set1.add(ch);
			}
		}
		return set1.size()==26;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="A quick brown fox jumps over the lazy dog";
		if(isPanagram(str)) {
			System.out.println("Panagram");
		}
		else {
			System.out.println("Not panagram");
		}
	}

}
