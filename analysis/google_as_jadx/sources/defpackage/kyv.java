package defpackage;
/* compiled from: PG */
/* renamed from: kyv  reason: default package */
/* loaded from: classes.dex */
public abstract class kyv implements kza {
    @Override // defpackage.kza
    @Deprecated
    public final Object a(Object obj) {
        return c(obj);
    }

    protected abstract Object b(Object obj);

    public final Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = b(obj);
        hgz.at(b);
        return b;
    }
}
