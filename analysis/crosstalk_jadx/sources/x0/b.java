package x0;

import android.annotation.SuppressLint;
import android.view.accessibility.AccessibilityEvent;
/* loaded from: classes.dex */
public final class b {
    @SuppressLint({"WrongConstant"})
    public static int a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    public static void b(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setContentChangeTypes(i10);
    }
}
