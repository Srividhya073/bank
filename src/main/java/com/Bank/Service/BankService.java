package com.Bank.Service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.Bank.Dao.BankDao;
import com.Bank.Entity.BankEntity;

@Service
public class BankService {
	@Autowired
	BankDao md;
	public String PostAll(List<BankEntity >a)
	{
		return md.PostAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<BankEntity >getAll()
	{
		return md.getAll();
	}
	public String getBranch1(int ifsc) {
        return md.getBranch1(ifsc);
    }
	public String getDeleteByiad(int b) {
	    return md.getDeleteById(b);
	}
			
}
