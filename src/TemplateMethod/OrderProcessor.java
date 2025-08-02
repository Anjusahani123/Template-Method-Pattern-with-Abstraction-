package TemplateMethod;

	public abstract class OrderProcessor {

	    // Template Method
	    public final void processOrder() {
	        selectItem();
	        makePayment();
	        deliverItem();
	        sendConfirmation();
	    }

	    protected abstract void selectItem();
	    protected abstract void makePayment();
	    protected abstract void deliverItem();

	    // Common logic
	    protected void sendConfirmation() {
	        System.out.println("Sending confirmation email...");
	    }
	}

