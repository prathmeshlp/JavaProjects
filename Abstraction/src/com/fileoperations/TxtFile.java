package com.fileoperations;

public class TxtFile implements FileOperations {

	@Override
	public void readFile() {
		System.out.println("TxtFile  read successfully");

	}

	@Override
	public void writeFile() {
		System.out.println("TxtFile writeen successfully");

	}

	@Override
	public void deleteFile() {
		System.out.println("TxtFile dleted successfully");

	}
}
