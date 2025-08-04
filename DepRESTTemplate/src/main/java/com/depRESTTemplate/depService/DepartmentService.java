package com.depRESTTemplate.depService;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.depRESTTemplate.depModel.Department;
import com.depRESTTemplate.depRepository.DepartmentRepository;

import jakarta.transaction.Transactional;

@Service
public class DepartmentService
{
	@Autowired
	DepartmentRepository departmentRepository;
	
	public List<Department> save(List<Department> departments)
	{
		return departmentRepository.saveAll(departments);
	}

	public Department update(Department department)
	{
		if(departmentRepository.findById(department.getDepId()).isPresent())
			return departmentRepository.save(department);
		else
			return null;
	}

	public List<Department> findAll()
	{
		return departmentRepository.findAll();
	}

	public Department findById(Long depId)
	{
		return departmentRepository.findById(depId).get();
	}

	public Department findByDepCode(String depCode)
	{
		return departmentRepository.findByDepCode(depCode);		
	}

	public List<Department> findByDepLevelAndStartDate(Long depLevel, Date startDate)
	{
		return departmentRepository.findByDepLevelAndStartDate(depLevel, startDate);
	}

	@Transactional
	public void deleteByDepCodeAndDepLevel(String depCode, Long depLevel)
	{
		Department department = departmentRepository.findByDepCode(depCode);
		if(department != null)
			departmentRepository.deleteByDepCodeAndDepLevel(depCode, depLevel);		
	}
}
