package myprograms;

public class test {
	
	// static - 
	// String - String is data type ko batata hai Text
	// fullname fullName is variable name
	// "arif" - value
	// It is a Variable
	//static String fullName = "Arif";
	
	String abc = "ejdged";

	// It is a method - A method represents on action
	public static void jump () {
		System.out.println("I am outside Ahmad jump method");
	}
	
	// It is a method - A method represents on action
		public static void jumpNonStatic () {
			System.out.println("I am outside Ahmad jump method");
		}
	
	public  void ahmadJump() 
	{
		System.out.println("ahmad jump");
//		jump();
	}
	
	
//test object1 = new test();
	
    public static void main (String [] args) {
//    	System.out.println("I am AHMAD");
//    	ahmadJump();
//    	ahmadJump();
//    	play();
//    	class name     nameOfTheObjectVariable      new Keyword          class constructor(class name)
//    	test          testObject =            new                  test();
//    	test asmat = new test();
//    	asmat.ahmadJump();
//    	asmat.jump();
////    	testObject.jumpNonStatic();
////    	ready.jumpNonStatic();
    	
    	Object cat = new Object();
    	cat.dance();
    }
    
  
    
    public static void play() 
    {	   
    String fullName = "local";
    System.out.println(fullName);
    
    }
    
    String fullName = "global";
    //Non static can access static and non-static members of a class
    //Static can access only Static member of a class
    //To access a non -static member of a class (by a static member),you need an object
    
    
}
 

