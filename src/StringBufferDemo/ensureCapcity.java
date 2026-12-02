package StringBufferDemo;

public class ensureCapcity {

	public static void main(String[] args) {
		
		StringBuffer sb=new StringBuffer("Deepak");
		System.out.println(sb.capacity());								//22
		sb.ensureCapacity(100);
		System.out.println(sb.capacity());								//100
	}

}
