package new_project_pack;

import java.util.*;
import java.io.*;
/** 
 Dashira Fletcher
 */
/**
 * This program checks squares to see if they are magic squares.
 */
public class MagicSquaresValidation2 
{
	public static void main(String[] args)
	{
		String magic_square_name = get_file_name();
		read_file(magic_square_name);
	}
	/**
	 Gets the name of the file.
	 * @return file_name
	 */
	public static String get_file_name()
	{
		Scanner input = new Scanner(System.in);
		String file_name = "";
		File input_file = null;
		boolean keep_running = true;
		
		while (keep_running)
		{
			System.out.print("Enter a file name (or press Enter to use the default): ");
			file_name = input.nextLine().trim();
		
			if (file_name.isEmpty())
			{
				file_name = "squares.txt";
			}
			input_file = new File(file_name);
			if (input_file.exists() && input_file.isFile())
			{
				keep_running = false;
			}
			else
			{
				System.out.println("FILE NOT FOUND. Please ensure the file is accessible to the program.");
			}
		}
		input.close();
		return file_name;
	}
	/**
	 Reads in the data from the text file.
	 @param name name of the file.
	 */
	public static void read_file(String name)
	{
		try
		{
			Scanner file_scanner = new Scanner(new File(name));
			int square_count = 1;
			
			// used to find what the place is of a non-integer entry
			int replace_invalid_entry = 2025;
		
			while (file_scanner.hasNextInt())
			{
				int size = file_scanner.nextInt();
				int[][] square = new int [size][size];
				
				
					for (int row = 0; row < size; row++)
					{
						for (int col = 0; col < size; col++)
						{
							try 
							{
								square[row][col] = file_scanner.nextInt();
							}
							catch (InputMismatchException exception) 
							{
								square[row][col] = replace_invalid_entry;
								file_scanner.next();
							}
						}
					}
					
					if (is_magic_square(square))
					{
						System.out.println("Magic Square #" + square_count + " (" + size + "X" + size + "): VALID");
					}
					else
					{
						System.out.println("Magic Square #" + square_count + " (" + size + "X" + size + "): INVALID");
						
					}
				for (int row[] : square)
				{
					for (int value : row)
					{
						if(value == replace_invalid_entry)
						{
							System.out.print("X ");
						}
						else {
							System.out.print(value + " ");
						}
					}
					System.out.println();
				}
				
				square_count++;
			}
			file_scanner.close();
		}
		catch (FileNotFoundException exception)
		{
			System.out.println("FILE NOT FOUND. Please ensure that the file is accessible to the program.");
		}
	}
	/**
	 Validates if it is a magic square by comparing the sums of the rows, columns, and diagonals.
	 * @param data 2D array of values of each square.
	 * @return true/false
	 */
	public static boolean is_magic_square(int[][] data)
	{
		int size = data.length;
		int magic_sum = 0;
		
		for (int col = 0; col < data.length; col++)
		{
			magic_sum = magic_sum + data[0][col];
		}
		
		for (int row = 1; row < data.length; row++)
		{
			int row_sum = 0;
			for (int col = 0; col < data.length; col++)
			{
				row_sum = row_sum + data[row][col];
			}
			if (row_sum != magic_sum)
			{
				return false;
			}
		}
		
		for (int col = 0; col < data.length; col++)
		{
			int col_sum = 0;
			for (int row = 0; row < data.length; row++)
			{
				col_sum = col_sum + data[row][col];
			}
			if (col_sum != magic_sum)
			{
				return false;
			}
		}
		
		int diag_sum = 0;
		for (int index = 0; index < data.length; index++)
		{
			diag_sum = diag_sum + data[index][index];
		}
		if (diag_sum != magic_sum)
		{
			return false;
		}
		
		int anti_diag_sum = 0;
		for (int index = 0; index < data.length; index++)
		{
			anti_diag_sum = anti_diag_sum + data[index][size - 1 - index];
		}
		if (anti_diag_sum != magic_sum)
		{
			return false;
		}
		return true;
	}
}
