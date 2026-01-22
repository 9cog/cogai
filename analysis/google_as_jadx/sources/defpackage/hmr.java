package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
/* compiled from: PG */
/* renamed from: hmr  reason: default package */
/* loaded from: classes.dex */
public final class hmr implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        Account account = null;
        int i = 0;
        int i2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            int s = hnd.s(readInt);
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            hnd.E(parcel, readInt);
                        } else {
                            googleSignInAccount = (GoogleSignInAccount) hnd.z(parcel, readInt, GoogleSignInAccount.CREATOR);
                        }
                    } else {
                        i2 = hnd.t(parcel, readInt);
                    }
                } else {
                    account = (Account) hnd.z(parcel, readInt, Account.CREATOR);
                }
            } else {
                i = hnd.t(parcel, readInt);
            }
        }
        hnd.C(parcel, v);
        return new hmq(i, account, i2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hmq[i];
    }
}
