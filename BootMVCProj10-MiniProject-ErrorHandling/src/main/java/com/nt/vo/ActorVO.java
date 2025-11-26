package com.nt.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class ActorVO 
{
	//@NonNull
	private Integer aid;
	@NonNull
    private String aname;
	@NonNull
    private String addrs;
	@NonNull
	private String category;
	@NonNull
    private Double fees;

}
