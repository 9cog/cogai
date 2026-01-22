package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: hor  reason: default package */
/* loaded from: classes.dex */
public final class hor extends hlz implements hjo {
    public final hlq s;
    public final Integer t;
    private final boolean u;
    private final Bundle v;

    public hor(Context context, Looper looper, hlq hlqVar, Bundle bundle, hjs hjsVar, hjt hjtVar) {
        super(context, looper, 44, hlqVar, hjsVar, hjtVar);
        this.u = true;
        this.s = hlqVar;
        this.v = bundle;
        this.t = hlqVar.g;
    }

    @Override // defpackage.hlz, defpackage.hjo
    public final int a() {
        return 12451000;
    }

    @Override // defpackage.hlo, defpackage.hjo
    public final boolean h() {
        return this.u;
    }

    @Override // defpackage.hlo
    protected final Bundle o() {
        if (!this.b.getPackageName().equals(this.s.d)) {
            this.v.putString("com.google.android.gms.signin.internal.realClientPackageName", this.s.d);
        }
        return this.v;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hlo
    public final /* synthetic */ IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof hoo) {
            return (hoo) queryLocalInterface;
        }
        return new hoo(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hlo
    public final String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.hlo
    protected final String s() {
        return "com.google.android.gms.signin.service.START";
    }
}
