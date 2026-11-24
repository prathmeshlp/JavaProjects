package com.fileoperations;

public class CSVFile implements FileOperations {

	@Override
	public void readFile() {
		System.out.println("CSVFile  read successfully");

	}

	@Override
	public void writeFile() {
		System.out.println("CSVFile writeen successfully");

	}

	@Override
	public void deleteFile() {
		System.out.println("CSVFile deleted successfully");

	}

}
