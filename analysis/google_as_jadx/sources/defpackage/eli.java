package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: eli  reason: default package */
/* loaded from: classes.dex */
public final class eli extends bjo implements elk {
    public eli(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.common.settings.service.IClearDataService");
    }

    @Override // defpackage.elk
    public final void e(int i, int[] iArr, elh elhVar) {
        Parcel a = a();
        a.writeInt(0);
        a.writeIntArray(iArr);
        bjq.e(a, elhVar);
        z(1, a);
    }

    @Override // defpackage.elk
    public final void f(int i, int[] iArr, long j, long j2, elh elhVar) {
        Parcel a = a();
        a.writeInt(0);
        a.writeIntArray(iArr);
        a.writeLong(j);
        a.writeLong(j2);
        bjq.e(a, elhVar);
        z(2, a);
    }
}
