public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter parentheses string: ");
    String input = scanner.nextLine();

    boolean isBalanced = BalancedParentheses.checkBalancedParentheses(input);
    if (isBalanced) {
        System.out.println("The parentheses are balanced and paired.");
    } else {
        System.out.println("The parentheses are NOT balanced or paired.");
    }
}