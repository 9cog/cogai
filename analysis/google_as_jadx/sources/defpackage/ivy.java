package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;
/* compiled from: PG */
/* renamed from: ivy  reason: default package */
/* loaded from: classes.dex */
public final class ivy extends bjo implements iwa {
    public ivy(IBinder iBinder) {
        super(iBinder, "com.google.android.libraries.micore.superpacks.service.ISuperpacksService");
    }

    @Override // defpackage.iwa
    public final inv e(String str) {
        Parcel a = a();
        a.writeString(str);
        Parcel y = y(9, a);
        inv invVar = (inv) bjq.a(y, inv.CREATOR);
        y.recycle();
        return invVar;
    }

    @Override // defpackage.iwa
    public final inv f(String str, String str2) {
        Parcel a = a();
        a.writeString(str);
        a.writeString("LIVE_CAPTION");
        Parcel y = y(10, a);
        inv invVar = (inv) bjq.a(y, inv.CREATOR);
        y.recycle();
        return invVar;
    }

    @Override // defpackage.iwa
    public final void g(iwd iwdVar) {
        Parcel a = a();
        bjq.e(a, iwdVar);
        z(1, a);
    }

    @Override // defpackage.iwa
    public final void h(String str) {
        Parcel a = a();
        a.writeString(str);
        z(11, a);
    }

    @Override // defpackage.iwa
    public final void i(String str, String str2) {
        Parcel a = a();
        a.writeString(str);
        a.writeString("LIVE_CAPTION");
        z(12, a);
    }

    @Override // defpackage.iwa
    public final void j(inc incVar, imd imdVar, ivu ivuVar) {
        Parcel a = a();
        bjq.c(a, incVar);
        bjq.c(a, imdVar);
        bjq.e(a, ivuVar);
        z(6, a);
    }

    @Override // defpackage.iwa
    public final void k(List list, ivx ivxVar) {
        Parcel a = a();
        a.writeList(list);
        bjq.e(a, ivxVar);
        z(13, a);
    }

    @Override // defpackage.iwa
    public final void l(iwd iwdVar) {
        Parcel a = a();
        bjq.e(a, iwdVar);
        z(2, a);
    }

    @Override // defpackage.iwa
    public final void m(String str, ikz ikzVar) {
        Parcel a = a();
        a.writeString(str);
        bjq.c(a, ikzVar);
        z(5, a);
    }

    @Override // defpackage.iwa
    public final void n(String str, int i) {
        Parcel a = a();
        a.writeString(str);
        a.writeInt(2);
        z(4, a);
    }

    @Override // defpackage.iwa
    public final void o(String str, long j) {
        Parcel a = a();
        a.writeString(str);
        a.writeLong(j);
        z(3, a);
    }

    @Override // defpackage.iwa
    public final void p(String str, ijf ijfVar, iwg iwgVar) {
        Parcel a = a();
        a.writeString(str);
        bjq.c(a, ijfVar);
        bjq.e(a, iwgVar);
        z(7, a);
    }
}
