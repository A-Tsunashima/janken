package oit.is.z2762.kaizi.model;

public class Janken {
  private String userHand;
  private String cpuHand = "グー";
  private String result;

  public Janken(String userHand) {
    this.userHand = userHand;
    this.result = judge(userHand, cpuHand);
  }

  private String judge(String user, String cpu) {
    if (user.equals(cpu))
      return "あいこ";
    if (user.equals("チョキ") && cpu.equals("グー"))
      return "負け";
    if (user.equals("グー") && cpu.equals("チョキ"))
      return "勝ち";
    if (user.equals("パー") && cpu.equals("グー"))
      return "勝ち";
    return "負け";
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
}
