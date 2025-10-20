package oit.is.z2762.kaizi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import oit.is.z2762.kaizi.model.Janken;

@Controller
public class JankenController {

  @PostMapping("/janken")
  public String postJanken(@RequestParam String username, ModelMap model) {
    model.addAttribute("username", username);
    model.addAttribute("showGreeting", true);
    return "janken";
  }

  @GetMapping("/janken")
  public String getJanken(ModelMap model) {
    model.addAttribute("showGreeting", false);
    return "janken";
  }

  @GetMapping("/janken/{hand}")
  public String playJanken(@PathVariable String hand, ModelMap model) {
    Janken janken = new Janken(hand);
    model.addAttribute("userHand", janken.getUserHand());
    model.addAttribute("cpuHand", janken.getCpuHand());
    model.addAttribute("result", janken.getResult());
    model.addAttribute("showResult", true);
    model.addAttribute("showGreeting", false);
    return "janken";
  }

  @GetMapping("/")
  public String index() {
    return "index"; //index.htmlを表示
  }

}
