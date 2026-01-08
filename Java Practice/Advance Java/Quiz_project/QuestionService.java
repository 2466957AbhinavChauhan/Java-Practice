
import java.util.Scanner;


public class QuestionService{

    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuestionService(){
        questions[0] = new Question("a",1,"A","B","C","D","What");
        questions[1] = new Question("b",2,"A","B","C","D","What");
        questions[2] = new Question("c",3,"A","B","C","D","What");
        questions[3] = new Question("d",4,"A","B","C","D","What");
        questions[4] = new Question("a",5,"A","B","C","D","What");
    }

    // public void displayQuestions(){
    //     // System.out.println("In display questions");

    //     for (Question q : questions) {
    //         // System.out.println(q.getQuestion());
    //         System.out.println(q.toString());
    //     }

    public void playQuiz(){
        int i=0 ;
         for (Question q : questions) {
            System.out.println("Question no. : "+ q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i++]=sc.nextLine();
        }

        for(String s : selection){
            System.out.println(s);
        }
    }
        public void printScore(){
            int score =0 ;

            for(int i =0 ; i<questions.length; i++){
                Question q = questions[i];
                String actualAns = q.getAnswer();
                String userAns = selection[i];

                if(actualAns.equals(userAns)){
                    score++;
                }


            }
            System.out.println("Your Score is : "+score);
        }
    
}