package defpackage;

import android.os.Handler;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: abl  reason: default package */
/* loaded from: classes.dex */
public class abl extends abk {
    public abl() {
    }

    @Override // defpackage.abk
    public void h(Object obj) {
        abk.b("setValue");
        this.h++;
        this.f = obj;
        c(null);
    }

    public final void i(Object obj) {
        Object obj2;
        Object obj3;
        synchronized (this.b) {
            obj2 = this.g;
            obj3 = abk.a;
            this.g = obj;
        }
        if (obj2 != obj3) {
            return;
        }
        Runnable runnable = this.i;
        a aVar = ou.au().b;
        ow owVar = (ow) aVar;
        if (owVar.c == null) {
            synchronized (owVar.a) {
                if (((ow) aVar).c == null) {
                    ((ow) aVar).c = Handler.createAsync(Looper.getMainLooper());
                }
            }
        }
        owVar.c.post(runnable);
    }

    public abl(Object obj) {
        super(obj);
    }
}
