package defpackage;

import android.net.ConnectivityManager;
/* compiled from: PG */
/* renamed from: auc  reason: default package */
/* loaded from: classes.dex */
public final class auc implements aus {
    public final ConnectivityManager a;
    public final long b;

    public auc(ConnectivityManager connectivityManager, long j) {
        ogo.e(connectivityManager, "connManager");
        this.a = connectivityManager;
        this.b = j;
    }

    @Override // defpackage.aus
    public final ooa a(aow aowVar) {
        ogo.e(aowVar, "constraints");
        return new onv(new aub(aowVar, this, null));
    }

    @Override // defpackage.aus
    public final boolean b(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        if (awpVar.j.a() != null) {
            return true;
        }
        return false;
    }

    @Override // defpackage.aus
    public final boolean c(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        if (!b(awpVar)) {
            return false;
        }
        throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
    }
}
