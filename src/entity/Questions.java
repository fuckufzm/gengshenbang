package entity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.stream.Stream;

public class Questions {
    private String question;
    private String ans_A;
    private String ans_B;
    private String ans_C;
    private String ans_D;
    private char ans;
    private int id;

    public Questions(int id,String question, String ans_A, String ans_B, String ans_C, String ans_D, char ans) {
        this.id=id;
        this.question = question;
        this.ans_A = ans_A;
        this.ans_B = ans_B;
        this.ans_C = ans_C;
        this.ans_D = ans_D;
        this.ans = ans;
    }

}
