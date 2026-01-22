package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
/* compiled from: PG */
/* renamed from: iwu  reason: default package */
/* loaded from: classes.dex */
public final class iwu {
    public mbc a;
    private final Context b;
    private final Class c;
    private final ServiceConnection d = new iwt(this);

    public iwu(Context context, Class cls) {
        this.b = context;
        this.c = cls;
    }

    public final synchronized man a() {
        mbc mbcVar = this.a;
        if (mbcVar != null) {
            return mbcVar;
        }
        Context context = this.b;
        if (!context.bindService(new Intent(context, this.c), this.d, 1)) {
            return mgb.H(new RuntimeException("Failed to bind to Superpacks service"));
        }
        mbc mbcVar2 = new mbc();
        this.a = mbcVar2;
        return mbcVar2;
    }
}
