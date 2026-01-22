package defpackage;

import android.net.Uri;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: igq  reason: default package */
/* loaded from: classes.dex */
public final class igq implements jzb, iye {
    private final HashMap a = new HashMap();

    public igq(Executor executor) {
        new mbb(executor);
    }

    @Override // defpackage.jzb
    public final jza a(Uri uri) {
        return b(uri);
    }

    @Override // defpackage.jzb
    public final jza b(Uri uri) {
        synchronized (igq.class) {
            if (this.a.get(uri) == null) {
                return null;
            }
            return (jza) this.a.get(uri);
        }
    }

    @Override // defpackage.iye
    public final void e() {
        synchronized (igq.class) {
            Iterator it = this.a.values().iterator();
            if (it.hasNext()) {
                igp igpVar = (igp) it.next();
                throw null;
            }
        }
    }

    @Override // defpackage.iye
    public final void c() {
    }

    @Override // defpackage.iye
    public final void d() {
    }

    @Override // defpackage.jzb
    public final void f() {
    }
}
