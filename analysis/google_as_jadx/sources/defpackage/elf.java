package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: elf  reason: default package */
/* loaded from: classes.dex */
public final class elf extends bjo implements elh {
    public elf(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback");
    }

    @Override // defpackage.elh
    public final void e(int i, boolean z) {
        Parcel a = a();
        a.writeInt(i);
        ClassLoader classLoader = bjq.a;
        a.writeInt(z ? 1 : 0);
        z(1, a);
    }
}
