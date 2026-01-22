package defpackage;
/* compiled from: PG */
/* renamed from: cxr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cxr implements Runnable {
    public final /* synthetic */ cxv a;
    private final /* synthetic */ int b;

    public /* synthetic */ cxr(cxv cxvVar, int i) {
        this.b = i;
        this.a = cxvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            cxv cxvVar = this.a;
            if (i != 1) {
                cxvVar.b();
                return;
            }
            cxvVar.e.h();
            cxvVar.d.b(null);
            return;
        }
        cxv cxvVar2 = this.a;
        cxvVar2.e.i();
        cxvVar2.d.b(null);
    }
}
