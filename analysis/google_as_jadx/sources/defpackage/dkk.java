package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
/* compiled from: PG */
/* renamed from: dkk  reason: default package */
/* loaded from: classes.dex */
public final class dkk {
    public static final lph a = flc.a;
    public static final Interpolator b = new LinearInterpolator();
    public final Context c;
    public final WindowManager d;
    public View e = null;

    public dkk(Context context, WindowManager windowManager) {
        this.c = context;
        this.d = windowManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        View view = this.e;
        if (view != null) {
            view.animate().alpha(1.0f).setInterpolator(b).setStartDelay(100L).setDuration(350L).withStartAction(new dkj(this, 1)).start();
        }
    }
}
