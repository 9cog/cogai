package defpackage;

import android.content.Context;
import android.os.PowerManager;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: atn  reason: default package */
/* loaded from: classes.dex */
public final class atn implements aue, ayi {
    public final Context a;
    public final int b;
    public final awe c;
    public final ats d;
    public int e;
    public final Executor f;
    public final Executor g;
    public PowerManager.WakeLock h;
    public boolean i;
    public final okd j;
    public volatile olm k;
    public final bdx l;
    public final bdx m;
    private final Object n;

    static {
        apt.a("DelayMetCommandHandler");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    public atn(Context context, int i, ats atsVar, bdx bdxVar) {
        this.a = context;
        this.b = i;
        this.d = atsVar;
        this.c = (awe) bdxVar.a;
        this.m = bdxVar;
        osh oshVar = atsVar.e.k;
        anm anmVar = atsVar.j;
        this.f = anmVar.d;
        this.g = anmVar.a;
        this.j = (okd) anmVar.c;
        this.l = new bdx(oshVar);
        this.i = false;
        this.e = 0;
        this.n = new Object();
    }

    public final void a() {
        synchronized (this.n) {
            if (this.k != null) {
                this.k.s(null);
            }
            this.d.c.a(this.c);
            PowerManager.WakeLock wakeLock = this.h;
            if (wakeLock != null && wakeLock.isHeld()) {
                apt.b();
                Objects.toString(this.h);
                Objects.toString(this.c);
                this.h.release();
            }
        }
    }

    @Override // defpackage.ayi
    public final void b(awe aweVar) {
        apt.b();
        Objects.toString(aweVar);
        this.f.execute(new atm(this, 1));
    }

    @Override // defpackage.aue
    public final void e(awp awpVar, wn wnVar) {
        if (wnVar instanceof atw) {
            this.f.execute(new atm(this, 0));
        } else {
            this.f.execute(new atm(this, 1));
        }
    }
}
