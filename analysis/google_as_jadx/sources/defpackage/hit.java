package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hit  reason: default package */
/* loaded from: classes.dex */
public final class hit implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        PendingIntent pendingIntent = null;
        int i = 0;
        int i2 = 0;
        String str = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            hnd.E(parcel, readInt);
                        } else {
                            str = hnd.A(parcel, readInt);
                        }
                    } else {
                        pendingIntent = (PendingIntent) hnd.z(parcel, readInt, PendingIntent.CREATOR);
                    }
                } else {
                    i2 = hnd.t(parcel, readInt);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new his(i, i2, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new his[i];
    }
}
