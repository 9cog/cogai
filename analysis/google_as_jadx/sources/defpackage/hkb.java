package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* compiled from: PG */
/* renamed from: hkb  reason: default package */
/* loaded from: classes.dex */
public final class hkb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        String str = null;
        his hisVar = null;
        int i = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            hnd.E(parcel, readInt);
                        } else {
                            hisVar = (his) hnd.z(parcel, readInt, his.CREATOR);
                        }
                    } else {
                        pendingIntent = (PendingIntent) hnd.z(parcel, readInt, PendingIntent.CREATOR);
                    }
                } else {
                    str = hnd.A(parcel, readInt);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new Status(i, str, pendingIntent, hisVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Status[i];
    }
}
