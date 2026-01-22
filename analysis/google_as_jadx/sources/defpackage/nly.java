package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: nly  reason: default package */
/* loaded from: classes.dex */
final class nly extends nmc {
    public final boolean a;
    private nkf h;
    private niy i;

    public nly(nlp nlpVar, nfs nfsVar, int i, boolean z) {
        super(nlpVar, nfsVar, i);
        this.a = z;
    }

    @Override // defpackage.nmc
    protected final void a(nkf nkfVar) {
        ((npd) this.g).a(nkfVar, npc.PROCESSED, new niy());
    }

    @Override // defpackage.nmc
    protected final void b() {
        nxr.d(this.f);
        this.f.c();
        m(nma.CLOSED);
        ((npd) this.g).a(this.h, npc.PROCESSED, this.i);
        o();
    }

    @Override // defpackage.nmc
    public final void c(int i, Parcel parcel) {
        niy a = nmg.a(parcel, this.c);
        nxr.d(this.f);
        ((npd) this.g).c(a);
    }

    @Override // defpackage.nmc
    public final void d(int i, Parcel parcel) {
        this.h = nxl.l(i, parcel);
        this.i = nmg.a(parcel, this.c);
    }

    @Override // defpackage.nmc
    public final boolean e() {
        return this.a;
    }
}
