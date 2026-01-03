
// you may need to import here
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Class that reads a file containing grammar rules and strings to test.
 */
public class ParserTester {
	
	/*
	 * Use the main method to read a file containing grammar rules and strings to test.
	 */
	public static void main(String[]args){
		if (args.length < 1) {
			System.out.println("Error: No file name provided.");
			return;
		}
		
		File file = new File(args[0]);
		Scanner sc = null;
		
		try {
			sc = new Scanner(file);
		} catch (FileNotFoundException e) {
			System.out.println("Error: File not found.");
			return;
		}
		
		// read num of grammar rules
		int numRules = Integer.parseInt(sc.nextLine().trim());
		ArrayList<Rule> rules = new ArrayList<>();

		for (int i = 0; i < numRules; i++) {
			String line = sc.nextLine().trim();
			String[] parts = line.split(" ");
			char lhs = parts[0].charAt(0);
			String rhs = parts[1];
			rules.add(new Rule(lhs, rhs));
		}
		
		// test each input
		while (sc.hasNextLine()) {
			String input = sc.nextLine().trim();
			if (input.length() == 0) {
				continue;
			}

			boolean valid = Parser.parse(rules, input);

			if (valid) {
				System.out.println(input + " VALID");
			} else {
				System.out.println(input + " INVALID");
			}
		}
		sc.close();
		
	}

}
