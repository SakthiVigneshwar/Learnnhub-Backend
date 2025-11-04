package com.learnhub.Applearnhub;
import com.learnhub.Applearnhub.service.EmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
@SpringBootApplication
public class ApplearnhubApplication {
	 @Autowired
	 private EmailSenderService senderService ;
	public static void main(String[] args) {
		SpringApplication.run(ApplearnhubApplication.class, args);
	}
	@EventListener(ApplicationReadyEvent.class)
	public void sendMail() {
		 senderService.sendEmail("717823p603@kce.ac.in","Chatting","Hello Dude!!");

	}
}
