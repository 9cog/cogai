package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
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
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new tc(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new tc[i10];
    }
}
