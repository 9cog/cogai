package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hlz  reason: default package */
/* loaded from: classes.dex */
public abstract class hlz extends hlo implements hjo {
    private static volatile Executor s;
    public final Set r;
    private final Account t;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlz(Context context, Looper looper, int i, hlq hlqVar, hkn hknVar, hkz hkzVar) {
        super(context, looper, hmb.h, hiy.a, i, new pac(hknVar, null), new pac(hkzVar, null), hlqVar.e);
        synchronized (hmb.a) {
            if (hmb.h == null) {
                hmb.h = new hmb(context.getApplicationContext(), context.getMainLooper());
            }
        }
        this.t = hlqVar.a;
        Set<Scope> set = hlqVar.c;
        for (Scope scope : set) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.r = set;
    }

    @Override // defpackage.hjo
    public int a() {
        throw null;
    }

    @Override // defpackage.hjo
    public final Set c() {
        if (h()) {
            return this.r;
        }
        return Collections.emptySet();
    }

    @Override // defpackage.hlo
    public final Account n() {
        return this.t;
    }

    @Override // defpackage.hlo
    public final hiv[] y() {
        return new hiv[0];
    }

    @Override // defpackage.hlo
    protected final void A() {
    }
}
