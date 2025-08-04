package com.depRESTTemplate.depModel;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="DEPARTMENT", uniqueConstraints=@UniqueConstraint(columnNames= {"DEP_ID"}))
public class Department
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="DEP_ID")
	private Long depId;
	@Column(name="DEP_CODE", nullable=false, unique=true, length=150)
	private String depCode;
	@Column(name="DEP_LEVEL", nullable=false)
	private Long depLevel;
	@Column(name="DEP_NAME", nullable=false, length=150)
	private String depName;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
	@Temporal(TemporalType.DATE)
	@Column(name="DEP_START_DATE", nullable=false)
	private Date depStartDate;
}
