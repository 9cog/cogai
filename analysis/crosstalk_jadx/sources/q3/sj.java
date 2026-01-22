package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class sj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        n6 n6Var = null;
        n6 n6Var2 = null;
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
                    n6Var = (n6) c3.b.d(parcel, o10, n6.CREATOR);
                    break;
                case 8:
                    n6Var2 = (n6) c3.b.d(parcel, o10, n6.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new o7(str, str2, str3, str4, str5, n6Var, n6Var2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new o7[i10];
    }
}
