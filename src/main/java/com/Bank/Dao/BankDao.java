package com.Bank.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Bank.Entity.BankEntity;
import com.Bank.Repository.BankRepository;

@Repository
public class BankDao {
	@Autowired
	BankRepository mr;
	public String PostAll(List<BankEntity >a) {
	mr.saveAll(a);
	return "Saved Successfully";
	}
	public List<BankEntity> getAll() {
		return mr.findAll();
	}
	public String getBranch1(int ifsc) {
		// TODO Auto-generated method stub
		return mr.getBranch1(ifsc);
	}
	public String getDeleteById(int b) {
		mr.deleteById(b);
		return "Delete Successfully";
	}

}
