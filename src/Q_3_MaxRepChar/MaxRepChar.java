package Q_3_MaxRepChar;

public class MaxRepChar {

	public static void main(String[] args) {
		
//		String s="abbccc";									//maximum repeated character is c
//		String s="this is demo";							//maximum repeated character is i
		String s="this is demo abc xyz";					//maximum repeated character is  
		s=s.replaceAll("\\s","");							//maximum repeated character is i
		System.out.println(s);								//thisisdemoabcxyz
															//maximum repeated character is i
		
		
		
		int[] arr=new int[127];
		
		for(int i=0; i<s.length(); i++){
			arr[s.charAt(i)]=arr[s.charAt(i)]+1;
		}
		
		int max = -1;
		char c =' ';
		
		for(int i=0; i<s.length(); i++) {
			if(max<arr[s.charAt(i)]) {
				max = arr[s.charAt(i)];
				c=s.charAt(i);
			}
			
		}
		System.out.println("maximum repeated character is "+c);
	}

}