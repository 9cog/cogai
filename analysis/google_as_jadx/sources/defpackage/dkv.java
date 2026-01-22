package defpackage;
/* compiled from: PG */
/* renamed from: dkv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dkv implements Runnable {
    public final /* synthetic */ dkw a;
    private final /* synthetic */ int b;

    public /* synthetic */ dkv(dkw dkwVar, int i) {
        this.b = i;
        this.a = dkwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            dkw dkwVar = this.a;
            dkwVar.e.clear();
            dkwVar.d.clear();
            dkwVar.i = -1;
            return;
        }
        dkw dkwVar2 = this.a;
        if (!dkwVar2.e.isEmpty() && ((chu) hgz.v(dkwVar2.e)).j() != chq.CONTEXT_SWITCH) {
            dkwVar2.e.add(new che());
        }
    }
}
