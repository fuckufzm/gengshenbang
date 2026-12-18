package service;

import entity.Card;
import entity.Player;

public class Draw {
    public Draw() {
    }
    /*
         负责人　炮鸽
         功能　调用 Draw.draw 抽卡，展示结果
               抽卡失败时提示玩家
               注意只抽一次
               先随机稀有度，再在对应卡池找卡片
               调用player.add()方法更新统计
         参数　Player
         返回值　抽出的卡
         */
    public Card draw(Player player){
        //抽卡逻辑
        return null;
    }


    //这个是传入稀有度抽卡，在对应的稀有度卡池里抽取
    //用于合成抽卡
    public Card draw_1(Player player, int rarity){

        return null;
    }


}
