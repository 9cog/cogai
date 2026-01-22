package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: nmo  reason: default package */
/* loaded from: classes.dex */
final class nmo extends nmp {
    public niy a;
    public nkf b;
    public niy c;

    public nmo(nlp nlpVar, int i, nxr nxrVar) {
        super(nlpVar, i, nxrVar);
    }

    @Override // defpackage.nmp
    protected final int a(Parcel parcel) {
        nmg.b(parcel, this.a);
        return 0;
    }

    @Override // defpackage.nmp
    protected final int b(Parcel parcel) {
        int k = nxl.k(parcel, this.b);
        nmg.b(parcel, this.c);
        this.d.v(this.e);
        return k;
    }
}
