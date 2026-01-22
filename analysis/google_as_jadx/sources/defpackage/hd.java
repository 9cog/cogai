package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: hd  reason: default package */
/* loaded from: classes.dex */
public final class hd {
    public static final PorterDuff.Mode a = PorterDuff.Mode.SRC_IN;
    private static hd b;
    private ln c;

    public static synchronized PorterDuffColorFilter b(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter b2;
        synchronized (hd.class) {
            b2 = ln.b(i, mode);
        }
        return b2;
    }

    public static synchronized hd d() {
        hd hdVar;
        synchronized (hd.class) {
            if (b == null) {
                f();
            }
            hdVar = b;
        }
        return hdVar;
    }

    public static synchronized void f() {
        synchronized (hd.class) {
            if (b == null) {
                hd hdVar = new hd();
                b = hdVar;
                hdVar.c = ln.e();
                b.c.h(new anx());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized ColorStateList a(Context context, int i) {
        return this.c.a(context, i);
    }

    public final synchronized Drawable c(Context context, int i) {
        return this.c.c(context, i);
    }

    public final synchronized void e(Context context) {
        this.c.f(context);
    }

    public final synchronized Drawable g(Context context, int i) {
        return this.c.d(context, i, true);
    }
}
