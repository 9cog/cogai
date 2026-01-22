package defpackage;
/* compiled from: PG */
/* renamed from: nlq  reason: default package */
/* loaded from: classes.dex */
public final class nlq implements maa {
    final /* synthetic */ njv a;
    final /* synthetic */ nmv b;
    final /* synthetic */ niy c;
    final /* synthetic */ njw d;

    public nlq(njv njvVar, nmv nmvVar, niy niyVar, njw njwVar) {
        this.a = njvVar;
        this.b = nmvVar;
        this.c = niyVar;
        this.d = njwVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.a.a(nkf.j.e(th).f("Authorization future failed"), new niy());
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        nkf nkfVar = (nkf) obj;
        if (!nkfVar.h()) {
            this.a.a(nkfVar, new niy());
            return;
        }
        nmv nmvVar = this.b;
        njv njvVar = this.a;
        try {
            nmvVar.a.set(this.d.a(njvVar, this.c));
            nmvVar.a();
        } catch (RuntimeException e) {
            njvVar.a(nkf.j.e(e).f("Failed to start server call after authorization check"), new niy());
        }
    }
}
