package com.nt.service;

import java.util.List;

import com.nt.vo.ActorVO;

public interface IActorServiceMgmt 
{
	public List<ActorVO> showallActorDetails();
	public String saveActor(ActorVO vo);
	
	// for edit operations
	public ActorVO findActorById(int aid);
	public String editActorById(ActorVO vo);
	
	// for delete operations
	public String deleteActorById(int aid);
	

}
