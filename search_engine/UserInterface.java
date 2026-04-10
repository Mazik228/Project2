package search_engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


/**
 * Author: Will Davis
 * This class is created to give the user an interface with which to work.
 * The user will be able use the functionalities of the search engine by using
 * this prompt based user interface. The user can search for terms, view results,
 * and when they exit they will get to see their search history.
 *
 */
public class UserInterface {
	private Search_Engine engine;
	private List<String> searchHistory = new ArrayList<>();
	
	/**
	 * UserInterface constructor. Loads the data from the TSV
	 * @param filePath -file path to TSV file
	 * @throws IOException -if file can't be read
	 */
	public UserInterface(String filePath) throws IOException {
		this.engine = new Search_Engine();
		engine.loadAndBuildIdf(filePath);
	}
	
	/**
	 * Starts the actual UI. Prompts user to enter their name and 
	 * prints a welcome message, while prompting the user to enter a query or
	 * type EXIT to leave.
	 * Inside loop, accepts queries and prints the results of those
	 * queries until the user decides to exit, at which point it prints
	 * search history and a goodbye message.
	 */
	public void start() {
		
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name = scn.nextLine();
		System.out.println("Welcome, " + name + "! Enter a query, or type EXIT in order to quit the program.");
		
		String query = scn.nextLine();
		while(!query.equals("EXIT")) {
			searchHistory.add(query);
			try {
				ArrayList<Search_Results> results = engine.searchTop(query,5);
				System.out.println("Search: "+query);
				System.out.println("Results:");
				for(int i = 0; i< results.size(); i++) {
					//Prints results as (i+1) so top result is listed as 1 rather than 0 based index, while printing results at the index
					System.out.println((i+1)+". "+ results.get(i));
				}
				
			}
			//catches file reading errors while searching
			catch(IOException e) {
				e.printStackTrace();
			}
			
			System.out.println("Enter another query, or EXIT to quit");
			query = scn.nextLine();
			
			
		}
		System.out.println("Search History: ");
		System.out.println(searchHistory);
		System.out.println("Goodbye, "+name+"!");
		scn.close();
		}
	/**
	 * Searches for songs that match the query
	 * @param query -User search
	 * @return -List of top 5 songs
	 * @throws IOException -if file can't be read
	 */
	public ArrayList<Search_Results> search(String query) throws IOException {
	    return engine.searchTop(query,5);
	}
}


