package org.stepdefinitions;

import java.util.List;
import java.util.Map;
import java.util.Set;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

public class DataImplementations {
	
	@Given("user passing the datas at step level")
	public void user_passing_the_datas_at_step_level(DataTable dataTable) {
		
		List<String> asList = dataTable.asList();
		for(String data : asList) {
			System.out.println(data);
			
		}
		
		
	    
	}
	
	
	@Given("user passing the multiple datas at step level")
	public void user_passing_the_multiple_datas_at_step_level(DataTable dataTable) {
	    
		List<List<String>> asLists = dataTable.asLists();
		List<String> list = asLists.get(0);
		System.out.println(list);
		for(List<String> e : asLists) {
			for(String datas :e) {
				System.out.println(datas);
				
			}
			
		}
	}
	
	
	@Given("user passing the data in single value with header")
	public void user_passing_the_data_in_single_value_with_header(io.cucumber.datatable.DataTable dataTable) {
	   
		Map<String, String> asMap = dataTable.asMap();
		String string = asMap.get("City");
		
		
		
		Set<String> keySet = asMap.keySet();
		for(String data: keySet) {
			System.out.println(asMap.get(data));
			
		}
	}
	

	}
	
	
	
	    
	







