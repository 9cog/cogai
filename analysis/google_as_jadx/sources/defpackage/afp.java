package defpackage;
/* compiled from: PG */
/* renamed from: afp  reason: default package */
/* loaded from: classes.dex */
public abstract class afp {
    protected abstract String a();

    protected abstract void b(ajk ajkVar, Object obj);

    public final void c(bdx bdxVar, Iterable iterable) {
        ogo.e(bdxVar, "connection");
        aih l = bdxVar.l(a());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    b(l, obj);
                    l.m();
                    l.k();
                    wn.R(bdxVar);
                }
            }
        } finally {
            l.j();
        }
    }
}
