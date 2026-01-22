package defpackage;
/* compiled from: PG */
/* renamed from: afr  reason: default package */
/* loaded from: classes.dex */
public abstract class afr {
    protected abstract String a();

    protected abstract void b(ajk ajkVar, Object obj);

    public final void c(bdx bdxVar, Iterable iterable) {
        ogo.e(bdxVar, "connection");
        if (iterable == null) {
            return;
        }
        aih l = bdxVar.l(a());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    b(l, obj);
                    l.m();
                    l.k();
                }
            }
        } finally {
            l.j();
        }
    }

    public final void d(bdx bdxVar, Object obj) {
        ogo.e(bdxVar, "connection");
        aih l = bdxVar.l(a());
        try {
            b(l, obj);
            l.m();
        } finally {
            l.j();
        }
    }
}
