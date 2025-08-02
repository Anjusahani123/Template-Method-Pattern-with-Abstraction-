package TemplateMethod;


	public class OnlineOrderProcessor extends OrderProcessor {

	    @Override
	    protected void selectItem() {
	        System.out.println("Selected item from website cart.");
	    }

	    @Override
	    protected void makePayment() {
	        System.out.println("Payment made via credit card.");
	    }

	    @Override
	    protected void deliverItem() {
	        System.out.println("Item shipped via courier to the address.");
	    }
	}
