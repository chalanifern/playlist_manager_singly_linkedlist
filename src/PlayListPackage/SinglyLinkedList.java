package PlayListPackage;

public class SinglyLinkedList {

	Node head, tail;
	
	public SinglyLinkedList()
	{
		head = tail = null;
	}
	
	public boolean isEmpty()
	{
		return head == null;
	}
	
	public void insertFront(Song song)
	{
		Node newNode = new Node(song);
		
		if (isEmpty())
		{
			head = tail = newNode;
		}
		else
		{
			newNode.next = head;
			head = newNode;		
		}
	}
	
	public void insertRear(Song song)
	{
		Node newNode = new Node(song);
		
		if (isEmpty())
		{
			head = tail = newNode;
		}
		else
		{
			tail.next = newNode;
			tail = newNode;
		}
	}
	
	public void insertNext(String songId, Song song)
	{
		if (isEmpty())
		{
			System.out.println("PlayList is Empty");
			return;
		}
		
		Node current = head;
		
		while (current != null)
		{
			if(current.song.getSongId().equals(songId))
			{
				Node newNode = new Node(song);
				
				newNode.next = current.next;
				current.next = newNode;
				
				if(current == tail)
				{
					tail = newNode;
				}
				
				return;
			}
			
			current = current.next;
		}
		
		System.out.println("Song with ID " + songId + " not found");
	}
	
	
	public void deleteSong(String songId)
	{
		if(isEmpty())
		{
			System.out.println("PlayList is Empty");
			return;
		}
		
		if(head.song.getSongId().equals(songId))
		{
			head = head.next;
			
			if(head == null)
			{
				tail = null;
			}
			
			return;
		}
		
		Node current = head;
		
		while(current.next != null)
		{
			if(current.next.song.getSongId().equals(songId))
			{
				if(current.next == tail)
				{
					tail = current;
				}
				
				current.next = current.next.next;
				return;
			}
			
			current = current.next;
		}
		
		System.out.println("Song with ID " + songId + " not found");
	}
	
	
	public void searchSong(String songId)
	{
		if(isEmpty())
		{
			System.out.println("PlayList is Empty");
			return;
		}
		
		Node current = head;
		
		while(current != null)
		{
			if(current.song.getSongId().equals(songId))
			{
				System.out.println(current.song);
				return;
			}
			
			current = current.next;		
		}
		
		System.out.println("Song ID " + songId + " doesn't match");
	}
	
	
	public void displayPlayList()
	{
		if(isEmpty())
		{
			System.out.println("PlayList is Empty");
			return;
		}
		
		Node current = head;
		
		while(current != null)
		{
			System.out.println(current.song);
			current = current.next;
		}
		
	}
	
	

}
