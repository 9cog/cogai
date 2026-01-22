package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
/* compiled from: PG */
/* renamed from: hlx  reason: default package */
/* loaded from: classes.dex */
public final class hlx extends hmw {
    public static final Parcelable.Creator CREATOR = new hly();
    static final Scope[] a = new Scope[0];
    static final hiv[] b = new hiv[0];
    final int c;
    final int d;
    final int e;
    String f;
    IBinder g;
    Scope[] h;
    Bundle i;
    Account j;
    hiv[] k;
    hiv[] l;
    boolean m;
    int n;
    boolean o;
    public String p;

    public hlx(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, hiv[] hivVarArr, hiv[] hivVarArr2, boolean z, int i4, boolean z2, String str2) {
        hmh hmhVar;
        scopeArr = scopeArr == null ? a : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        hivVarArr = hivVarArr == null ? b : hivVarArr;
        hivVarArr2 = hivVarArr2 == null ? b : hivVarArr2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f = "com.google.android.gms";
        } else {
            this.f = str;
        }
        if (i < 2) {
            Account account2 = null;
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof hmh) {
                    hmhVar = (hmh) queryLocalInterface;
                } else {
                    hmhVar = new hmh(iBinder);
                }
                if (hmhVar != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            Parcel y = hmhVar.y(2, hmhVar.a());
                            Account account3 = (Account) bjq.a(y, Account.CREATOR);
                            y.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.j = account2;
        } else {
            this.g = iBinder;
            this.j = account;
        }
        this.h = scopeArr;
        this.i = bundle;
        this.k = hivVarArr;
        this.l = hivVarArr2;
        this.m = z;
        this.n = i4;
        this.o = z2;
        this.p = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        hly.a(this, parcel, i);
    }
}
