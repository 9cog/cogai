package q3;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class xi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        Point[] pointArr = null;
        pi piVar = null;
        si siVar = null;
        ti tiVar = null;
        vi viVar = null;
        ui uiVar = null;
        qi qiVar = null;
        li liVar = null;
        ni niVar = null;
        oi oiVar = null;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    str = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    bArr = c3.b.b(parcel, o10);
                    break;
                case 5:
                    pointArr = (Point[]) c3.b.h(parcel, o10, Point.CREATOR);
                    break;
                case 6:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 7:
                    piVar = (pi) c3.b.d(parcel, o10, pi.CREATOR);
                    break;
                case 8:
                    siVar = (si) c3.b.d(parcel, o10, si.CREATOR);
                    break;
                case 9:
                    tiVar = (ti) c3.b.d(parcel, o10, ti.CREATOR);
                    break;
                case 10:
                    viVar = (vi) c3.b.d(parcel, o10, vi.CREATOR);
                    break;
                case 11:
                    uiVar = (ui) c3.b.d(parcel, o10, ui.CREATOR);
                    break;
                case 12:
                    qiVar = (qi) c3.b.d(parcel, o10, qi.CREATOR);
                    break;
                case 13:
                    liVar = (li) c3.b.d(parcel, o10, li.CREATOR);
                    break;
                case 14:
                    niVar = (ni) c3.b.d(parcel, o10, ni.CREATOR);
                    break;
                case 15:
                    oiVar = (oi) c3.b.d(parcel, o10, oi.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new wi(i10, str, str2, bArr, pointArr, i11, piVar, siVar, tiVar, viVar, uiVar, qiVar, liVar, niVar, oiVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new wi[i10];
    }
}
