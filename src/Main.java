import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        /*Scanner sc = new Scanner(System.in);
        //String line = sc.nextLine();
        System.out.println(sc.nextLine());*/
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while(true){
             String line=br.readLine();

             //if(line==null || line.isEmpty())
            if("END".equals(line)){
             break;
             }
             sb.append(line).append("\n");
        }
        System.out.println("Final text:"+"\n" + sb);
        System.out.println("Total Characters: " + countCharacters(sb));
        System.out.println("Total words: "+ countWords(sb));
        System.out.println("No. of senteces:" + countSentences(sb));
        System.out.println("Longest word: "+ longestWord(sb) + "\n" + "Shortest word: " + shortestWord(sb));
    }
    public static int countCharacters(StringBuilder sb){
        return sb.length();
    }
    public static int countWords(StringBuilder sb){
        if(sb==null){
            return 0;
        }
        boolean inWord=false;
        int count=0;
        for(int i=0;i<sb.length();i++){
            char c=sb.charAt(i);
            if(Character.isLetter(c) || c=='_'){
                if(!inWord){ //not inside a word but can see a character that is part of word
                    count++;
                    inWord=true;
                }
            } else{
                inWord=false;}
        }
        return count;
    }
    public static int countSentences(StringBuilder sb){
        if(sb==null){
            return 0;
        }
        String text=sb.toString();
        String[] s=text.trim().split("[.?!]+");
        int count=0;
        for(String sentence:s){
            if(!sentence.trim().isEmpty()){
                count++;
            }
        }
        return count;
    }
    public static String longestWord(StringBuilder sb){
        if(sb == null || sb.length() == 0) {
            return "";
        }
        String[] words = sb.toString()
                .replaceAll("[^A-Za-z]+", " ")
                .trim()
                .split("\\s+");

        String longest = words[0];

        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }

        return longest;
    }
    public static String shortestWord(StringBuilder sb){
        if (sb == null || sb.length() == 0) {
            return "";
        }
        String[] words = sb.toString()
                .replaceAll("[^A-Za-z]+", " ")
                .trim()
                .split("\\s+");

        String shortest = words[0];

        for (String w : words) {
            if (w.length() < shortest.length()) {
                shortest = w;
            }
        }

        return shortest;
    }

}