package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nds  reason: default package */
/* loaded from: classes.dex */
public final class nds implements aba {
    final /* synthetic */ ndt a;

    public nds(ndt ndtVar) {
        this.a = ndtVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        if (aaxVar == aax.ON_DESTROY) {
            ndt ndtVar = this.a;
            ndtVar.a = null;
            ndtVar.b = null;
            ndtVar.c = null;
        }
    }
}
