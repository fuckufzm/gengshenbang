package service;

import entity.Card;

import java.util.List;

public class Read_card {
    public Read_card() {
    }

    /*
        负责人　莲花落
        功能 :卡的信息文件存放在resource文件夹中
                按照id,名称,稀有度,文案读取
                每张卡都要新建一个Card id0 (id1 id2 id3...idn)看情况是从0开始还是从1开始
                把对应的数据保存在对应对象的属性中
                返回List,对应所有这个稀有度的卡，注意把ssr sr r ur 分开存

                音频存放在resource/audio文件夹中
                要把文件路径保存在Card.audio中
                注意文件编号要和Card的id一致
                注意:是给Card的audio属性赋值，方便读取

                这个方法使用在Cardpool中
        参数　int rarity
        返回值　List<Card>
        */
    public List<Card> read_card(int rarity){

        return null;
    }
}
