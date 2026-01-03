/*
 * Class that represents an individual grammar rule.
 */
public class Rule {

	// FIELDS
	private char lhs; // left hand side
	private String rhs; // right hand side

	// CONSTRUCTOR
	public Rule(char lhs, String rhs){
		//assumes lhs, rhs valid
		//rhs non-empty
		this.lhs=lhs;
		this.rhs=rhs;
	}

	// METHODS

	public char lsh(){
		return lhs;
	}

	public String rhs(){
		return rhs;
	}

	public boolean match(char lhs, char first){
		if (this.lhs != lhs) {
			return false; // IMPLEMENT ME!
		}
	return rhs.charAt(0) == first;
	}
}
