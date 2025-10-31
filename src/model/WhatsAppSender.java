package model;

public class WhatsAppSender implements Sender {

	@Override
	public void sender(String message) {
		System.out.println(String.format("Nova mensagem WhatsApp \n%s\n", message));
		
	}
	
}
