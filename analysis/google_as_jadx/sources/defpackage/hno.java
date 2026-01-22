package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hno  reason: default package */
/* loaded from: classes.dex */
public final class hno implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        String str = null;
        byte[] bArr = null;
        byte[][] bArr2 = null;
        byte[][] bArr3 = null;
        byte[][] bArr4 = null;
        byte[][] bArr5 = null;
        int[] iArr = null;
        byte[][] bArr6 = null;
        int[] iArr2 = null;
        byte[][] bArr7 = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 2:
                    str = hnd.A(parcel, readInt);
                    break;
                case 3:
                    bArr = hnd.G(parcel, readInt);
                    break;
                case 4:
                    bArr2 = hnd.J(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    bArr3 = hnd.J(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    bArr4 = hnd.J(parcel, readInt);
                    break;
                case Barcode.TEXT /* 7 */:
                    bArr5 = hnd.J(parcel, readInt);
                    break;
                case 8:
                    iArr = hnd.H(parcel, readInt);
                    break;
                case Barcode.WIFI /* 9 */:
                    bArr6 = hnd.J(parcel, readInt);
                    break;
                case Barcode.GEO /* 10 */:
                    iArr2 = hnd.H(parcel, readInt);
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    bArr7 = hnd.J(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hnn(str, bArr, bArr2, bArr3, bArr4, bArr5, iArr, bArr6, iArr2, bArr7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hnn[i];
    }
}
