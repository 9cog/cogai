package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class b7 extends e7 implements d7 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b7(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle C1(int i10, String str, String str2, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(9);
        g10.writeString(str);
        g10.writeString(str2);
        g7.c(g10, bundle);
        Parcel j10 = j(902, g10);
        Bundle bundle2 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.d7
    public final void H0(int i10, String str, Bundle bundle, y6 y6Var) {
        Parcel g10 = g();
        g10.writeInt(18);
        g10.writeString(str);
        g7.c(g10, bundle);
        g10.writeStrongBinder(y6Var);
        l(1301, g10);
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final int I(int i10, String str, String str2) {
        Parcel g10 = g();
        g10.writeInt(i10);
        g10.writeString(str);
        g10.writeString(str2);
        Parcel j10 = j(1, g10);
        int readInt = j10.readInt();
        j10.recycle();
        return readInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.d7
    public final void M(int i10, String str, Bundle bundle, d6 d6Var) {
        Parcel g10 = g();
        g10.writeInt(21);
        g10.writeString(str);
        g7.c(g10, bundle);
        g10.writeStrongBinder(d6Var);
        G1(1601, g10);
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle O(int i10, String str, String str2, String str3, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(6);
        g10.writeString(str);
        g10.writeString(str2);
        g10.writeString(str3);
        g7.c(g10, bundle);
        Parcel j10 = j(9, g10);
        Bundle bundle2 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.d7
    public final void O0(int i10, String str, Bundle bundle, d2 d2Var) {
        Parcel g10 = g();
        g10.writeInt(21);
        g10.writeString(str);
        g7.c(g10, bundle);
        g10.writeStrongBinder(d2Var);
        G1(1501, g10);
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle P0(int i10, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(i10);
        g10.writeString(str);
        g10.writeString(str2);
        g10.writeString(str3);
        g10.writeString(null);
        g7.c(g10, bundle);
        Parcel j10 = j(8, g10);
        Bundle bundle2 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle k0(int i10, String str, String str2, String str3) {
        Parcel g10 = g();
        g10.writeInt(3);
        g10.writeString(str);
        g10.writeString(str2);
        g10.writeString(str3);
        Parcel j10 = j(4, g10);
        Bundle bundle = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final int k1(int i10, String str, String str2, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(i10);
        g10.writeString(str);
        g10.writeString(str2);
        g7.c(g10, bundle);
        Parcel j10 = j(10, g10);
        int readInt = j10.readInt();
        j10.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle n0(int i10, String str, String str2, String str3, String str4) {
        Parcel g10 = g();
        g10.writeInt(3);
        g10.writeString(str);
        g10.writeString(str2);
        g10.writeString(str3);
        g10.writeString(null);
        Parcel j10 = j(3, g10);
        Bundle bundle = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.d7
    public final void o1(int i10, String str, Bundle bundle, a7 a7Var) {
        Parcel g10 = g();
        g10.writeInt(21);
        g10.writeString(str);
        g7.c(g10, bundle);
        g10.writeStrongBinder(a7Var);
        G1(1401, g10);
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle q(int i10, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel g10 = g();
        g10.writeInt(i10);
        g10.writeString(str);
        g10.writeString(str2);
        g7.c(g10, bundle);
        g7.c(g10, bundle2);
        Parcel j10 = j(901, g10);
        Bundle bundle3 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final int u(int i10, String str, String str2) {
        Parcel g10 = g();
        g10.writeInt(3);
        g10.writeString(str);
        g10.writeString(str2);
        Parcel j10 = j(5, g10);
        int readInt = j10.readInt();
        j10.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle v1(int i10, String str, String str2, String str3, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(i10);
        g10.writeString(str);
        g10.writeString(str2);
        g10.writeString(str3);
        g7.c(g10, bundle);
        Parcel j10 = j(11, g10);
        Bundle bundle2 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.d7
    public final Bundle y(int i10, String str, String str2, Bundle bundle) {
        Parcel g10 = g();
        g10.writeInt(9);
        g10.writeString(str);
        g10.writeString(str2);
        g7.c(g10, bundle);
        Parcel j10 = j(12, g10);
        Bundle bundle2 = (Bundle) g7.a(j10, Bundle.CREATOR);
        j10.recycle();
        return bundle2;
    }
}
