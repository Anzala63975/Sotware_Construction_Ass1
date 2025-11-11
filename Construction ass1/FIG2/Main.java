package FIG2;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Driver d=new Human();
		Transport t1=new Transport(EngineType.Electrical, d);
		System.out.println("\nFirst Deleivery");
        t1.deliver("Karachi", "Electronics");
        System.out.println("\nSecond Delievery:");
        t1 = null;
        Driver d1=new Robot();
        Transport t2=new Transport(EngineType.Combustions,d1);
        t2.deliver("Islamabad","food items");
        t2=null;
	}

}
