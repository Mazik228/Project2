package search_engine;

/**
 * Maksym Nikulin
 * The Search_Results class represents a single result returned by the search engine.
 * It contains a Song object and its corresponding relevance score based on the TF / IDF model.
 */
/**
 * 
 */
public class Search_Results implements Comparable<Search_Results> {
	
	// The song associated with this search result
    private Songs song;
    
    // The relevance score of the song
    private double score;

    /**
     * Constructs a Search_Results object with a given song and score.
     *
     * @param song  the song associated with the result
     * @param score the relevance score of the song
     */
    public Search_Results(Songs song, double score) {
        this.song = song;
        this.score = score;
    }

    public Songs getSong() {
        return song;
    }

    public double getScore() {
        return score;
    }

    
    /**
     *Compares Search_Results object with another one based on score
     *@return integer (negative\positive\zero) based on the comparison
     */
    @Override
    public int compareTo(Search_Results other) {
        return Double.compare(this.score, other.score); // min-heap style
    }

    
    /**
     *Returns a string representation of the search result, including
     * the song information and its formatted score.
     */
    @Override
    public String toString() {
        return song.toString() + " | score=" + String.format("%.4f", score);
    }
}