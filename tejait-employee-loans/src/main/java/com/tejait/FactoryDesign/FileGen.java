package com.tejait.FactoryDesign;

import java.io.IOException;
import java.util.List;

import com.tejait.model.Employee;

public interface FileGen {
	public abstract  byte[] genFile(List<Employee> empList)throws IOException;
}
