package com.app;
interface Message {
	void sendMessage();
}
class MessageImp1 implements Message{
	public void sendMessage() {
		System.out.println("Sending Message through Imp1");
	}
}
public class SocialMedia1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Message msg = new MessageImp1();
    msg.sendMessage();
	}

}
