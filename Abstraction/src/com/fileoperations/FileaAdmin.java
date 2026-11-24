package com.fileoperations;

public class FileaAdmin {

	public static void main(String[] args) {

		FileOperations fileOperations;

		System.out.println("===PDF File===");
		fileOperations = new PdfFile();
		fileOperations.writeFile();
		fileOperations.readFile();
		fileOperations.deleteFile();

		System.out.println("===TxtFile File===");
		fileOperations = new TxtFile();
		fileOperations.writeFile();
		fileOperations.readFile();
		fileOperations.deleteFile();

		System.out.println("===CSVFile File===");
		fileOperations = new CSVFile();
		fileOperations.writeFile();
		fileOperations.readFile();
		fileOperations.deleteFile();

	}

}
