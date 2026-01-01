class Test
{
    
    public static final String ANSI_RESET = "\u001B[0m";
        public static final String ANSI_RED = "\u001B[31m";
        public static final String ANSI_GREEN = "\u001B[32m";
        public static final String ANSI_YELLOW = "\u001B[33m";
        public static final String ANSI_BLUE_BG = "\u001B[44m";
        public static final String ANSI_WHITE_BRIGHT = "\u001B[97m";
        public static final String ANSI_RED_BG = "\u001B[41m";

        String marksheet = 
        ANSI_BLUE_BG + ANSI_WHITE_BRIGHT + "==============================================" + ANSI_RESET + "\n" +
        ANSI_BLUE_BG + ANSI_WHITE_BRIGHT + "               OFFICIAL MARKSHEET              " + ANSI_RESET + "\n" +
        ANSI_BLUE_BG + ANSI_WHITE_BRIGHT + "==============================================" + ANSI_RESET + "\n\n" +

        "Name  :  " + ANSI_RED + "null" + ANSI_RESET + "\n" +
        "Course  :  " + ANSI_RED + "null" + ANSI_RESET + "\n" +
        "Roll No.:  " + ANSI_RED + "null" + ANSI_RESET + "\n\n" +

        "------------------------------------------------\n" +
        ANSI_YELLOW + "SUBJECT         TOTAL M.        OBTAINED M." + ANSI_RESET + "\n" +
        "------------------------------------------------\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        "------------------------------------------------\n" +
        "THEORY TOTAL    0.00            0.00\n" +
        "------------------------------------------------\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        ANSI_RED + "null            0               0" + ANSI_RESET + "\n" +
        "------------------------------------------------\n" +
        "PRACTICAL TOTAL 0.00            0\n" +
        "------------------------------------------------\n" +
        "THEORY TOTAL OBT    :   0.0/0.0\n" +
        "PRACTICAL TOTAL OBT :   0/0.0\n" +
        "GRAD TOTAL          :   0.0/0.0\n" +
        "------------------------------------------------\n" +
        "REMARK        :   " + ANSI_RED_BG + ANSI_WHITE_BRIGHT + "Year Back" + ANSI_RESET + "\n" +
        "PERCENTAGE    :   " + ANSI_RED + "NaN" + ANSI_RESET + "\n" +
        "GRADE         :   " + ANSI_RED + "F" + ANSI_RESET + "\n" +
        "------------------------------------------------";

    public static void main(String args[])
    {
        Test obj = new Test();

        System.out.println(obj.marksheet);

    }
}