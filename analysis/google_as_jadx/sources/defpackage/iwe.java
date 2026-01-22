package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: iwe  reason: default package */
/* loaded from: classes.dex */
public final class iwe extends bjo implements iwg {
    public iwe(IBinder iBinder) {
        super(iBinder, "com.google.android.libraries.micore.superpacks.service.ISyncCallback");
    }

    @Override // defpackage.iwg
    public final void e(String str) {
        Parcel a = a();
        a.writeString(str);
        d(2, a);
    }

    @Override // defpackage.iwg
    public final void f(ikn iknVar) {
        Parcel a = a();
        bjq.c(a, iknVar);
        d(1, a);
    }
}
