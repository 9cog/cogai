package defpackage;
/* compiled from: PG */
/* renamed from: cfz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cfz implements Runnable {
    public final /* synthetic */ cgc a;
    private final /* synthetic */ int b;

    public /* synthetic */ cfz(cgc cgcVar, int i) {
        this.b = i;
        this.a = cgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            cgc cgcVar = this.a;
            cgcVar.e(cgcVar.g, cgcVar.d.getActiveRecordingConfigurations());
            cgcVar.e = false;
            return;
        }
        cgc cgcVar2 = this.a;
        cgcVar2.b.execute(new cfz(cgcVar2, 1));
    }
}
