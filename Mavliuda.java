public class Mavliuda {
	public static void main(String[] args){ 
		Phone ph = new Phone("Apple",256,"white","pro");
		Phone phone = new Phone("Samsung",128,"blue","A26");
		Phone mav = new Phone("Honor",64,"black","Lite");
		Phone tel = new Phone("Xiaomi",512,"green","redmi");
		Phone fun = new Phone("Nokia",32,"darkblue","ultra");
		// ph.setBrand("SAM SU NG");
		// ph.setmemory(256);
		// ph.setcolor("blue");

		// System.out.println("brand: "+ph.getBrand()+"memory: "+ph.getmemory()+"color: "+ph.getcolor());

		Service serv = new Service();
		System.out.println(serv.nameConverter( ph.getBrand())+" "+ph.getName()+" "+ph.getColor());
		System.out.println(serv.nameConverter( phone.getBrand())+" "+phone.getColor()+" "+phone.getMemory());
		System.out.println(serv.nameConverter( mav.getBrand())+" "+mav.getName()+" "+mav.getColor());
		System.out.println(serv.nameConverter( tel.getBrand())+" "+tel.getColor());
		System.out.println(serv.nameConverter( fun.getBrand())+" "+fun.getName());
	    // System.out.println(serv.space_delete(ph.getBrand()));
	    // System.out.println(serv.space_small(ph.getBrand()));
	    // System.out.println(serv.space_big(ph.getBrand()));



		//Phone phone = new Phone();

		//phone.brand = "Apple";
		//phone.memory = 256;
		//phone.color = "white";

		//phone.sendingsms();
		//phone.takesphoto();
		//phone.calling();
	}
}
// 	class Phone{
//     String brand;
//     int memory;
//     String color;


//     void sendingsms(){
// 		System.out.println("sendingsms with "+brand);
// 	}
// 	void calling(){
// 		System.out.println("calling with "+brand);
// 	}
// 	void takesphoto(){
// 		System.out.println("takes photo with "+color+ " " +brand);
// 	}
    
// }
	class Phone{
		private String brand;
		private int memory;
		private String color;
		private String name;

		public Phone ( String brand, int memory, String color, String name){
			this.brand = brand;
			this.memory = memory;
			this.color = color;
			this.name = name;

		}
		public void calling(){}

		public String getBrand(){return this.brand;}
		public int getMemory(){return this.memory;}
		public String getColor(){return this.color;}
		public String getName(){return this.name;}
		// public String getBrand(){return brand;}
		// public void setBrand(String str){
		// 	brand = str;
		// }
		// public int getmemory(){return memory;}
		// public void setmemory(int str){
		// 	memory = str;
		// }
		// public String getcolor(){return color;}
		// public void setcolor(String str){
		// 	color = str;
		// }

	}
class Service{
	public String nameConverter(String name){
		name.toUpperCase();
		return name;
	}
	// public String space_delete(String del){
	// 	String result1 = " ";
	// 	for(int i = 0;i<del.length();i++){
	// 		char d = del.charAt(i);
	// 		if(d !=' '){
	// 			result1 += d;
	// 		}
	// 	}
	// 	return result1;
	// }
	
	// public String space_small(String sm){
	// 	String result2 = " ";
	// 	for(int i = 0;i<sm.length();i++){
	// 		char s = sm.charAt(i);
	// 		if(s>64&&s<91){
	// 			s += 32;
	// 		}
	// 		result2 += s;
	// 	}
	// 	return result2;
	// }
	// public String space_big(String bg ){
	// 	String result3 = " ";
	// 	for(int i = 0;i<bg.length();i++){
	// 		char b = bg.charAt(i);
	// 		if(b>96&&b<123){
	// 		b -= 32; 	
	// 		}
	// 		result3 += b;
	// 	}
	// 	return result3;
	// }
	
}


