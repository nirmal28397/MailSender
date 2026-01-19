package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping (value="/mail")
public class MailController {
	@Autowired
	MailService ms;
@PostMapping (value="/send") 
public String sendmail(@RequestBody EntityMail m) {
return ms.sendmail(m);
} 

}
