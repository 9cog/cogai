package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: ui  reason: default package */
/* loaded from: classes.dex */
public abstract class ui {
    public static Handler e() {
        return new Handler(Looper.getMainLooper());
    }

    public abstract void a(Typeface typeface);

    public abstract void b();

    public final void c(int i) {
        e().post(new Runnable() { // from class: uh
            @Override // java.lang.Runnable
            public final void run() {
                ui.this.b();
            }
        });
    }

    public final void d(final Typeface typeface) {
        e().post(new Runnable() { // from class: ug
            @Override // java.lang.Runnable
            public final void run() {
                ui.this.a(typeface);
            }
        });
    }
}
