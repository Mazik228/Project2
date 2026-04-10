package search_engine;

/**
 * Author: Will Davis
 * This Class is used to represent a single song from data.
 * It stores all relevant information to the song
 * such as title, year, views, artist, tag, and lyrics
 */
public class Songs {
	private int id;
	private String title; 
	private String tag;
	private String artist;
	private int year;
	private long views;
	private String lyrics;
	
	
	/**
	 * Constructor for class.
	 * @param id -identifier
	 * @param title -song title
	 * @param tag - what genre it is
	 * @param artist -name of the artist
	 * @param year -year song was released
	 * @param views -# of views
	 * @param lyrics -lyrics
	 */
	public Songs(int id, String title, String tag, String artist, int year, long views, String lyrics) {
		this.id = id;
		this.title = title;
		this.tag = tag;
		this.artist = artist;
		this.year = year;
		this.views=views;
		this.lyrics=lyrics;
	}
	
	/**
	 * returns string of song
	 */
	@Override
	public String toString() {
	    return "\"" + title + "\" by " + artist + " [" + tag + ", " + year + ", views=" + views + "]";
	}
	
	
	//Getters and setters for attributes
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getTag() {
		return tag;
	}
	public void setTag(String tag) {
		this.tag = tag;
	}
	public String getArtist() {
		return artist;
	}
	public void setArtist(String artist) {
		this.artist = artist;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public long getViews() {
		return views;
	}
	public void setViews(long views) {
		this.views = views;
	}
	public String getLyrics() {
		return lyrics;
	}
	public void setLyrics(String lyrics) {
		this.lyrics = lyrics;
	}
	
	
}
