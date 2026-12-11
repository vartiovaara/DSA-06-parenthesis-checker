package oy.tol.tra;

/**
 * Uses the StackInterface implementation to check that parentheses in text files
 * match. 
 * <p>
 * NOTE: The Person.json test file has an error, but the tests expect that. So the test will 
 * not fail with that file -- the erroneus json file is _expected_.
 * <p>
 * Note that you do not have to instantiate this class anywhere. The ParenthesisTests:
 * <ul>
 *  <li>Constructs your implementation of the {@code StackImplementation<Character>}, and
 *  <li>Calls ParenthesisChecker.checkParentheses.
 * </ul>
 * So your job is just to have a working StackImplementation and implement the ParenthesisChecker.checkParentheses.
 * Then execute the ParenthesisTests.
 */
public class ParenthesisChecker {

   private ParenthesisChecker() {
   }

   /**
    * Checks if the given string has matching opening and closing
    * parentheses. It checks for matching parentheses:<p>
    *  <code>Lorem ipsum ( dolor sit {  amet, [ consectetur adipiscing ] elit, sed } do eiusmod tempor ) incididunt ut...</code>,
    * <p>
    * which can be found for example in Java source code and JSON structures.
    * <p>
    * If the string has issues with parentheses, you should throw a {@code ParenthesisException} with a
    * descriptive message and error code. Error codes are already defined for you in the ParenthesesException
    * class to be used.
    * <p>
    * What is to be tested:
    * <ul>
    *  <li>when an opening parenthesis is found in the string, it is successfully pushed to the stack.
    *  <li>when a closing parenthesis is found in the string, a matching opening parenthesis is popped from the stack.
    *  <li>when popping a parenthesis from the stack, it must not be null. Otherwise string has too many closing parentheses.
    *  <li>when the string has been handled, and if the stack still has parentheses, there are too few closing parentheses.
    * </ul>
    * @param stack The stack object used in checking the parentheses from the string.
    * @param fromString A string containing parentheses to check if it is valid.
    * @return Returns the number of parentheses found from the input in total (both opening and closing).
    * @throws ParenthesesException if the parentheses did not match as intended.
    * @throws StackAllocationException If the stack cannot be allocated or reallocated if necessary.
    */
    public static int checkParentheses(StackInterface<Character> stack, String fromString) throws ParenthesesException {

      if (stack == null)
         throw new NullPointerException("Stack to use must not be null");

      if (fromString == null)
         throw new NullPointerException("String to check must not be null");

      int parenthesisCount = 0;

      for (int i = 0; i < fromString.length(); i++) {

         char character = fromString.charAt(i);

         if (isOpeningParenthesis(character)) {

            try {
               stack.push(character);
               parenthesisCount++;
            } catch (StackAllocationException e) {
               throw new ParenthesesException("Error pushing to stack",
                     ParenthesesException.STACK_FAILURE);
            }
         }
         else if (isClosingParenthesis(character)) {

            parenthesisCount++;

            if (stack.isEmpty()) {
               throw new ParenthesesException(
                     "Too many closing parentheses: '" + character + "' at index " + i,
                     ParenthesesException.TOO_MANY_CLOSING_PARENTHESES);
            }

            // check that the last opening parenthesis matches this closing one
            char opening = stack.pop();
            if (!isMatchingPair(opening, character)) {
               throw new ParenthesesException(
                     "Parentheses are in the wrong order: '" + opening + "' closed by '" + character
                           + "' at index " + i,
                     ParenthesesException.PARENTHESES_IN_WRONG_ORDER);
            }
         }
      }

      // parentheses left over
      if (!stack.isEmpty()) {
         throw new ParenthesesException(
               "Too few closing parentheses: " + stack.size() + " opening parentheses were not closed",
               ParenthesesException.TOO_FEW_CLOSING_PARENTHESES);
      }

      return parenthesisCount;
   }

   /**
    * Checks whether the character is one of the supported opening parentheses.
    * @param character The character to check.
    * @return True for '(', '[' and '{', false otherwise.
    */
   private static boolean isOpeningParenthesis(char character) {
      return character == '(' || character == '[' || character == '{';
   }

   /**
    * Checks whether the character is one of the supported closing parentheses.
    * @param character The character to check.
    * @return True for ')', ']' and '}', false otherwise.
    */
   private static boolean isClosingParenthesis(char character) {
      return character == ')' || character == ']' || character == '}';
   }

   /**
    * Checks that a closing parenthesis matches the opening parenthesis.
    * @param opening The opening parenthesis popped from the stack.
    * @param closing The closing parenthesis read from the string.
    * @return True if the parentheses are a matching pair, false otherwise.
    */
   private static boolean isMatchingPair(char opening, char closing) {

      switch (opening) {
         case '(':
            return closing == ')';
         case '[':
            return closing == ']';
         case '{':
            return closing == '}';
         default:
            return false;
      }
   }
}
