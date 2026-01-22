package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: btu  reason: default package */
/* loaded from: classes.dex */
public final class btu extends bjo implements btw {
    public btu(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback");
    }

    @Override // defpackage.btw
    public final void e(int i) {
        Parcel a = a();
        a.writeInt(i);
        d(2, a);
    }

    @Override // defpackage.btw
    public final void f(int i, long j) {
        Parcel a = a();
        a.writeInt(i);
        a.writeLong(j);
        d(1, a);
    }
}
