package defpackage;
/* compiled from: PG */
/* renamed from: ose  reason: default package */
/* loaded from: classes.dex */
public class ose extends old {
    private final String a;
    private final osb d;

    public ose(int i, int i2, long j, String str) {
        this.a = str;
        this.d = new osb(i, i2, j, str);
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        osb.e(this.d, runnable, false, 6);
    }

    public void close() {
        this.d.close();
    }

    public final void e(Runnable runnable, boolean z) {
        this.d.a(runnable, true, z);
    }

    @Override // defpackage.okd
    public final void f(oeo oeoVar, Runnable runnable) {
        osb.e(this.d, runnable, true, 2);
    }
}
