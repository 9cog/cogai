package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService;
/* compiled from: PG */
/* renamed from: elj  reason: default package */
/* loaded from: classes.dex */
public final class elj extends bjp implements elk {
    public final /* synthetic */ ClearDataService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elj(ClearDataService clearDataService) {
        super("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataService");
        this.a = clearDataService;
    }

    @Override // defpackage.elk
    public final void e(final int i, final int[] iArr, final elh elhVar) {
        eqg eqgVar = this.a.c;
        eqgVar.a("ClearDataService", "clearAllData");
        eqgVar.h(new Runnable() { // from class: elb
            @Override // java.lang.Runnable
            public final void run() {
                ClearDataService clearDataService = elj.this.a;
                lhz G = lhz.G(mgb.aa(iArr));
                int i2 = i;
                clearDataService.a(((eke) clearDataService.b.a()).a(i2, G), i2, elhVar);
            }
        });
    }

    @Override // defpackage.elk
    public final void f(int i, int[] iArr, long j, long j2, elh elhVar) {
        eqg eqgVar = this.a.c;
        eqgVar.a("ClearDataService", "clearDataBetween");
        eqgVar.i(new ela(this, i, iArr, j, j2, elhVar));
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        elh elhVar = null;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int readInt = parcel.readInt();
            int[] createIntArray = parcel.createIntArray();
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback");
                if (queryLocalInterface instanceof elh) {
                    elhVar = (elh) queryLocalInterface;
                } else {
                    elhVar = new elf(readStrongBinder);
                }
            }
            elh elhVar2 = elhVar;
            bjq.b(parcel);
            f(readInt, createIntArray, readLong, readLong2, elhVar2);
        } else {
            int readInt2 = parcel.readInt();
            int[] createIntArray2 = parcel.createIntArray();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataCallback");
                if (queryLocalInterface2 instanceof elh) {
                    elhVar = (elh) queryLocalInterface2;
                } else {
                    elhVar = new elf(readStrongBinder2);
                }
            }
            bjq.b(parcel);
            e(readInt2, createIntArray2, elhVar);
        }
        parcel2.writeNoException();
        return true;
    }

    public elj() {
        super("com.google.android.apps.miphone.aiai.common.settings.service.IClearDataService");
    }
}
