package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: PG */
/* renamed from: nq  reason: default package */
/* loaded from: classes.dex */
public abstract class nq {
    public boolean b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public ofi d;

    public nq(boolean z) {
        this.b = z;
    }

    public abstract void b();

    public void c(mx mxVar) {
        ogo.e(mxVar, "backEvent");
    }

    public void d(mx mxVar) {
        ogo.e(mxVar, "backEvent");
    }

    public final void e(my myVar) {
        this.c.add(myVar);
    }

    public final void f(my myVar) {
        this.c.remove(myVar);
    }

    public final void g(boolean z) {
        this.b = z;
        ofi ofiVar = this.d;
        if (ofiVar != null) {
            ofiVar.a();
        }
    }

    public void a() {
    }
}
