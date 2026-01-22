package defpackage;
/* compiled from: PG */
/* renamed from: gmr  reason: default package */
/* loaded from: classes.dex */
abstract class gmr {
    public static gmq e() {
        gmc gmcVar = new gmc();
        gmcVar.b("");
        ncc nccVar = ncc.a;
        if (nccVar != null) {
            gmcVar.a = nccVar;
            return gmcVar;
        }
        throw new NullPointerException("Null snapshot");
    }

    public abstract long a();

    public abstract ncc b();

    public abstract String c();

    public abstract int d();
}
