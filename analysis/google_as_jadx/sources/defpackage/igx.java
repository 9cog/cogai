package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: igx  reason: default package */
/* loaded from: classes.dex */
public final class igx implements jzb, iye {
    public final Executor a;
    public final HashMap b;
    public final HashMap c;
    private final igq d;
    private final hfc e;

    public igx(Executor executor) {
        hfc hfcVar = new hfc();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = hfcVar;
        this.a = new mbb(executor);
        this.d = new igq(executor);
    }

    @Override // defpackage.jzb
    public final jza a(Uri uri) {
        return b(uri);
    }

    @Override // defpackage.jzb
    public final jza b(Uri uri) {
        synchronized (igx.class) {
            String str = (String) this.b.get(uri);
            if (str == null) {
                return this.d.b(uri);
            } else if (this.c.get(str) == null) {
                int i = iey.a;
                return null;
            } else {
                return (jza) this.c.get(str);
            }
        }
    }

    @Override // defpackage.iye
    public final void e() {
        synchronized (igx.class) {
            for (jyk jykVar : this.c.values()) {
                ((igw) jykVar.a).a.d();
            }
            this.d.e();
        }
    }

    public final void g(String str, hux huxVar) {
        synchronized (igx.class) {
            if (!this.c.containsKey(str)) {
                HashMap hashMap = this.c;
                igw igwVar = new igw(this, str, huxVar);
                Objects.requireNonNull(this.e);
                hashMap.put(str, new jyk(igwVar, new jyi() { // from class: igu
                    @Override // defpackage.jyi
                    public final long a() {
                        return hfc.j();
                    }
                }, 1000L, TimeUnit.MILLISECONDS));
            }
        }
    }

    public final void h(String str, long j) {
        synchronized (igx.class) {
            if (this.c.containsKey(str)) {
                ((jyk) this.c.get(str)).a.a(j);
            }
        }
    }

    public final void i(String str) {
        synchronized (igx.class) {
            this.c.remove(str);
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
