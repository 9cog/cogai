package defpackage;

import android.view.View;
import android.view.WindowManager;
/* compiled from: PG */
/* renamed from: dmf  reason: default package */
/* loaded from: classes.dex */
public final class dmf {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flc.a;
    private final WindowManager c;
    private final View d;

    public dmf(WindowManager windowManager, View view) {
        this.c = windowManager;
        this.d = view;
    }

    public final void a(int i) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.d.getLayoutParams();
        if (i == 1) {
            ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/TypingWindowFlagManager", "setWindowFocusable", 37, "TypingWindowFlagManager.java")).s("setWindowFocusable(): setting window - focusable");
            layoutParams.flags &= -9;
        } else {
            ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/TypingWindowFlagManager", "setWindowFocusable", 40, "TypingWindowFlagManager.java")).s("setWindowFocusable(): setting window - NOT foucsable");
            layoutParams.flags |= 8;
        }
        if (this.d.isAttachedToWindow()) {
            this.c.updateViewLayout(this.d, layoutParams);
        }
    }
}
