package Projects.lovable_project.controller;


import Projects.lovable_project.dto.Usage.TodayUsageResponse;
import Projects.lovable_project.service.UsageService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/usage")
@RequiredArgsConstructor
@RestController
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class UsageController {

         UsageService usageService;

        @GetMapping("today")
        public ResponseEntity<TodayUsageResponse> getTodayUsage(){
            Long userId = 1L;
            return ResponseEntity.ok(usageService.getTodayUsageOfUser(userId));
        }

}
