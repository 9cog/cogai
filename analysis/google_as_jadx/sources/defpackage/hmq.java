package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
/* compiled from: PG */
/* renamed from: hmq  reason: default package */
/* loaded from: classes.dex */
public final class hmq extends hmw {
    public static final Parcelable.Creator CREATOR = new hmr();
    final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public hmq(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.o(parcel, 2, this.b, i);
        hnd.h(parcel, 3, this.c);
        hnd.o(parcel, 4, this.d, i);
        hnd.e(parcel, c);
    }
}
