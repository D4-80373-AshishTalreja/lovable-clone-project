package Projects.lovable_project.controller;


import Projects.lovable_project.dto.Plan.PlanResponse;
import Projects.lovable_project.dto.checkout.CheckOutRequest;
import Projects.lovable_project.dto.checkout.CheckoutResponse;
import Projects.lovable_project.dto.subscription.PortalResponse;
import Projects.lovable_project.dto.subscription.SubscriptionResponse;
import Projects.lovable_project.service.PlanService;
import Projects.lovable_project.service.SubscriptionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class BillingController {

     PlanService planService;
     SubscriptionService subscriptionService;

    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans(){
            return ResponseEntity.status(HttpStatus.OK).body(planService.getAllActivePlans());
    }

    @GetMapping("/api/me/subscription")
    public ResponseEntity<SubscriptionResponse> getMySubscription(){
           Long userId = 1L;
           return  ResponseEntity.ok(subscriptionService.getCurrentSunscriptioon());
    }
    @GetMapping("/api/stripe/checkout")
    public ResponseEntity<CheckoutResponse> createCheckOutResponse(
            @RequestBody CheckOutRequest request
    ){
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.createCheckOutSessionUrl(request,userId));
    }

    public ResponseEntity<PortalResponse> openCustomerPortal(){
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.openCustomerPortal(userId));
    }

}
