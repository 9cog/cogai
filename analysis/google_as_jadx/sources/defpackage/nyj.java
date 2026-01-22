package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nyj  reason: default package */
/* loaded from: classes.dex */
public final class nyj implements nti {
    final /* synthetic */ nym a;

    public nyj(nym nymVar) {
        this.a = nymVar;
    }

    @Override // defpackage.nti
    public final npg a() {
        boolean z;
        nym nymVar = this.a;
        if (nymVar.g != Long.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        nud nudVar = nymVar.d;
        nud nudVar2 = nymVar.e;
        nzj nzjVar = nymVar.f;
        return new nyl(nudVar, nudVar2, nymVar.c(), nzjVar, nymVar.i, z, nymVar.g, nymVar.h, nymVar.j);
    }
}
