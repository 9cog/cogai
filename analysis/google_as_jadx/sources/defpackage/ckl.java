package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ckl  reason: default package */
/* loaded from: classes.dex */
public final class ckl extends bjo implements ckn {
    public ckl(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService");
    }

    @Override // defpackage.ckn
    public final String e() {
        Parcel y = y(3, a());
        String readString = y.readString();
        y.recycle();
        return readString;
    }

    @Override // defpackage.ckn
    public final String f() {
        Parcel y = y(4, a());
        String readString = y.readString();
        y.recycle();
        return readString;
    }

    @Override // defpackage.ckn
    public final void g(ckq ckqVar) {
        Parcel a = a();
        bjq.e(a, ckqVar);
        z(12, a);
    }

    @Override // defpackage.ckn
    public final void h() {
        z(2, a());
    }

    @Override // defpackage.ckn
    public final void i(String str) {
        Parcel a = a();
        a.writeString(str);
        z(16, a);
    }

    @Override // defpackage.ckn
    public final void j(ckq ckqVar) {
        Parcel a = a();
        bjq.e(a, ckqVar);
        z(13, a);
    }

    @Override // defpackage.ckn
    public final void k(String str) {
        Parcel a = a();
        a.writeString(str);
        z(5, a);
    }

    @Override // defpackage.ckn
    public final void l(String str, cku ckuVar) {
        Parcel a = a();
        a.writeString(str);
        bjq.e(a, ckuVar);
        z(10, a);
    }

    @Override // defpackage.ckn
    public final void m(String str, String str2, ckk ckkVar, ckh ckhVar) {
        Parcel a = a();
        a.writeString(str);
        a.writeString(str2);
        bjq.e(a, ckkVar);
        bjq.e(a, ckhVar);
        z(9, a);
    }

    @Override // defpackage.ckn
    public final boolean n() {
        Parcel y = y(1, a());
        boolean f = bjq.f(y);
        y.recycle();
        return f;
    }
}
