package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.ActorEntity;
import com.nt.repository.IActorRepository;
import com.nt.vo.ActorVO;

@Service
public class ActorServiceMgmtImpl implements IActorServiceMgmt
{
	@Autowired
	private IActorRepository actorRepo;

	@Override
	public List<ActorVO> showallActorDetails() 
	{
		// use repo
		List<ActorEntity> listEntity = actorRepo.findAll();
		
		// convert actorEntity to actorVO
		List<ActorVO> listVO = new ArrayList<ActorVO>();
		
		listEntity.forEach(entity ->{
			ActorVO vo = new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
			
		});		

		return listVO;
	}
	
	
	@Override
	public String saveActor(ActorVO vo) 
	{
	   // convert ActorVO To ActorEntity
		ActorEntity actorEntity = new ActorEntity();
		
		BeanUtils.copyProperties(vo, actorEntity);
		// use repo
		Integer aid = actorRepo.save(actorEntity).getAid();		
		
		return "Actor Saved with id value::"+aid;
	}
	
	
	@Override
	public ActorVO findActorById(int aid)
	{
		// load the object
		ActorEntity actorEntity = actorRepo.findById(aid).orElseThrow(()->new IllegalArgumentException("Invalid aid.."));
		
		// convert actorEntity to actorVO
		ActorVO actorVo = new ActorVO();
		BeanUtils.copyProperties(actorEntity, actorVo);
		
		return actorVo;
	}
	
	@Override
	public String editActorById(ActorVO vo)
	{
		// convert actorVO to actorEntity
		ActorEntity actorEntity = actorRepo.findById(vo.getAid()).orElseThrow(()->new IllegalArgumentException("Invalid aid.."));
		
		//actorEntity.setUpdatedBy(System.getProperty("user.name"));
		BeanUtils.copyProperties(vo, actorEntity);
	    // use repo
		Integer aid = actorRepo.save(actorEntity).getAid();
		
		return aid+" id Actor Updated successfully..";
	}


	@Override
	public String deleteActorById(int aid) 
	{
		// load the object
          ActorEntity actorEntity = actorRepo.findById(aid).orElseThrow(()->new IllegalArgumentException("invalid id"));
		   
          // delete actor using id
          actorRepo.deleteById(aid);
          
          return aid+" id Actor deleted successfully...";
	}
	
	
	
	
	
	

}
