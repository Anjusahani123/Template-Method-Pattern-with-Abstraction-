package TemplateMethod;

	public class CODOrderProcessor extends OrderProcessor {

	    @Override
	    protected void selectItem() {
	        System.out.println("Selected item for Cash on Delivery.");
	    }

	    @Override
	    protected void makePayment() {
	        System.out.println("Payment will be collected upon delivery.");
	    }

	    @Override
	    protected void deliverItem() {
	        System.out.println("Item delivered by courier with COD option.");
	    }
	}