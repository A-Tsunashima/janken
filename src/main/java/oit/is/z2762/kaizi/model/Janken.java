package oit.is.z2762.kaizi.model;

import java.util.Random;

public class Janken {

  private String userHand;
  private String cpuHand;
  private String result;

  public Janken(String userHand) {
    this.userHand = userHand;
    this.cpuHand = randomCpuHand(); // CPU の手をランダムに選択
    this.result = judge();
  }

  public String getUserHand() {
    return userHand;
  }

  public String getCpuHand() {
    return cpuHand;
  }

  public String getResult() {
    return result;
  }

  /** CPU の手をランダムに選ぶ */
  private String randomCpuHand() {
    String[] hands = { "グー", "チョキ", "パー" };
    Random rand = new Random();
    return hands[rand.nextInt(hands.length)];
  }

  /** じゃんけん判定 */
  private String judge() {
    if (userHand.equals(cpuHand)) {
      return "あいこ";
    }

    if ((userHand.equals("グー") && cpuHand.equals("チョキ"))
        || (userHand.equals("チョキ") && cpuHand.equals("パー"))
        || (userHand.equals("パー") && cpuHand.equals("グー"))) {
      return "勝ち";
    }

    return "負け";
  }
}
