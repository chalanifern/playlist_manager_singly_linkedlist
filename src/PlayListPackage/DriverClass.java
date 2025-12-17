package PlayListPackage;

import java.util.Scanner;

public class DriverClass {
	
	public static void main(String[] args)
	{
		SinglyLinkedList playList = new SinglyLinkedList();
		Scanner sc = new Scanner(System.in);
		
		int choice;
		
		do {
			System.out.println("\n===== PlayList Manager =====");
			System.out.println("1. Add Song at Front");
			System.out.println("2. Add Song at Rear");
			System.out.println("3. Add Song after to a Song");
			System.out.println("4. Search a Song");
			System.out.println("5. Display PlayList");
			System.out.println("6. Delete a Song");
			System.out.println("0. Exist PlayList Manager");
			
			System.out.print("Enter your choice: ");
			
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
			case 1:
				System.out.print("Enter Song ID: ");
				String sFId = sc.nextLine();
				
				System.out.print("Enter Song Name");
				String sFName = sc.nextLine();
				
				System.out.print("Enter Song Author");
				String sFAuthor = sc.nextLine();
				
				playList.insertFront(new Song(sFId, sFName, sFAuthor));
				System.out.println("Song added at front");
				break;	
				
			case 2:
				System.out.print("Enter Song ID");
				String sRId = sc.nextLine();
				
				System.out.print("Enter Song Name");
				String sRName = sc.nextLine();
				
				System.out.print("Enter Song Author");
				String sRAuthor = sc.nextLine();
				
				playList.insertRear(new Song(sRId, sRName, sRAuthor));
				System.out.println("Song add at Rear");
				break;
			
			case 3:
				System.out.println("Enter an Existing SongId");
				String eSId = sc.nextLine();
				
				System.out.print("Enter Song ID");
				String sNId = sc.nextLine();
				
				System.out.print("Enter Song Name");
				String sNName = sc.nextLine();
				
				System.out.print("Enter Song Author");
				String sNAuthor = sc.nextLine();
				
				playList.insertNext(eSId,new Song(sNId, sNName, sNAuthor));
				System.out.println("Song add after " + eSId );
				break;
				
			case 4:
				System.out.print("Enter the Song Id to Search");
				String sSId = sc.nextLine();
				
				playList.searchSong(sSId);
				break;
				
			case 5:
				System.out.print("PlayList: ");
				playList.displayPlayList();
				break;
				
			case 6:
				System.out.print("Enter a Song Id to delete");
				String dSId = sc.nextLine();
				playList.deleteSong(dSId);
				break;
				
			case 0: 
				System.out.println("Exiting PlayList Manager..");
				break;
				
			default:
				System.out.println("Invalid choice. Try Again");
			}
			
		}while(choice != 0);
		
		sc.close();			
	}
}
