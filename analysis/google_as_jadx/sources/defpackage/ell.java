package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;
/* compiled from: PG */
/* renamed from: ell  reason: default package */
/* loaded from: classes.dex */
public final class ell extends bjo implements eln {
    public ell(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
    }

    @Override // defpackage.eln
    public final void e(int i, String str, boolean z) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        z(1, a);
    }

    @Override // defpackage.eln
    public final void f(int i, String str, String str2, String str3) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        z(6, a);
    }

    @Override // defpackage.eln
    public final void g(int i, String str, int i2) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeInt(i2);
        z(2, a);
    }

    @Override // defpackage.eln
    public final void h(int i, String str, long j) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeLong(j);
        z(3, a);
    }

    @Override // defpackage.eln
    public final void i(int i, String str, String str2) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeString(str2);
        z(4, a);
    }

    @Override // defpackage.eln
    public final void j(int i, String str, List list) {
        Parcel a = a();
        a.writeInt(i);
        a.writeString(str);
        a.writeStringList(list);
        z(5, a);
    }
}
