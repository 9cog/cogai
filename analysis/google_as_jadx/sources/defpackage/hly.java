package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hly  reason: default package */
/* loaded from: classes.dex */
public final class hly implements Parcelable.Creator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(hlx hlxVar, Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, hlxVar.c);
        hnd.h(parcel, 2, hlxVar.d);
        hnd.h(parcel, 3, hlxVar.e);
        hnd.p(parcel, 4, hlxVar.f);
        hnd.m(parcel, 5, hlxVar.g);
        hnd.q(parcel, 6, hlxVar.h, i);
        hnd.j(parcel, 7, hlxVar.i);
        hnd.o(parcel, 8, hlxVar.j, i);
        hnd.q(parcel, 10, hlxVar.k, i);
        hnd.q(parcel, 11, hlxVar.l, i);
        hnd.f(parcel, 12, hlxVar.m);
        hnd.h(parcel, 13, hlxVar.n);
        hnd.f(parcel, 14, hlxVar.o);
        hnd.p(parcel, 15, hlxVar.p);
        hnd.e(parcel, c);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v = hnd.v(parcel);
        Scope[] scopeArr = hlx.a;
        Bundle bundle = new Bundle();
        hiv[] hivVarArr = hlx.b;
        hiv[] hivVarArr2 = hivVarArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        while (parcel.dataPosition() < v) {
            int readInt = parcel.readInt();
            switch (hnd.s(readInt)) {
                case 1:
                    i = hnd.t(parcel, readInt);
                    break;
                case 2:
                    i2 = hnd.t(parcel, readInt);
                    break;
                case 3:
                    i3 = hnd.t(parcel, readInt);
                    break;
                case 4:
                    str = hnd.A(parcel, readInt);
                    break;
                case Barcode.PRODUCT /* 5 */:
                    iBinder = hnd.y(parcel, readInt);
                    break;
                case Barcode.SMS /* 6 */:
                    scopeArr = (Scope[]) hnd.I(parcel, readInt, Scope.CREATOR);
                    break;
                case Barcode.TEXT /* 7 */:
                    bundle = hnd.x(parcel, readInt);
                    break;
                case 8:
                    account = (Account) hnd.z(parcel, readInt, Account.CREATOR);
                    break;
                case Barcode.WIFI /* 9 */:
                default:
                    hnd.E(parcel, readInt);
                    break;
                case Barcode.GEO /* 10 */:
                    hivVarArr = (hiv[]) hnd.I(parcel, readInt, hiv.CREATOR);
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    hivVarArr2 = (hiv[]) hnd.I(parcel, readInt, hiv.CREATOR);
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    z = hnd.F(parcel, readInt);
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    i4 = hnd.t(parcel, readInt);
                    break;
                case 14:
                    z2 = hnd.F(parcel, readInt);
                    break;
                case 15:
                    str2 = hnd.A(parcel, readInt);
                    break;
            }
        }
        hnd.C(parcel, v);
        return new hlx(i, i2, i3, str, iBinder, scopeArr, bundle, account, hivVarArr, hivVarArr2, z, i4, z2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hlx[i];
    }
}
