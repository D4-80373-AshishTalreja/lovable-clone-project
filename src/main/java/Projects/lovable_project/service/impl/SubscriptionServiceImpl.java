package Projects.lovable_project.service.impl;

import Projects.lovable_project.dto.checkout.CheckOutRequest;
import Projects.lovable_project.dto.checkout.CheckoutResponse;
import Projects.lovable_project.dto.subscription.PortalResponse;
import Projects.lovable_project.dto.subscription.SubscriptionResponse;
import Projects.lovable_project.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSunscriptioon() {
        return null;
    }

    @Override
    public CheckoutResponse createCheckOutSessionUrl(CheckOutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
