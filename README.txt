Project 2 Search Engine creates a search engine that uses Term Frequency (TF)
and Inverse Document Frequency (IDF) to retrieve results, and uses a prompt-based
interface.
It reads from a large TSV file, parses and splits the file, and computes the TF and
IDF to return results that relate the most to the user's query. 

*Songs* - this class represents a single song from the data. It stores attributes
of the songs like title, artist, tag(genre), year, views, and lyrics. It also
consists of methods that allow for getting and setting of those values. This class
was created by Will Davis.

*UserInterface* - this class allows the user to interact with the search engine.
It is a prompt-based interface that greets the user once they enter their name, and
prompts them to enter a query or EXIT the program. Users can create as many queries
as they like, and upon exit, the user's search history is displayed, along with a 
goodbye message. This class was created by Will Davis.

*Main* - This class is used to run the interface. It creates an object of UserInterface
and from there, launches the interface. This class was created by Will Davis.

*Search_Engine* - this class loads the dataset, computes IDF values, stores TF
values on the fly, and performs TF-IDF search queries. This class was created by
Maksym Nikulin.

*Search_Results* - this class represents a search result containing a Songs object, 
along with its relevance score. This class was created by Maksym Nikulin.

*Search_Simulation*- this class records performance of engine by measuring total time
(end-start) to determine speed of search. Queries of differing lengths are called to 
determine both speed and accuracy of engine based on varying lengths of query. This
class was created by Maksym Nikulin, and modified by Will Davis.

Search Enhancement: To improve search quality, weights were assigned to the matches
found for TF and IDF based on whether they were part of the title or lyrics to the song.
If words in the query were in the title, they received 2.5x the weight that words found
in the lyrics were given. This enhancement was implemented within Search_Engine, by 
Maksym Nikulin.