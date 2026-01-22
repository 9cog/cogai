package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: qf  reason: default package */
/* loaded from: classes.dex */
public final class qf {
    static final qf a;
    static final qf b;
    final boolean c;
    final Throwable d;

    static {
        if (qn.a) {
            b = null;
            a = null;
            return;
        }
        b = new qf(false, null);
        a = new qf(true, null);
    }

    public qf(boolean z, Throwable th) {
        this.c = z;
        this.d = th;
    }
}
