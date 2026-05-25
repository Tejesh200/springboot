package jar;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class M {
        @GetMapping("/")
        public String get() {
            return "Hello";
        }


}
