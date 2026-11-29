package StringBufferDemo;

public class StringBuffermethod {

	public static void main(String[] args) {
		
		StringBuffer sb=new StringBuffer("deepak java");
		System.out.println(sb.append("hi"));						//deepak javahi

		System.out.println(sb.charAt(3));							//p
		
		System.out.println(sb.delete(2, 5));						//dek javahi
		
		System.out.println(sb.deleteCharAt(3));						//dekjavahi

		System.out.println(sb.indexOf("a"));						//4
		
		System.out.println(sb.insert(3, "zzz"));					//dekzzzjavahi
		
		System.out.println(sb.replace(3, 6, "m"));					//dekmjavahi
		
		System.out.println(sb.reverse());							//ihavajmked
		
		System.out.println(sb.subSequence(3, 6));					//vaj
		
		System.out.println(sb.substring(3));						//vajmked
		
		System.out.println(sb.substring(3, 9));						//vajmke
		
		System.out.println(sb.toString());							//ihavajmked

	}

}