//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
                // 1. Create a new object from the Post blueprint
                Post firstPost = new Post();

                // 2. Set the data for this specific post
                firstPost.username = "Delucie_Coder";
                firstPost.message = "Hello everyone! I am building my first Java class.";
                firstPost.likes = 25;

        Post secondPost = new Post();
        secondPost.username = "ALU_Student";
        secondPost.message = "Java is getting easier!";
                // 3. Call the method to run the action
                firstPost.showPostInfo();
                secondPost.showPostInfo();
            }
}