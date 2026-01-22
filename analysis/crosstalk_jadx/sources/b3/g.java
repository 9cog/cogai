package b3;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import b3.k;
import com.google.android.gms.common.api.Scope;
/* loaded from: classes.dex */
public class g extends c3.a {
    public static final Parcelable.Creator<g> CREATOR = new f1();

    /* renamed from: s  reason: collision with root package name */
    static final Scope[] f5599s = new Scope[0];

    /* renamed from: t  reason: collision with root package name */
    static final y2.c[] f5600t = new y2.c[0];

    /* renamed from: e  reason: collision with root package name */
    final int f5601e;

    /* renamed from: f  reason: collision with root package name */
    final int f5602f;

    /* renamed from: g  reason: collision with root package name */
    final int f5603g;

    /* renamed from: h  reason: collision with root package name */
    String f5604h;

    /* renamed from: i  reason: collision with root package name */
    IBinder f5605i;

    /* renamed from: j  reason: collision with root package name */
    Scope[] f5606j;

    /* renamed from: k  reason: collision with root package name */
    Bundle f5607k;

    /* renamed from: l  reason: collision with root package name */
    Account f5608l;

    /* renamed from: m  reason: collision with root package name */
    y2.c[] f5609m;

    /* renamed from: n  reason: collision with root package name */
    y2.c[] f5610n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f5611o;

    /* renamed from: p  reason: collision with root package name */
    final int f5612p;

    /* renamed from: q  reason: collision with root package name */
    boolean f5613q;

    /* renamed from: r  reason: collision with root package name */
    private final String f5614r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, y2.c[] cVarArr, y2.c[] cVarArr2, boolean z9, int i13, boolean z10, String str2) {
        scopeArr = scopeArr == null ? f5599s : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        cVarArr = cVarArr == null ? f5600t : cVarArr;
        cVarArr2 = cVarArr2 == null ? f5600t : cVarArr2;
        this.f5601e = i10;
        this.f5602f = i11;
        this.f5603g = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f5604h = "com.google.android.gms";
        } else {
            this.f5604h = str;
        }
        if (i10 < 2) {
            this.f5608l = iBinder != null ? a.l(k.a.j(iBinder)) : null;
        } else {
            this.f5605i = iBinder;
            this.f5608l = account;
        }
        this.f5606j = scopeArr;
        this.f5607k = bundle;
        this.f5609m = cVarArr;
        this.f5610n = cVarArr2;
        this.f5611o = z9;
        this.f5612p = i13;
        this.f5613q = z10;
        this.f5614r = str2;
    }

    public final String b() {
        return this.f5614r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        f1.a(this, parcel, i10);
    }
}
