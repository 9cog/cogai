package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: cko  reason: default package */
/* loaded from: classes.dex */
public final class cko extends bjo implements ckq {
    public cko(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadServiceListener");
    }

    @Override // defpackage.ckq
    public final void e(String str) {
        Parcel a = a();
        a.writeString(str);
        z(2, a);
    }

    @Override // defpackage.ckq
    public final void f(boolean z) {
        Parcel a = a();
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        z(1, a);
    }

    @Override // defpackage.ckq
    public final void g(String str) {
        Parcel a = a();
        a.writeString(str);
        z(7, a);
    }

    @Override // defpackage.ckq
    public final void h(Bundle bundle) {
        Parcel a = a();
        bjq.c(a, bundle);
        z(6, a);
    }

    @Override // defpackage.ckq
    public final void i(String str) {
        Parcel a = a();
        a.writeString(str);
        z(3, a);
    }

    @Override // defpackage.ckq
    public final void j(boolean z) {
        Parcel a = a();
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        z(8, a);
    }

    @Override // defpackage.ckq
    public final void k() {
        z(4, a());
    }

    @Override // defpackage.ckq
    public final void l() {
        z(5, a());
    }

    @Override // defpackage.ckq
    public final void m(Bundle bundle) {
        throw null;
    }
}
