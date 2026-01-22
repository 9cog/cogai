package b3;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class o1 extends n3.a implements k {
    /* JADX INFO: Access modifiers changed from: package-private */
    public o1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // b3.k
    public final Account zzb() {
        Parcel g10 = g(2, j());
        Account account = (Account) n3.c.a(g10, Account.CREATOR);
        g10.recycle();
        return account;
    }
}
