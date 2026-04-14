package Projects.lovable_project.service;

import Projects.lovable_project.dto.checkout.CheckOutRequest;
import Projects.lovable_project.dto.checkout.CheckoutResponse;
import Projects.lovable_project.dto.subscription.PortalResponse;
import Projects.lovable_project.dto.subscription.SubscriptionResponse;
import org.springframework.stereotype.Service;

@Service
public interface SubscriptionService {
    public SubscriptionResponse getCurrentSunscriptioon();

    public CheckoutResponse createCheckOutSessionUrl(CheckOutRequest request, Long userId);

    public PortalResponse openCustomerPortal(Long userId);
}
