package oit.is.z2762.kaizi.controller;

import java.security.Principal;

//import java.security.Principal;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import oit.is.z2762.kaizi.model.Janken;

/**
 * /jankenへのリクエストを扱うクラス authenticateの設定をしていれば， /jankenへのアクセスはすべて認証が必要になる
 */
@Controller
public class JankenController {

  /**
   * /janken: ログイン後または index.html のリンクで来る
   * entry=true が付いている場合のみ Hi を表示
   */
  @GetMapping("/janken")
  public String showJanken(
      @RequestParam(value = "entry", required = false) String entry,
      ModelMap model,
      Principal prin) {

    if (entry != null) {
      model.addAttribute("showGreeting", true);
      model.addAttribute("loginUser", prin.getName());
    } else {
      model.addAttribute("showGreeting", false);
    }

    model.addAttribute("showResult", false);
    return "janken";
  }

  /** じゃんけん対戦 */
  @GetMapping("/janken/{hand}")
  public String playJanken(
      @PathVariable String hand,
      ModelMap model,
      Principal prin) {

    Janken janken = new Janken(hand);

    model.addAttribute("loginUser", prin.getName());
    model.addAttribute("userHand", janken.getUserHand());
    model.addAttribute("cpuHand", janken.getCpuHand());
    model.addAttribute("result", janken.getResult());

    model.addAttribute("showGreeting", false); // ここでは挨拶なし
    model.addAttribute("showResult", true);

    return "janken";
  }
}
