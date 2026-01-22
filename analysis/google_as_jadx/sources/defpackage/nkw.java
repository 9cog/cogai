package defpackage;
/* compiled from: PG */
/* renamed from: nkw  reason: default package */
/* loaded from: classes.dex */
public final class nkw implements aba {
    final /* synthetic */ nju a;

    public nkw(nju njuVar) {
        this.a = njuVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        if (aaxVar == aax.ON_DESTROY) {
            abcVar.J().d(this);
            ((nxa) this.a).d();
        }
    }
}
