package com.codingshuttle.ecommerce.order_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@RefreshScope
@Component
public class FeaturesEnableConfig {

    public boolean isUserTrackingEnabled() {
        return userTrackingEnabled;
    }

    public void setUserTrackingEnabled(boolean userTrackingEnabled) {
        this.userTrackingEnabled = userTrackingEnabled;
    }

    @Value("${features.user-tracking-enabled}")
    private boolean userTrackingEnabled;
}
