package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ivs  reason: default package */
/* loaded from: classes.dex */
public final class ivs extends bjo implements ivu {
    public ivs(IBinder iBinder) {
        super(iBinder, "com.google.android.libraries.micore.superpacks.service.IRegisterManifestCallback");
    }

    @Override // defpackage.ivu
    public final void e(String str) {
        Parcel a = a();
        a.writeString(str);
        d(2, a);
    }

    @Override // defpackage.ivu
    public final void f(ijj ijjVar) {
        Parcel a = a();
        bjq.c(a, ijjVar);
        d(1, a);
    }
}
