package com.tejait.FactoryDesign;

public class FileGenUtil {
	
public static FileGen fileObjGeneration(String file) {// pdf
	FileGen fileType=null;
			switch (file) {// pdf
			case "pdf":
				fileType=new PdfFile();
				break;
			case "docx":
				fileType=new WordFile();
				break;
			case "txt":
				fileType=new TextFile();
				break;	
			case "xlsx":
				fileType=new ExcelFile();
				break;		
			default:
				break;
			}	
	return fileType;// ExcelFile();
}
}
