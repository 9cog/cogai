package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class cj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        ri riVar = null;
        String str = null;
        String str2 = null;
        si[] siVarArr = null;
        pi[] piVarArr = null;
        String[] strArr = null;
        ji[] jiVarArr = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    riVar = (ri) c3.b.d(parcel, o10, ri.CREATOR);
                    break;
                case 2:
                    str = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    siVarArr = (si[]) c3.b.h(parcel, o10, si.CREATOR);
                    break;
                case 5:
                    piVarArr = (pi[]) c3.b.h(parcel, o10, pi.CREATOR);
                    break;
                case 6:
                    strArr = c3.b.f(parcel, o10);
                    break;
                case 7:
                    jiVarArr = (ji[]) c3.b.h(parcel, o10, ji.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new ni(riVar, str, str2, siVarArr, piVarArr, strArr, jiVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ni[i10];
    }
}
