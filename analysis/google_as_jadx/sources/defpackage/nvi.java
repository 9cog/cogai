package defpackage;
/* compiled from: PG */
/* renamed from: nvi  reason: default package */
/* loaded from: classes.dex */
final class nvi implements nvn {
    final /* synthetic */ int a;
    private final /* synthetic */ int b;

    public nvi(int i, int i2) {
        this.b = i2;
        this.a = i;
    }

    @Override // defpackage.nvn
    public final void a(nvw nvwVar) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                nvwVar.a.g(this.a);
                return;
            } else {
                nvwVar.a.k(this.a);
                return;
            }
        }
        nvwVar.a.l(this.a);
    }
}
