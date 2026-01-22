package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hnk  reason: default package */
/* loaded from: classes.dex */
public final class hnk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        long j = 0;
        String str = null;
        String str2 = null;
        hnh[] hnhVarArr = null;
        byte[] bArr = null;
        boolean z = false;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 2:
                    str = hnd.A(parcel, readInt);
                    break;
                case 3:
                    str2 = hnd.A(parcel, readInt);
                    break;
                case 4:
                    hnhVarArr = (hnh[]) hnd.I(parcel, readInt, hnh.CREATOR);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    z = hnd.F(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    bArr = hnd.G(parcel, readInt);
                    break;
                case Barcode.TEXT /* 7 */:
                    j = hnd.w(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hnj(str, str2, hnhVarArr, z, bArr, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnj[i];
    }
}
