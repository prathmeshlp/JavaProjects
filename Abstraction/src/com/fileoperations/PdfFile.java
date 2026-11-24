package com.fileoperations;

public class PdfFile implements FileOperations {

	@Override
	public void readFile() {
		System.out.println("PdfFile  read successfully");

	}

	@Override
	public void writeFile() {
		System.out.println("PdfFile writeen successfully");

	}

	@Override
	public void deleteFile() {
		System.out.println("PdfFile dleted successfully");

	}

}
