package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: hiq  reason: default package */
/* loaded from: classes.dex */
public final class hiq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j = 0;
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
                    str3 = hnd.A(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    str4 = hnd.A(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    uri = (Uri) hnd.z(parcel, readInt, Uri.CREATOR);
                    break;
                case Barcode.TEXT /* 7 */:
                    str5 = hnd.A(parcel, readInt);
                    break;
                case 8:
                    j = hnd.w(parcel, readInt);
                    break;
                case Barcode.WIFI /* 9 */:
                    str6 = hnd.A(parcel, readInt);
                    break;
                case Barcode.GEO /* 10 */:
                    arrayList = hnd.B(parcel, readInt, Scope.CREATOR);
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    str7 = hnd.A(parcel, readInt);
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    str8 = hnd.A(parcel, readInt);
                    break;
                default:
                    hnd.E(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new GoogleSignInAccount(str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
