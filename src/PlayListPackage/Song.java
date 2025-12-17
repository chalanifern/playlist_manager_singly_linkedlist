package PlayListPackage;

public class Song {

	private String songId;
	private String songName;
	private String author;
	
	public Song(String songId, String songName, String author)
	{
		this.songId = songId;
		this.songName = songName;
		this.author = author;
	}
	
	public String getSongId()
	{
		return songId;
	}
	
	@Override
	public String toString()
	{
		return "Song =>  Id: " + songId + ", Song Name: " + songName + ", Author: " + author;
	}
}
