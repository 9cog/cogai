package q3;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class mi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        Point[] pointArr = null;
        ra raVar = null;
        ud udVar = null;
        ve veVar = null;
        tg tgVar = null;
        wf wfVar = null;
        sb sbVar = null;
        o7 o7Var = null;
        p8 p8Var = null;
        q9 q9Var = null;
        byte[] bArr = null;
        double d10 = 0.0d;
        int i10 = 0;
        int i11 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 2:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 3:
                    str = c3.b.e(parcel, o10);
                    break;
                case 4:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 5:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 6:
                    pointArr = (Point[]) c3.b.h(parcel, o10, Point.CREATOR);
                    break;
                case 7:
                    raVar = (ra) c3.b.d(parcel, o10, ra.CREATOR);
                    break;
                case 8:
                    udVar = (ud) c3.b.d(parcel, o10, ud.CREATOR);
                    break;
                case 9:
                    veVar = (ve) c3.b.d(parcel, o10, ve.CREATOR);
                    break;
                case 10:
                    tgVar = (tg) c3.b.d(parcel, o10, tg.CREATOR);
                    break;
                case 11:
                    wfVar = (wf) c3.b.d(parcel, o10, wf.CREATOR);
                    break;
                case 12:
                    sbVar = (sb) c3.b.d(parcel, o10, sb.CREATOR);
                    break;
                case 13:
                    o7Var = (o7) c3.b.d(parcel, o10, o7.CREATOR);
                    break;
                case 14:
                    p8Var = (p8) c3.b.d(parcel, o10, p8.CREATOR);
                    break;
                case 15:
                    q9Var = (q9) c3.b.d(parcel, o10, q9.CREATOR);
                    break;
                case 16:
                    bArr = c3.b.b(parcel, o10);
                    break;
                case 17:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 18:
                    d10 = c3.b.m(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new uh(i10, str, str2, i11, pointArr, raVar, udVar, veVar, tgVar, wfVar, sbVar, o7Var, p8Var, q9Var, bArr, z9, d10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new uh[i10];
    }
}
