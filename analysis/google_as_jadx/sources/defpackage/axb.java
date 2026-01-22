package defpackage;

import android.database.Cursor;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: axb  reason: default package */
/* loaded from: classes.dex */
public final class axb implements Callable {
    final /* synthetic */ agx a;
    final /* synthetic */ axj b;

    public axb(axj axjVar, agx agxVar) {
        this.b = axjVar;
        this.a = agxVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public final Boolean call() {
        boolean z;
        boolean z2 = false;
        Cursor p = wl.p(this.b.a, this.a, false);
        try {
            if (p.moveToFirst()) {
                if (p.getInt(0) != 0) {
                    z2 = true;
                }
                z = Boolean.valueOf(z2);
            } else {
                z = false;
            }
            return z;
        } finally {
            p.close();
        }
    }

    protected final void finalize() {
        this.a.j();
    }
}
