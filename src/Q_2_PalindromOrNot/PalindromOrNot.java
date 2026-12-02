package Q_2_PalindromOrNot;

public class PalindromOrNot {

	public static void main(String[] args) {
		
//		String s="deepak";
		String s="madam";
		String rev = "";
		
		for(int i=s.length()-1; i>=0; i--){
		rev=rev+s.charAt(i);
		}
		if(s.equals(rev)) {
			System.out.println("Palindrom string");
		}else {
			System.out.println("Not a Palindrom String");
		}
	}

}