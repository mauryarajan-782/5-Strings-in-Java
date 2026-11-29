package StringBufferDemo;

public class equalsmethod {

	public static void main(String[] args) {
		
//		StringBuffer sb1=new StringBuffer("deepak java");
//		StringBuffer sb2=new StringBuffer("deepak java");
//		System.out.println(sb1.equals(sb2));							//false
		
		StringBuffer sb1=new StringBuffer("deepak java");
		StringBuffer sb2=sb1.append("hi");
		System.out.println(sb1.equals(sb2));							//true
	}

}