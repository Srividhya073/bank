package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Entity.BankEntity;
import com.Bank.Service.BankService;

@RestController
@RequestMapping(value="/mob/api")
public class BankController {
	@Autowired
	BankService ms;
	@PostMapping(value="/postvalue")
	public String PostAll(@RequestBody List<BankEntity >a)
	{
		return ms.PostAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<BankEntity >getAll(){
		return ms.getAll();
	}
	@GetMapping("/getBranch1/{ifsc}")
    public String getBranch1(@PathVariable int ifsc) {
        return ms.getBranch1(ifsc);
    }
	
	@DeleteMapping(value ="/deleteById/{b}")
	public String getDeleteById(@PathVariable int b) {
		return ms.getDeleteByiad(b);
	}
	
}
	
	 

