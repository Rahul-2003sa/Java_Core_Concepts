package com;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="employees")


public class Employee {
	@Id
	private int Id;
	private String name;
	private int age;
	private int salary;
	private String designation;
}
