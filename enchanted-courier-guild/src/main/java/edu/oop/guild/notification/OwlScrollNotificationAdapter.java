package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

// translates delivery plan into arguments needed by dispatchScroll()

public class OwlScrollNotificationAdapter implements NotificationChannel { // extract realm and message from DeliveryPlan

	private final LegacyOwlScroll legacyOwlScroll;
	
	public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
		if (legacyOwlScroll == null) {
			throw new NullPointerException(); 
		}
		this.legacyOwlScroll = legacyOwlScroll;
	}
	
	@Override
	public String send(DeliveryPlan plan) { // allows LegacyOwlScroll to use the modern NotificationChannel send() method
		
		if (plan == null) { // required delivery plan is missing
			throw new NullPointerException();
		}
		
		String realm = plan.getRequest().getDestinationRealm().displayName();
		String message = plan.summary();
		
		return legacyOwlScroll.dispatchScroll(realm, message);
	}
	

}
