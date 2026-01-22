package b3;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
/* loaded from: classes.dex */
public final class l0 extends c3.a {
    public static final Parcelable.Creator<l0> CREATOR = new m0();

    /* renamed from: e  reason: collision with root package name */
    final int f5640e;

    /* renamed from: f  reason: collision with root package name */
    private final Account f5641f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5642g;

    /* renamed from: h  reason: collision with root package name */
    private final GoogleSignInAccount f5643h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f5640e = i10;
        this.f5641f = account;
        this.f5642g = i11;
        this.f5643h = googleSignInAccount;
    }

    public l0(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5640e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.m(parcel, 2, this.f5641f, i10, false);
        c3.c.i(parcel, 3, this.f5642g);
        c3.c.m(parcel, 4, this.f5643h, i10, false);
        c3.c.b(parcel, a10);
    }
}
