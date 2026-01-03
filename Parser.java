import java.util.ArrayList;
import java.util.Stack;


/*
 * Class that implements the LL1 Parsing Algorithm described in the writeup
 */
public class Parser {

	/*
	 * Implements the parsing algorithm described in the writeup
	 * @param rules an ArrayList<Rule> representing all of the rules of a grammar 
	 * @param input a String of terminals we need to process for validity of
	 * @returns return true if the string of terminals is valid according to the grammar stored in the array list, or false otherwise
	 */
	public static boolean parse(ArrayList<Rule> rules, String input){
		Stack<Character> stack = new Stack<Character>();
		stack.push('$'); // bottom marker
		stack.push('S'); // start symbol
		
		int index = 0; 
		
		while (!stack.isEmpty()) {
			char top = stack.peek(); // look at top symbol
			if (Character.isUpperCase(top)) {
				boolean matched = false;
				
				for (int i = 0; i < rules.size(); i++) {
					Rule r = rules.get(i);
					if (r.lsh() == top) {
						if (index < input.length()) {
							char nextChar = input.charAt(index);
							if (r.match(top, nextChar)) {
								stack.pop(); // pop the nonterminal and replace with rhs
								
								String rhs = r.rhs();
								for (int j = rhs.length()-1; j >= 0; j--) {
									stack.push(rhs.charAt(j));
								}
								matched = true; // valid
								break;
							}
						}
					}
				}
				if (!matched) return false; // no match
			}
			else if (Character.isLowerCase(top)) {
				if (index < input.length() && top == input.charAt(index)) {
					stack.pop(); // pop terminal and move to next char
					index++;
				} else {
					return false;
				}
			}
			else if (top=='$') {
				if (index == input.length()) { // end of input, is valid
                    return true;
                } else {
                    return false;
                }
            }
		}
		
		return false; // IMPLEMENT ME
	}
}