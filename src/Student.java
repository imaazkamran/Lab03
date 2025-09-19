public class Student{
			private String name;
			private String gender;
			private String dob;
			private String id;
			private String address;
			static int counter=1;

			Student(){

			}

			Student(String name,String gender,String dob,String id,String address){
				this.name=name;
				this.gender=gender;
				this.dob=dob;
				this.address=address;
				this.id=id;
			}

			Student(String name,String gender,String dob,String address){
				
				this.name=name;
				this.gender=gender;
				this.dob=dob;
				this.address=address;
				this.id="SP25-BCS-"+counter;
				counter++;
			}

			Student(Student s){
				this.name=s.getName();
				this.gender=s.getGender();
				this.dob=s.getDob();
				this.address=s.getAddress();
				this.id=s.getId();
			}

			void setName(String name){
				this.name = name;
			}

			void setGender(String gender){
				this.gender = gender;
			}

			void setDob(String dob){
				this.dob=dob;
			}

			void setAddress(String address){
				this.address=address;
			}

			String getName(){
				return name;
			}

			String getId(){
				return id;
			}

			String getDob(){
				return dob;
			}

			String getAddress(){
				return address;
			}
			
			String getGender(){
				return gender;
			}

			@Override 
			public String toString(){
				return String.format("Name:%s ID:%s Date of Birth:%s Address:%s Gender:%s",name,id,dob,address,gender);
			}

			@Override
			public boolean equals(Object o){
				Product temp = (Product)o;
				
				return temp.getName().equals(this.name);
			}

			

}
				


			

				