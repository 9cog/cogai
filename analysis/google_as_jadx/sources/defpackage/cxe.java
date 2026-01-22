package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: cxe  reason: default package */
/* loaded from: classes.dex */
public final class cxe extends bjp implements cxf {
    public final long a;
    final /* synthetic */ long b;
    public final /* synthetic */ ddi c;

    public cxe() {
        super("com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionCallback");
    }

    @Override // defpackage.cxf
    public final void e() {
        this.c.c.execute(new ddh(this, 3));
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            e();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxe(ddi ddiVar, long j) {
        super("com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionCallback");
        this.b = j;
        this.c = ddiVar;
        this.a = j;
    }
}
