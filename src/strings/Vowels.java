package strings;

public class Vowels {

    //	public static void main(String[] args) {
    //		String a="javadev";
    //		int count=0;
    //		for(int i=0;i<a.length();i++){
    //			if(a.charAt(i)=='a'|| a.charAt(i)=='e'||a.charAt(i)=='i'||a.charAt(i)=='o'||a.charAt(i)=='u'){
    //				count++;
    //			}
    //		}
    //		System.out.println("count "+count);
    //	}
    //-------------------------------------------------
    //	public static void findvowel(String s) {
    //		String vowel="aeiouAEIOU";
    //		int count=0;
    //		for(int i=0;i<s.length();i++){
    //			char ch=s.charAt(i);
    //			if(vowel.indexOf(ch)!=-1) {
    //				count++;
    //			}
    //
    //		}
    //		System.out.println("count "+count);
    //	}
    //	public static void main(String[] args) {
    //		findvowel("javadev bharath");
    //
    //	}
    //-----------------------------------------------------------
    //	public  static void reverString(String d) {
    //		String rev="";
    //		for(int i=d.length()-1;i>=0;i--) {
    //			rev=rev+d.charAt(i);
    //
    //		}
    //		for(int i=0;i<d.length();i++) {
    //			rev=d.charAt(i)+rev;
    //
    //		}
    //		System.out.println(rev);
    //
    //public static void main(String[] args) {
    //	reverString("bharath kumar");
    //}
    //--------------------------------------
    //public static void palin(String s) {
    //	String rev="";
    //	for(int i=s.length()-1;i>=0;i--) {
    //		rev=rev+s.charAt(i);
    //	}
    //	if(s.equals(rev)) {
    //		System.out.println("word "+s+" is palindrome");
    //	}
    //	System.out.println(rev);
    //	}
    //public static void main(String[] args) {
    //	palin("mom");
    //}
    //-----------------words fining---------
    //
    //----------unoque char--------
    //	public static void un(String s) {
    //		String word="";
    //		for(int i=0;i<s.length();i++) {
    //			char ch=s.charAt(i);
    //			if(word.indexOf(ch)==-1) {
    //				word+=ch;
    //			}
    //		}
    //		System.out.println(word);
    //	}
    //	public static void main(String[] args) {
    //		un("javajavajjavava");
    //	}
    //------------replace char-----------

    //		public static void rp() {
    //			String s="bharath";
    //			String r="";
    //			for(int i=0;i<s.length();i++) {
    //				if(s.charAt(i)=='a') {
    //					char ch='e';
    //					r=r+ch;
    //				}
    //				else {
    //					char ch=s.charAt(i);
    //					r=r+ch;
    //				}
    //			}
    //			System.out.println(r);
    //
    //		}
    //		public static void main(String[] args) {
    //			rp();
    //		}
    //	public static void replaceString() {
    //	    String s = "jAvA deVeLopmEnt";
    //
    //	    String result = s.replace("java", "core java");
    //	    String r2=s.replace(" ", "");
    //	    String r3=s.replaceAll("[A-Z]", "");
    //	    String r4=s.replaceAll("[a,e,i,o,u,A,E,I,O,U]","");
    //
    //
    //	    System.out.println(result);
    //	    System.out.println(r2);
    //	    System.out.println(r4);
    //	}
    //
    //	public static void main(String[] args) {
    //	    replaceString();
    //	}
    public static void replace() {
        String s = "we work to live and live to be happy live";
        String c = "live";
    }
}
