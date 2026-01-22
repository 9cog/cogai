package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hnr  reason: default package */
/* loaded from: classes.dex */
public final class hnr implements Parcelable.Creator {
    public static boolean a(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        boolean z = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        double d = 0.0d;
        long j = 0;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 2:
                    str = hnd.A(parcel, readInt);
                    break;
                case 3:
                    j = hnd.w(parcel, readInt);
                    break;
                case 4:
                    z = hnd.F(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    hnd.D(parcel, readInt, 8);
                    d = parcel.readDouble();
                    break;
                case Barcode.SMS /* 6 */:
                    str2 = hnd.A(parcel, readInt);
                    break;
                case Barcode.TEXT /* 7 */:
                    bArr = hnd.G(parcel, readInt);
                    break;
                case 8:
                    i = hnd.t(parcel, readInt);
                    break;
                case Barcode.WIFI /* 9 */:
                    i2 = hnd.t(parcel, readInt);
                    break;
                case Barcode.GEO /* 10 */:
                    i3 = hnd.t(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hnq(str, j, z, d, str2, bArr, i, i2, i3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnq[i];
    }
}
