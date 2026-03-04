package myprograms;

public class Object {
	
	// This is main method
	 public static void main (String [] args) {
		sleep();
		 run();
		 walk();
		 Eat();
		Object hworld = new Object();
			   hworld.dance();
			   
			   Object rachi = new Object();
			   rachi.drink();
			   Object bokaro = new Object();
			   bokaro.laugh();
	 } // Main method ends
	 public static void sleep() {
	 System.out.println(" Iam sleeping");
	 // Create a static method and call in the main method
	 // Create a Non stattic method and then create an object in the main method and then call the non static method
	 }
	 public static void run() {
		 System.out.println("I,m runing");
	 }
	
	 public static void walk() {
	 System.out.println("I,am walk");
	 }
	 
	 public static void Eat() {
		 System. out.println("I am Eating");
	 }
	 
	 public static void jum() {
		System.out.println("I am jumping");
	} 
	 
	// Create a static method and call in the main method
		 // Create a Non stattic method and then create an object in the main method and then call the non static method
	 // this is a object formula =>  className   nameofTheobject = new className();
	 //non static can call static but static can't not call Non static.and static can call static.
	 //This is non static method
	 
	 public void dance() {
		 System.out.println("I am dancing");
		 jum();
	 }
	public void drink() {
		System.out.println("ahmad is derinking water");
	}
	 
	 public void laugh(){
		 System.out.println("I am laughing");
	 }
	 public static void Cry(){
		System.out.println("I am crying");
		 
	 }
}

	