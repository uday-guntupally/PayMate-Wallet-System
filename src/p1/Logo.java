package p1;
class PayMateLogo {
    	// ANSI escape codes
    	public static final String RESET = "\u001B[0m";
    	public static final String CYAN = "\u001B[36m";

    	public static final String[] RAINBOW = {
        	"\u001B[31m", // Red
        	"\u001B[33m", // Yellow
        	"\u001B[32m", // Green
        	"\u001B[36m", // Cyan
        	"\u001B[34m", // Blue
        	"\u001B[35m"  // Magenta
    	};

    	// Set your assumed terminal width here
    	public static final int TERMINAL_WIDTH = 100;

   	public void print(){
        	String[] cyanLogo = {
            	"██████╗   █████╗  ██╗   ██╗███╗   ███╗ █████╗ ████████╗███████╗",
            	"██╔══██╗ ██╔══██╗ ╚██╗ ██╔╝████╗ ████║██╔══██╗╚══██╔══╝██╔════╝",
            	"██████╔╝ ███████║  ╚████╔╝ ██╔████╔██║███████║   ██║   █████╗  ",
            	"██╔═══╝  ██╔══██║   ╚██╔╝  ██║╚██╔╝██║██╔══██║   ██║   ██╔══╝  ",
            	"██║      ██║  ██║    ██║   ██║ ╚═╝ ██║██║  ██║   ██║   ███████╗",
            	"╚═╝      ╚═╝  ╚═╝    ╚═╝   ╚═╝     ╚═╝╚═╝  ╚═╝   ╚═╝   ╚══════╝"
        	};

        	String welcome = ">>> WELCOME TO PAYMATE <<<";

        	// Print PAYMATE logo in cyan and center
        	for (String line : cyanLogo) {
            		System.out.println(centerText(CYAN + line + RESET));
        	}
		String tagLine = " \" Pay Smart. Travel Easy. Live Free. \"";
		center(tagLine);
        	System.out.println();
        	printRainbowLineCentered(welcome);
    	}

    	// Custom method to repeat spaces
    	public static String repeat(String s, int count) {
        	StringBuilder sb = new StringBuilder();
        	for (int i = 0; i < count; i++) {
            		sb.append(s);
        	}
        	return sb.toString();
    	}

    	// Center a plain string
    	public static String centerText(String text) {
        	int padding = (TERMINAL_WIDTH - removeAnsiCodes(text).length()) / 2;
        	return repeat(" ", Math.max(0, padding)) + text;
    	}

    	// Remove ANSI codes for length calculation
    	public static String removeAnsiCodes(String text) {
        	return text.replaceAll("\u001B\\[[;\\d]*m", "");
    	}
	public static void center(String text){
		int padding = (TERMINAL_WIDTH - text.length()) / 2;
        	System.out.print(repeat(" ", Math.max(0, padding)));
		System.out.println(text);
	}

    	// Center and print rainbow text
    	public static void printRainbowLineCentered(String text) {
        	int padding = (TERMINAL_WIDTH - text.length()) / 2;
        	System.out.print(repeat(" ", Math.max(0, padding)));

        	int colorIndex = 0;
        	for (char c : text.toCharArray()) {
            		String color = RAINBOW[colorIndex % RAINBOW.length];
            		System.out.print(color + c);
            		if (c != ' ') {
                		colorIndex++;
            		}
        	}
        	System.out.println(RESET);
    	}
}
