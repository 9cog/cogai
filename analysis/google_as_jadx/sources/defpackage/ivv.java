package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ivv  reason: default package */
/* loaded from: classes.dex */
public final class ivv extends bjo implements ivx {
    public ivv(IBinder iBinder) {
        super(iBinder, "com.google.android.libraries.micore.superpacks.service.IReleaseCallback");
    }

    @Override // defpackage.ivx
    public final void b(String str) {
        Parcel a = a();
        a.writeString(str);
        d(2, a);
    }

    @Override // defpackage.ivx
    public final void c() {
        d(1, a());
    }
}
