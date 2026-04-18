public class CodeFixer {

    public String fix(String code) {

        if (code.contains("prin(")) {
            return "Error: 'prin' should be 'print'";
        }

        if (code.contains("=") && !code.contains("==")) {
            return "Warning: Use '==' instead of '=' for comparison";
        }

        if (!code.contains(";")) {
            return "Missing semicolon ';'";
        }

        return "No major errors found.";
    }

    public String debug(String code) {

        if (code.contains("NullPointerException")) {
            return "Fix: Initialize object before use";
        }

        if (code.contains("ArrayIndexOutOfBounds")) {
            return "Fix: Check array index limits";
        }

        return "No runtime errors detected.";
    }
}
