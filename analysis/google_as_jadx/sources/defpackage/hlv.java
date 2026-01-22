package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hlv  reason: default package */
/* loaded from: classes.dex */
public final class hlv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        hmu hmuVar = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 1:
                    hmuVar = (hmu) hnd.z(parcel, readInt, hmu.CREATOR);
                    break;
                case 2:
                    z = hnd.F(parcel, readInt);
                    break;
                case 3:
                    z2 = hnd.F(parcel, readInt);
                    break;
                case 4:
                    iArr = hnd.H(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i = hnd.t(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    iArr2 = hnd.H(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hlu(hmuVar, z, z2, iArr, i, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hlu[i];
    }
}
