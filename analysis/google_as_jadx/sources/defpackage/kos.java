package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: kos  reason: default package */
/* loaded from: classes.dex */
public final class kos {
    private static kos e;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper(), new koq(this));
    public kor c;
    public kor d;

    private kos() {
    }

    public static kos a() {
        if (e == null) {
            e = new kos();
        }
        return e;
    }

    public final void b(kor korVar) {
        int i = korVar.a;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            if (i == -1) {
                i = 1500;
            } else {
                i = 2750;
            }
        }
        this.b.removeCallbacksAndMessages(korVar);
        Handler handler = this.b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, korVar), i);
    }

    public final void c() {
        kor korVar = this.d;
        if (korVar != null) {
            this.c = korVar;
            this.d = null;
            pac pacVar = (pac) ((WeakReference) korVar.c).get();
            if (pacVar != null) {
                Object obj = pacVar.a;
                Handler handler = kon.a;
                handler.sendMessage(handler.obtainMessage(0, obj));
                return;
            }
            this.c = null;
        }
    }

    public final boolean d(kor korVar, int i) {
        pac pacVar = (pac) ((WeakReference) korVar.c).get();
        if (pacVar == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(korVar);
        Object obj = pacVar.a;
        Handler handler = kon.a;
        handler.sendMessage(handler.obtainMessage(1, i, 0, obj));
        return true;
    }

    public final void e(pac pacVar) {
        synchronized (this.a) {
            if (g(pacVar)) {
                kor korVar = this.c;
                if (!korVar.b) {
                    korVar.b = true;
                    this.b.removeCallbacksAndMessages(korVar);
                }
            }
        }
    }

    public final void f(pac pacVar) {
        synchronized (this.a) {
            if (g(pacVar)) {
                kor korVar = this.c;
                if (korVar.b) {
                    korVar.b = false;
                    b(korVar);
                }
            }
        }
    }

    public final boolean g(pac pacVar) {
        kor korVar = this.c;
        if (korVar != null && korVar.a(pacVar)) {
            return true;
        }
        return false;
    }

    public final boolean h(pac pacVar) {
        kor korVar = this.d;
        if (korVar != null && korVar.a(pacVar)) {
            return true;
        }
        return false;
    }
}
