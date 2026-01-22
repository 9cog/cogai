package b3;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
/* loaded from: classes.dex */
public final class m0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        int i10 = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int i11 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                account = (Account) c3.b.d(parcel, o10, Account.CREATOR);
            } else if (k10 == 3) {
                i11 = c3.b.q(parcel, o10);
            } else if (k10 != 4) {
                c3.b.u(parcel, o10);
            } else {
                googleSignInAccount = (GoogleSignInAccount) c3.b.d(parcel, o10, GoogleSignInAccount.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new l0(i10, account, i11, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l0[i10];
    }
}
