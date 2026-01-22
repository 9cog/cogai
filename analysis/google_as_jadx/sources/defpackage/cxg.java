package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: cxg  reason: default package */
/* loaded from: classes.dex */
public final class cxg extends bjo implements cxi {
    public cxg(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.captions.sessionservice.ISessionService");
    }

    @Override // defpackage.cxi
    public final void e() {
        d(2, a());
    }

    @Override // defpackage.cxi
    public final void f() {
        throw null;
    }

    @Override // defpackage.cxi
    public final void g(cxl cxlVar, cxf cxfVar) {
        Parcel a = a();
        bjq.c(a, cxlVar);
        bjq.e(a, cxfVar);
        d(1, a);
    }

    @Override // defpackage.cxi
    public final void h() {
        d(4, a());
    }
}
