package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hmo  reason: default package */
/* loaded from: classes.dex */
public final class hmo implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        long j2 = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 1:
                    i2 = hnd.t(parcel, readInt);
                    break;
                case 2:
                    i3 = hnd.t(parcel, readInt);
                    break;
                case 3:
                    i4 = hnd.t(parcel, readInt);
                    break;
                case 4:
                    j = hnd.w(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    j2 = hnd.w(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    str = hnd.A(parcel, readInt);
                    break;
                case Barcode.TEXT /* 7 */:
                    str2 = hnd.A(parcel, readInt);
                    break;
                case 8:
                    i5 = hnd.t(parcel, readInt);
                    break;
                case Barcode.WIFI /* 9 */:
                    i = hnd.t(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hmn(i2, i3, i4, j, j2, str, str2, i5, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hmn[i];
    }
}
