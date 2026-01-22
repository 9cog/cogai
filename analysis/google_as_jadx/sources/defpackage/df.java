package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: df  reason: default package */
/* loaded from: classes.dex */
public final class df implements Runnable {
    final /* synthetic */ ds a;
    private final /* synthetic */ int b;

    public df(ds dsVar, int i) {
        this.b = i;
        this.a = dsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ds dsVar = this.a;
            if ((dsVar.F & 1) != 0) {
                dsVar.y(0);
            }
            ds dsVar2 = this.a;
            if ((dsVar2.F & 4096) != 0) {
                dsVar2.y(108);
            }
            ds dsVar3 = this.a;
            dsVar3.E = false;
            dsVar3.F = 0;
            return;
        }
        ds dsVar4 = this.a;
        dsVar4.o.showAtLocation(dsVar4.n, 55, 0, 0);
        this.a.z();
        if (this.a.I()) {
            this.a.n.setAlpha(0.0f);
            ds dsVar5 = this.a;
            bdx j = wt.j(dsVar5.n);
            j.w(1.0f);
            dsVar5.I = j;
            this.a.I.y(new de(this));
            return;
        }
        this.a.n.setAlpha(1.0f);
        this.a.n.setVisibility(0);
    }
}
