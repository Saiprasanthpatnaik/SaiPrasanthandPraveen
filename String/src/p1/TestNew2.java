package p1;

public class TestNew2 {

	public static void main(String[] args) {
		String s1 ="HYD";
		String s2="HYD";
		String s3 =new String("Hyd");
		String s4= new String("Hyd");
		if(s3==s4) {
			System.out.println("String are equal");
		}
		else {
			System.out.println(s3.hashCode());
			System.out.println(s4.hashCode());
			System.out.println("String are not equal");
		}
	}
}
