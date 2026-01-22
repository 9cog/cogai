package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.HashMap;
/* compiled from: PG */
/* renamed from: ihb  reason: default package */
/* loaded from: classes.dex */
public final class ihb implements jzb {
    public final Context a;
    public final Object b;
    public final HashMap c;
    public final HashMap d;
    public final hfc e;

    public ihb(Context context) {
        hfc hfcVar = new hfc();
        this.b = new Object();
        this.c = new HashMap();
        this.d = new HashMap();
        this.a = context;
        this.e = hfcVar;
    }

    @Override // defpackage.jzb
    public final jza a(Uri uri) {
        return b(uri);
    }

    @Override // defpackage.jzb
    public final jza b(Uri uri) {
        jza jzaVar;
        synchronized (this.b) {
            jzaVar = (jza) this.d.get(uri);
        }
        return jzaVar;
    }

    @Override // defpackage.jzb
    public final void f() {
    }
}
