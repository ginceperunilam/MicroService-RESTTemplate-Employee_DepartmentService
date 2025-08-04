package com.depRESTTemplate.depRepository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.depRESTTemplate.depModel.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>
{
	public Department findByDepCode(String depCode);

	//the parameter names depLevel,depStartDate exactly match with the name in the entity
	@Query("select dep from Department dep where dep.depLevel =:level and depStartDate =:startDate")
	List<Department> findByDepLevelAndStartDate(@Param("level") Long depLevel, @Param("startDate") Date depStartDate);

	void deleteByDepCodeAndDepLevel(String depCode, Long depLevel);
}
