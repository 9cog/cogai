package e3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            if (c3.b.k(o10) != 1) {
                c3.b.u(parcel, o10);
            } else {
                pendingIntent = (PendingIntent) c3.b.d(parcel, o10, PendingIntent.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new e(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new e[i10];
    }
}
