package SkillBuilders;

import java.io.File;
import java.util.Scanner;

public class MyFile_part1of2 {
public static void main(String[] args) 
	
	{
		File textFile;
		String fileName;
		Scanner input =new Scanner(System.in);
		
		
		//Obtain file name 
		System.out.println("Enter file name: ");
		fileName = input.next();
		
		
		//Determine if this file exists
		textFile = new File(fileName); 
		
		if(textFile.exists())
		{
			System.out.println("File exists");
		}		
		else
		{
		 System.out.println("File does not exist. ");
			
			
		}

	}
}
