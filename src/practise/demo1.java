package cg_corejava_jfs.practise;

public class demo1 {
	public void duplicate(String c) {
	for(int i=0;i<c.length();i++) {
		char ch=c.charAt(i);
		if(c.indexOf(ch)!=i) {
			System.out.print(c.charAt(i)+"\n");
		}		
		}
}
	public void remvedup(String c) {
		for(int i=0;i<c.length();i++) {
			char ch=c.charAt(i);
			if(c.indexOf(ch)==i) {
				System.out.print(c.charAt(i)+" ");
			}
		}
	}
	//Find the First Non-Repeated Character
	 //Input: "swiss" → w

		public void fnrc(String c) {
		    for (int i = 0; i < c.length(); i++) {
		        char ch = c.charAt(i);
		        if (c.indexOf(ch) == c.lastIndexOf(ch)) {
		            System.out.println("First non-repeated char: " + ch);
		            return;
		        }
		    }
		    System.out.println("No non-repeated character");
		
		}
			
		
	
	/* Find the First Repeated Character
 Input: "programming" → r
*/
	public void frc(String c) {
		for(int i=0;i<c.length();i++) {
			char ch=c.charAt(i);
			if(c.indexOf(ch)!=i) {
				System.out.print("the First Repeated Character:"+c.charAt(i));
				break;
			}
		}
		
	}
	/*Find the Longest Word in a Sentence
 Input: "Java is very powerful" → "powerful"*/
	public void lws(String s) {
		
	}

	public static void main(String[] args) {
		String c="programming";
		String s="Java is very powerful";
		demo1 d=new demo1();
		d.duplicate(c);
		d.remvedup(c);
		d.fnrc("swiss");
		d.frc(c);
		
		}
		}

	


