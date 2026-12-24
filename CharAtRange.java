public class CharAtRange
{
    char alphabet;
    public CharAtRange(){

    }
    public CharAtRange(char alphabet)
    {
            this.alphabet=alphabet;
    }
    public static void checkRange(char alphabet)
    {
        char letter=Character.toUpperCase(alphabet);
        if(letter>='A' && letter<='M') {
            System.out.println(alphabet + " is Lies between 'A' and  'M' !");
        }
        else {
            System.out.println(alphabet + " is Lies between 'N' and  'Z' !");
        }
    }
}