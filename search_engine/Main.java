package search_engine;


/**
 * Author: Will Davis
 * This class creates a new UserInterface object called ui,
 * taking in fileName as the parameter. It then calls the start method
 * and runs the Prompt-Based UserInterface.
 * 
 */
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fileName = "/Users/williamdavis/Downloads/song_lyrics.tsv";
		try {
			UserInterface ui = new UserInterface(fileName);
			ui.start();
		}
		//In case file isn't found
		catch(Exception e){
			System.out.println("There has been an error starting the program:");
			e.printStackTrace();
		}
	}

}
