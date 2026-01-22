package defpackage;
/* compiled from: PG */
/* renamed from: dda  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dda implements Runnable {
    public final /* synthetic */ ddf a;
    private final /* synthetic */ int b;

    public /* synthetic */ dda(ddf ddfVar, int i) {
        this.b = i;
        this.a = ddfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ddf ddfVar = this.a;
            if (ddfVar.g() && !ddfVar.e.w()) {
                ddfVar.e.q(true);
                return;
            }
            return;
        }
        ddf ddfVar2 = this.a;
        if (!ddfVar2.e.x()) {
            ddfVar2.e.r(true);
        }
    }
}
