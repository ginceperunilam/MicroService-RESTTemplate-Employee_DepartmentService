package com.depRESTTemplate.depController;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.depRESTTemplate.depModel.Department;
import com.depRESTTemplate.depService.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController
{
	private DepartmentService departmentservice;
	
	@Autowired
	DepartmentController(DepartmentService departmentService)
	{
		this.departmentservice = departmentService;
	}
	
	@PostMapping("/save")
	public List<Department> saveDepartment(@RequestBody List<Department> departments)
	{
		return departmentservice.save(departments);
	}
	@PutMapping("/update")
	public Department updateDepartment(@RequestBody Department department)
	{
		return departmentservice.update(department);
	}
	
	@GetMapping("/findAll")
	public List<Department> findAllDepartment()
	{
		return departmentservice.findAll();
	}
	
	@GetMapping("/findById")
	public Department findDepartmentById(@RequestParam Long depId)
	{
		return departmentservice.findById(depId);
	}
	
	@GetMapping("findByDepcode/{depCode}")
	public Department findDepartmentByDepartmentCode(@PathVariable String depCode)
	{
		System.out.println("before query:");
		Department byDepCode = departmentservice.findByDepCode(depCode);
		return byDepCode;
	}
	
	@GetMapping("/findByLevelAndDate/{startDate}/{depLevel}")
	public List<Department> findDepartmentByLevelAndDate(@PathVariable Long depLevel, @PathVariable @DateTimeFormat(pattern = "dd-MM-yyyy") Date startDate)
	{
		return departmentservice.findByDepLevelAndStartDate(depLevel, startDate);
	}
	
	@DeleteMapping("/deleteByCodeAndLevel")
	public void deleteDepartmentByCodeAndLevel(@RequestParam String depCode, @RequestParam Long depLevel)
	{
		departmentservice.deleteByDepCodeAndDepLevel(depCode, depLevel);
	}
	
//	@GetMapping("/additionalDetails/{depId}")
//	public Department getAdditionalDepartmentDetails(@PathVariable Long depId)
//	{
//		departmentservice.getAdditionalDetails();
//	}
}
