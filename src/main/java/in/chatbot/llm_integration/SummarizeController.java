package in.chatbot.llm_integration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/jarvis")
@CrossOrigin(origins = "http://localhost:4200")
public class SummarizeController {

    @Autowired
    private SummarizeService summarizeService;


    @PostMapping("/chatbot")
    public Flux<String> chat(@RequestBody String message){
       return summarizeService.chat(message);

    }
}
