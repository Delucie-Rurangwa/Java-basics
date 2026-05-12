public class Post {
        // 1. These are the "Attributes" (the data)
        String username;
        String message;
        int likes;

        // 2. This is the "Method" (the action)
          public void showPostInfo() {
            System.out.println("--- Social Media Post ---");
            System.out.println("User: " + username);
            System.out.println("Content: " + message);
            System.out.println("Total Likes: " + likes);
            System.out.println("-------------------------");
        }
}
