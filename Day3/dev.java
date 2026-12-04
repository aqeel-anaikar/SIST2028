class VoterAgeLimitException extends Exception{
    public VoterAgeLimitException(String messege){
        super(messege);
    }
}
public class dev {
        public static boolean verifyAge(int age)throws Exception{
            if(age<18){
                throw new VoterAgeLimitException("Not elegible for vote");
            }
            return true;
        }

    public static void main(String[] args) {
        try{   
            System.out.println(verifyAge(15));
        }catch(Exception e){
            System.err.println(e);
        }
    }   
}