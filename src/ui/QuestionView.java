package ui;

import entity.Player;
import entity.Questions;

public class QuestionView {
    public QuestionView() {

    }

    public Questions showQuestion(Player player){
        //负责人：sorry
        //player里有question_answer,在这里面抽题，抽完题后要把这个题给去掉
        //然后把这个题打印出来
        //注意打印的是题目
        //提示输入答案，提示输入0退出该界面
        //返回的是question，就是这个问题，供Question()判断这个是否正确
        System.out.println("梗问答,答对有奖");
        System.out.println("输入答案对应选项，或输入0退出梗问答");

        return null;
    }
}
