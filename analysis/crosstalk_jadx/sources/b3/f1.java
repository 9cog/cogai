package b3;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
/* loaded from: classes.dex */
public final class f1 implements Parcelable.Creator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(g gVar, Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, gVar.f5601e);
        c3.c.i(parcel, 2, gVar.f5602f);
        c3.c.i(parcel, 3, gVar.f5603g);
        c3.c.n(parcel, 4, gVar.f5604h, false);
        c3.c.h(parcel, 5, gVar.f5605i, false);
        c3.c.q(parcel, 6, gVar.f5606j, i10, false);
        c3.c.d(parcel, 7, gVar.f5607k, false);
        c3.c.m(parcel, 8, gVar.f5608l, i10, false);
        c3.c.q(parcel, 10, gVar.f5609m, i10, false);
        c3.c.q(parcel, 11, gVar.f5610n, i10, false);
        c3.c.c(parcel, 12, gVar.f5611o);
        c3.c.i(parcel, 13, gVar.f5612p);
        c3.c.c(parcel, 14, gVar.f5613q);
        c3.c.n(parcel, 15, gVar.b(), false);
        c3.c.b(parcel, a10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        Scope[] scopeArr = g.f5599s;
        Bundle bundle = new Bundle();
        y2.c[] cVarArr = g.f5600t;
        y2.c[] cVarArr2 = cVarArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z9 = false;
        int i13 = 0;
        boolean z10 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 3:
                    i12 = c3.b.q(parcel, o10);
                    break;
                case 4:
                    str = c3.b.e(parcel, o10);
                    break;
                case 5:
                    iBinder = c3.b.p(parcel, o10);
                    break;
                case 6:
                    scopeArr = (Scope[]) c3.b.h(parcel, o10, Scope.CREATOR);
                    break;
                case 7:
                    bundle = c3.b.a(parcel, o10);
                    break;
                case 8:
                    account = (Account) c3.b.d(parcel, o10, Account.CREATOR);
                    break;
                case 9:
                default:
                    c3.b.u(parcel, o10);
                    break;
                case 10:
                    cVarArr = (y2.c[]) c3.b.h(parcel, o10, y2.c.CREATOR);
                    break;
                case 11:
                    cVarArr2 = (y2.c[]) c3.b.h(parcel, o10, y2.c.CREATOR);
                    break;
                case 12:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 13:
                    i13 = c3.b.q(parcel, o10);
                    break;
                case 14:
                    z10 = c3.b.l(parcel, o10);
                    break;
                case 15:
                    str2 = c3.b.e(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new g(i10, i11, i12, str, iBinder, scopeArr, bundle, account, cVarArr, cVarArr2, z9, i13, z10, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
