package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: btx  reason: default package */
/* loaded from: classes.dex */
public final class btx extends bjo implements btz {
    public btx(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckService");
    }

    @Override // defpackage.btz
    public final void e(btw btwVar) {
        Parcel a = a();
        bjq.e(a, btwVar);
        d(2, a);
    }

    @Override // defpackage.btz
    public final void f(btw btwVar) {
        Parcel a = a();
        bjq.e(a, btwVar);
        d(1, a);
    }
}
