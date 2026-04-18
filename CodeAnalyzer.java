public class CodeAnalyzer {

    public String analyze(String code) {

        StringBuilder result = new StringBuilder();

        // Time Complexity
        if (code.contains("for") && code.indexOf("for") != code.lastIndexOf("for")) {
            result.append("Time Complexity: O(n^2)\n");
        } else if (code.contains("for") || code.contains("while")) {
            result.append("Time Complexity: O(n)\n");
        } else {
            result.append("Time Complexity: O(1)\n");
        }

        // Code Smell
        if (code.length() > 60) {
            result.append("Code Smell: Long line detected\n");
        }

        if (code.contains("null")) {
            result.append("Code Smell: Null handling risk\n");
        }

        result.append("Suggestion: Optimize loops if possible");

        return result.toString();
    }

    public int score(String code) {
        int score = 100;

        if (code.contains("for") && code.indexOf("for") != code.lastIndexOf("for")) {
            score -= 30;
        }

        if (code.contains("null")) {
            score -= 20;
        }

        return score;
    }
}
