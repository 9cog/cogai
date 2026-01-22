package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: iwb  reason: default package */
/* loaded from: classes.dex */
public final class iwb extends bjo implements iwd {
    public iwb(IBinder iBinder) {
        super(iBinder, "com.google.android.libraries.micore.superpacks.service.ISuperpacksServiceListener");
    }

    @Override // defpackage.iwd
    public final void b(String str) {
        Parcel a = a();
        a.writeString(str);
        z(1, a);
    }
}
