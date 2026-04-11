package search_engine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


/**
 * Maksym Nikulin
 * 
 * The Search_Simulation class is used to demonstrate the work of the search engine and 
 * evaluate the performance and effectiveness of it.
 * 
 * It measures:
 * - The time required to build the search engine (IDF computation)
 * - The time required to process search queries
 */

public class Search_Simulation {
	
//	
//	 The main method runs the search simulation.
//    
//     Steps performed:
//     1. Loads the dataset and builds the IDF model
//     2. Measures the time required for initialization
//     3. Runs a set of predefined search queries
//     4. Measures search time for each query
//     5. Displays the top 5 search results for each Query

    public static void main(String[] args) {
        String fileName = "/Users/williamdavis/Downloads/song_lyrics.tsv";

            try {
                long buildStart = System.nanoTime();
                UserInterface ui = new UserInterface(fileName);
                long buildEnd = System.nanoTime();

                System.out.println("Build time: " + ((buildEnd - buildStart) / 1_000_000.0) + " ms");
                System.out.println();


                String[] queries = {
                	    "dance",
                	    "love",
                	    "going home",
                	    "feel good",
                	    "I can't remember",
                	    "living the good life",
                	    "looking for you",
                	    "staring up at the sky",
                	    "I never knew what love was",
                	    "wake up in the morning"
                };

                for (String query : queries) {
                    long searchStart = System.nanoTime();
                    //Will Davis, updated for better encapsulation (.search() returns engine.searchTop), and to format with my code
                    ArrayList<Search_Results> results = ui.search(query);
                    long searchEnd = System.nanoTime();

                    System.out.println("Query: " + query);
                    System.out.println("Search time: " + ((searchEnd - searchStart) / 1_000_000.0) + " ms");

                    for (int i = 0; i < results.size(); i++) {
                        System.out.println((i + 1) + ". " + results.get(i));
                    }
                    System.out.println();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
        