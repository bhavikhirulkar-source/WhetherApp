package com.example.demo.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Cache.WhetherCache;
import com.example.demo.Entity.Whether;
import com.example.demo.repo.WhetherRepo;

import jakarta.persistence.Cache;

@Service
public class WhetherServiceImpl implements WhetherService {
	@Autowired
	WhetherRepo WhetherRepo;

	WhetherCache cache = new WhetherCache();

	private Integer Id;

	@Override
	public void SaveWhetherdetails(Whether w) {

		WhetherRepo.save(w);
	}

	@Override
	public Whether getWhetherdetails(int id) {
		if (cache.CheckdataIndb(id))
		{
			return cache.getdātaformCache(id);

	}
System.out.println("data is fetching form db");
	Whether W = WhetherRepo.findById(Id).get();
	{
		cache.Storedata(W);
	}
	return W;
	
	
	
	
	
	
	}
}