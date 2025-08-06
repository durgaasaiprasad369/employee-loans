package com.tejait.FactoryDesign;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tejait.model.Employee;

public class FactoryDesignPattern {

FileGen fileObj=null;
public FactoryDesignPattern(String fileType) {
		 fileObj=FileGenUtil.fileObjGeneration(fileType);// pdf

}

public byte[] executeFileObjects(List<Employee> empList,String folder) throws IOException {
	byte[] filedata=null;
	filedata=fileObj.genFile(empList);
	return filedata;
}
}
