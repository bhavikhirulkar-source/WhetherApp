package com.example.demo.Cache;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Entity.Whether;

public class WhetherCache {
	List<Whether> l = new ArrayList();

	public void Storedata(Whether W) {
		System.out.println("data is storing in cache");
		l.add(W);

	}

	public boolean CheckdataIndb(int cityId) {
		System.out.println("chacking data in cache");
		for (Whether w : l) {
			if (w.getCityId() == cityId) {

			}
			return true;
		}
		return false;
	}

	public Whether getdātaformCache(int cityId) {
		System.out.println("data is fetching form cache");
		for (Whether w : l) {
			if (w.getCityId() == cityId) {

				return w;
			}
		}
		return null;
	}

}
