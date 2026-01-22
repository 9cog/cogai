package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class uj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 2:
                    str = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    str3 = c3.b.e(parcel, o10);
                    break;
                case 5:
                    str4 = c3.b.e(parcel, o10);
                    break;
                case 6:
                    str5 = c3.b.e(parcel, o10);
                    break;
                case 7:
                    str6 = c3.b.e(parcel, o10);
                    break;
                case 8:
                    str7 = c3.b.e(parcel, o10);
                    break;
                case 9:
                    str8 = c3.b.e(parcel, o10);
                    break;
                case 10:
                    str9 = c3.b.e(parcel, o10);
                    break;
                case 11:
                    str10 = c3.b.e(parcel, o10);
                    break;
                case 12:
                    str11 = c3.b.e(parcel, o10);
                    break;
                case 13:
                    str12 = c3.b.e(parcel, o10);
                    break;
                case 14:
                    str13 = c3.b.e(parcel, o10);
                    break;
                case 15:
                    str14 = c3.b.e(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new q9(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q9[i10];
    }
}
