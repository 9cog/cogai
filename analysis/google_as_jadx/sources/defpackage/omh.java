package defpackage;
/* compiled from: PG */
/* renamed from: omh  reason: default package */
/* loaded from: classes.dex */
public final class omh {
    public static final ThreadLocal a = new ThreadLocal();

    public static final oky a() {
        ThreadLocal threadLocal = a;
        oky okyVar = (oky) threadLocal.get();
        if (okyVar == null) {
            ojk ojkVar = new ojk(Thread.currentThread());
            threadLocal.set(ojkVar);
            return ojkVar;
        }
        return okyVar;
    }
}
