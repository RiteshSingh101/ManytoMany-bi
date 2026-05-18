package com.mca.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Movies {
	@Id
	private int mid;
	private String mname;
	
	@ManyToMany
	@JoinTable(joinColumns = @JoinColumn(name = "movie_id"),
				inverseJoinColumns = @JoinColumn(name ="actor_id"))
	List<Actors> actors;
	
	

	public int getMid() {
		return mid;
	}

	public void setMid(int mid) {
		this.mid = mid;
	}

	public String getMname() {
		return mname;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	public List<Actors> getActors() {
		return actors;
	}

	public void setActors(List<Actors> actors) {
		this.actors = actors;
	}
	
	
}
