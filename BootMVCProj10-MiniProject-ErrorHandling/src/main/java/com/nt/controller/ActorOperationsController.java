package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.service.IActorServiceMgmt;
import com.nt.vo.ActorVO;

@Controller
public class ActorOperationsController
{
	@Autowired
	private IActorServiceMgmt actorService;
	
	@GetMapping("/")
	public String showHomePage()
	{
		System.out.println("ActorOperationsController.showHomePage()");
		// return LVN
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showActorReort(Map<String,Object> map)
	{
		System.out.println("ActorOperationsController.showActorReort()");
		
		// use service
		List<ActorVO> listVO = actorService.showallActorDetails();
		// put listVO to model attribute
		map.put("listVO", listVO);
		
		//return LVN
		return "show_result";
	}
	
	
	@GetMapping("/add") // for Actor registration form launching
	public String addActorFormPage(@ModelAttribute("actor") ActorVO vo)
	{
		System.out.println("ActorOperationsController.addActorFormPage()");
		// return LVN
		return "register_actor";
		
	}
	
	/*
	 @PostMapping("/add")
	public String processActorFormPage(@ModelAttribute("actor") ActorVO vo,Map<String,Object> map)
	{
		System.out.println("ActorOperationsController.addActorFormPage()");
		
		// use service to save actor
		String msg = actorService.saveActor(vo);
		// getting all actor
		List<ActorVO> listVO = actorService.showallActorDetails();
		
		// add to map attribute
		map.put("msg", msg);
		map.put("listVO", listVO);
		
		
		// return LVN
		return "show_result";		
	}*/
	
	@PostMapping("/add")  // for Actor registration form submission
	public String processActorFormPage(@ModelAttribute("actor") ActorVO vo,RedirectAttributes attrs,Map<String,Object> map)
	{
		System.out.println("ActorOperationsController.addActorFormPage()");
		
		// use service to save actor
		String msg = actorService.saveActor(vo);
       // add to model attribute
		attrs.addFlashAttribute("resultMsg", msg);
		
		
		// return LVN
		return "redirect:report";	
	}
	
	
	@GetMapping("/edit")
	public String editActorFormPage(@RequestParam("aid") int aid,@ModelAttribute("actor")ActorVO vo)
	{
		System.out.println("ActorOperationsController.editActorFormPage()");
		// use service
		ActorVO actorVo = actorService.findActorById(aid);
		//convert 
		BeanUtils.copyProperties(actorVo, vo);
		
		// return LVN
		return "edit_actor_form";
	}
	
	
	@PostMapping("/edit")
	public String editActorProcess(@ModelAttribute("actor")ActorVO vo, RedirectAttributes attrs)
	{
		System.out.println("ActorOperationsController.editActorProcess()");
		// use service
		String msg = actorService.editActorById(vo);
		// add model attribute
		attrs.addFlashAttribute("resultMsg", msg);
		
		// redirect method
		return "redirect:report";
		
	}
	
	@GetMapping("/delete")
	public String deleteActorByUsingId(@RequestParam("aid") int aid,RedirectAttributes attrs)
	{
		System.out.println("ActorOperationsController.deleteActorByUsingId()");
		// use service
		String msg = actorService.deleteActorById(aid);
		//add model attribute
		attrs.addFlashAttribute("resultMsg", msg);
		// redirect method
		return "redirect:report";
		
	}
	
	
	
	
	
	
	
	
	

}


























