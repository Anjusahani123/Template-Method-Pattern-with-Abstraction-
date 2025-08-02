package TemplateMethod;

public class MainApp {
	    public static void main(String[] args) {
	        OrderProcessor online = new OnlineOrderProcessor();
	        System.out.println("== Online Order Process ==");
	        online.processOrder();

	        System.out.println("\n== COD Order Process ==");
	        OrderProcessor cod = new CODOrderProcessor();
	        cod.processOrder();
	    }
	}


