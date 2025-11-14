package socketdemo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class IndexController {

    @GetMapping(path = "index")
    public String auth(Model model, HttpServletRequest request) {
        var requestUrl = request.getRequestURL().toString();
        var webSocketAddress = requestUrl.replace("http", "ws").replace("index", "echoHandler");
        model.addAttribute("webSocket", webSocketAddress);
        return "index";
    }
}
