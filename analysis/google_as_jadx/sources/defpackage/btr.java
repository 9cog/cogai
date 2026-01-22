package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: btr  reason: default package */
/* loaded from: classes.dex */
public final class btr {
    public static final lph a = fkz.a;
    public final String b;
    public final btq c;
    public Object d;
    public map e;
    private final Context g;
    private final mar h;
    private final Executor i;
    private final ArrayList j = new ArrayList();
    public int f = 1;
    private final ServiceConnection k = new bto(this);

    public btr(Context context, String str, mar marVar, Executor executor, btq btqVar) {
        this.g = context;
        this.b = str;
        this.h = marVar;
        this.i = executor;
        this.c = btqVar;
    }

    public final map a() {
        final map d = this.h.d(may.a, 60L, TimeUnit.SECONDS);
        d.c(new Runnable() { // from class: btn
            @Override // java.lang.Runnable
            public final void run() {
                if (d.isCancelled()) {
                    return;
                }
                btr btrVar = btr.this;
                ((lpe) ((lpe) btr.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionServiceConnection", "startInactivityTimer", 232, "AttentionServiceConnection.java")).z("No activity in %ds. Unbind the service %s.", 60, btrVar.b);
                btrVar.e();
            }
        }, this.i);
        return d;
    }

    public final void b(btp btpVar) {
        int i = this.f;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        hgz.aa(this.j.isEmpty());
                        hgz.at(this.d);
                        f();
                        btpVar.a(this.d);
                        return;
                    }
                    return;
                }
                this.j.add(btpVar);
                return;
            }
            hgz.aa(this.j.isEmpty());
            this.j.add(btpVar);
            this.f = 2;
            if (this.g.bindService(new Intent().setComponent(new ComponentName(this.g, this.b)), this.k, 1)) {
                return;
            }
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionServiceConnection", "onStateBinding", 181, "AttentionServiceConnection.java")).v("Failed to discover service %s", this.b);
            d();
            return;
        }
        throw null;
    }

    public final void c(Object obj) {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((btp) arrayList.get(i)).a(obj);
        }
        this.j.clear();
    }

    public final void d() {
        boolean z = true;
        if (this.f == 1) {
            z = false;
        }
        hgz.aa(z);
        e();
    }

    public final void e() {
        this.f = 1;
        if (this.d != null) {
            this.d = null;
            this.g.unbindService(this.k);
            map mapVar = this.e;
            if (mapVar != null) {
                mapVar.cancel(false);
            }
        }
        c(null);
    }

    public final void f() {
        if (this.f != 3) {
            return;
        }
        hgz.at(this.e);
        this.e.cancel(false);
        this.e = a();
    }

    public final void g(btp btpVar) {
        int i = this.f;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                    hgz.aa(this.j.isEmpty());
                    hgz.at(this.d);
                    f();
                    btpVar.a(this.d);
                    return;
                }
                this.j.add(btpVar);
                return;
            }
            hgz.aa(this.j.isEmpty());
            btpVar.a(null);
            return;
        }
        throw null;
    }

    public final void h() {
        if (this.f == 1) {
            return;
        }
        e();
    }
}
