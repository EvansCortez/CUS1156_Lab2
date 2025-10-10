/* Project: Lab 2: Git
* Class: UniqueWords.java
* Author: Evans Cortez
* Date: October 10, 2025
* This program helps to find the unique words in a list of words.
* You must use the complete UniqueWord count in order to see if there any unique words.
*/
package CUS1156_Lab2;
import java.util.ArrayList;

public class UniqueWords
{
   /**
		counts the number of unique strings in a list
		@param list ArrayList of strings to be examined
		@return number of unique strings in the list
   */
   public static int countUnique(ArrayList<String> list)
   {
	  int count = 0;
	  
	  // --
	  // Loop through each element in the list and having the unique check.
      for (int i = 0; i < list.size(); i++)
      {		
         boolean isUnique = true;

         // --
		  // Check if this element appears earlier in the list
          for (int j = 0; j < list.size(); j++)
		 {
			if (list.get(i).equals(list.get(j))) 
			  {
				  isUnique = false;
				  break;
			  }
         if (isUnique) {
            count++;
         }
		 }
      }
	  return count;
   }

   public static void main(String[] args)
   {
      ArrayList <String> words = new ArrayList<>();
      words.add("apple");
	  words.add("orange");
	  words.add("blackboard");
	  words.add("apple");
	  words.add("orange");
	  words.add("sun");
	  words.add("moon");
   
	  int unique = countUnique(words);
      System.out.println(words + " has " + unique + " unique words");
   }
}


