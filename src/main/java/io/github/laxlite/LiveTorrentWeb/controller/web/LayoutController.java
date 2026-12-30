package io.github.laxlite.LiveTorrentWeb.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class LayoutController {
    private static final String FRAGMENT_HOME_PATH = "/fragment/home";
    private static final String FRAGMENT_HOME_NAME = "home";
    private static final String FRAGMENT_ACCOUNT_PATH = "/fragment/account";
    private static final String FRAGMENT_ACCOUNT_NAME = "account";
    private static final String FRAGMENT_SEARCH_PATH = "/fragment/search";
    private static final String FRAGMENT_SEARCH_NAME = "search";
    private static final String FRAGMENT_FAVORITE_PATH = "/fragment/favorite";
    private static final String FRAGMENT_FAVORITE_NAME = "favorite";

    @GetMapping("/")
    public String getLayout(
            @CookieValue(value = "last_template", defaultValue = "/fragment/home") String templateName,
            @CookieValue(value = "last_fragment", defaultValue = "home") String fragmentName,
            Model model) {
        model.addAttribute("templateName", templateName);
        model.addAttribute("fragmentName", fragmentName);
        return "layout";
    }

    @GetMapping("/{page}")
    public String getSearchFragment(@PathVariable String page, Model model){
        switch (page) {
            case "home": {
                model.addAttribute("templateName", FRAGMENT_HOME_PATH);
                model.addAttribute("fragmentName", FRAGMENT_HOME_NAME);
                break;
            }
            case "account": {
                model.addAttribute("templateName", FRAGMENT_ACCOUNT_PATH);
                model.addAttribute("fragmentName", FRAGMENT_ACCOUNT_NAME);
                break;
            }
            case "search": {
                model.addAttribute("templateName", FRAGMENT_SEARCH_PATH);
                model.addAttribute("fragmentName", FRAGMENT_SEARCH_NAME);
                break;
            }
            case "favorite": {
                model.addAttribute("templateName", FRAGMENT_FAVORITE_PATH);
                model.addAttribute("fragmentName", FRAGMENT_FAVORITE_NAME);
                break;
            }
            default: return "error/404";
        }
        return "layout";
    }

    @GetMapping("/fragment/home")
    public String getHomeFragment(Model model){
        return "fragment/home";
    }

    @GetMapping("/fragment/search")
    public String getSearchFragment(Model model){
        return "fragment/search";
    }

    @GetMapping("/fragment/account")
    public String getAccountFragment(Model model){
        return "fragment/account";
    }

    @GetMapping("/fragment/favorite")
    public String getFavoriteFragment(Model model){
        return "fragment/favorite";
    }
}
