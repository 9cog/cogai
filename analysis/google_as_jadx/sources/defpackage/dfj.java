package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: dfj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dfj implements kza {
    public final /* synthetic */ dfr a;
    private final /* synthetic */ int b;

    public /* synthetic */ dfj(dfr dfrVar, int i) {
        this.b = i;
        this.a = dfrVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.b != 0) {
            Void r5 = (Void) obj;
            dfr dfrVar = this.a;
            try {
                if (!dfrVar.c && dfrVar.t.getAndSet(false)) {
                    dfrVar.n.x(true, Locale.US, true);
                } else {
                    dfrVar.n.D();
                }
            } catch (cug e) {
                dfrVar.b.b(e);
            }
            return null;
        }
        Void r52 = (Void) obj;
        dfr dfrVar2 = this.a;
        synchronized (dfrVar2.s) {
            dfrVar2.u = true;
            dfrVar2.v = false;
        }
        return null;
    }
}
