package defpackage;

import android.view.WindowInsets;
import android.view.WindowManager;
/* compiled from: PG */
/* renamed from: dnp  reason: default package */
/* loaded from: classes.dex */
public final class dnp {
    private final WindowManager a;

    public dnp(WindowManager windowManager) {
        this.a = windowManager;
    }

    public final WindowInsets a() {
        return this.a.getCurrentWindowMetrics().getWindowInsets();
    }
}
