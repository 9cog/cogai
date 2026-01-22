package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;
/* compiled from: PG */
/* renamed from: elo  reason: default package */
/* loaded from: classes.dex */
public final class elo extends bjo implements elq {
    public elo(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.common.settings.service.ISettingsService");
    }

    @Override // defpackage.elq
    public final void e(int i, String str, boolean z, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        bjq.e(a, elnVar);
        z(2, a);
    }

    @Override // defpackage.elq
    public final void f(int i, String str, int i2, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeInt(i2);
        bjq.e(a, elnVar);
        z(4, a);
    }

    @Override // defpackage.elq
    public final void g(int i, String str, String str2, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeString(str2);
        bjq.e(a, elnVar);
        z(8, a);
    }

    @Override // defpackage.elq
    public final void h(int i, String str, List list, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeStringList(list);
        bjq.e(a, elnVar);
        z(10, a);
    }

    @Override // defpackage.elq
    public final void i(int i, String str, boolean z, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        bjq.e(a, elnVar);
        z(1, a);
    }

    @Override // defpackage.elq
    public final void j(int i, String str, int i2, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeInt(i2);
        bjq.e(a, elnVar);
        z(3, a);
    }

    @Override // defpackage.elq
    public final void k(int i, String str, long j, eln elnVar) {
        Parcel a = a();
        a.writeInt(6);
        a.writeString(str);
        a.writeLong(j);
        bjq.e(a, elnVar);
        z(5, a);
    }

    @Override // defpackage.elq
    public final void l(int i, String str, String str2, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeString(str2);
        bjq.e(a, elnVar);
        z(7, a);
    }

    @Override // defpackage.elq
    public final void m(int i, String str, List list, eln elnVar) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeStringList(list);
        bjq.e(a, elnVar);
        z(9, a);
    }
}
