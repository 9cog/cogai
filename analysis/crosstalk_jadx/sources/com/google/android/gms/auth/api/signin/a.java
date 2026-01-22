package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import c3.b;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = b.v(parcel);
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
        long j10 = 0;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = b.o(parcel);
            switch (b.k(o10)) {
                case 1:
                    i10 = b.q(parcel, o10);
                    break;
                case 2:
                    str = b.e(parcel, o10);
                    break;
                case 3:
                    str2 = b.e(parcel, o10);
                    break;
                case 4:
                    str3 = b.e(parcel, o10);
                    break;
                case 5:
                    str4 = b.e(parcel, o10);
                    break;
                case 6:
                    uri = (Uri) b.d(parcel, o10, Uri.CREATOR);
                    break;
                case 7:
                    str5 = b.e(parcel, o10);
                    break;
                case 8:
                    j10 = b.r(parcel, o10);
                    break;
                case 9:
                    str6 = b.e(parcel, o10);
                    break;
                case 10:
                    arrayList = b.i(parcel, o10, Scope.CREATOR);
                    break;
                case 11:
                    str7 = b.e(parcel, o10);
                    break;
                case 12:
                    str8 = b.e(parcel, o10);
                    break;
                default:
                    b.u(parcel, o10);
                    break;
            }
        }
        b.j(parcel, v9);
        return new GoogleSignInAccount(i10, str, str2, str3, str4, uri, str5, j10, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
