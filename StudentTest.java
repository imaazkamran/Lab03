public class StudentTest{
				public static void main(String[] args){
			
				Student s1 = new Student("Maaz","Male","17-5-2004","xzy");
				Student s2 = new Student("Abdullah","Male","15-1-2006","abc");
				Student s3 = new Student("Ubaid","Male","1-1-2008","asd");

				System.out.println(s1.toString());
				System.out.println(s2.toString());
				System.out.println(s3.toString());

				Student s4 = new Student(s1);
				System.out.println(s4.toString());
				
				if(s1.equals(s4)){
					System.out.println("Both objects are same");
				}
				else{
					System.out.println("Not same");
				}
					
			}

}