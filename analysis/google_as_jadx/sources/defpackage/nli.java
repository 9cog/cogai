package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nli  reason: default package */
/* loaded from: classes.dex */
public final class nli implements nrs, nmd {
    public static final Logger a = Logger.getLogger(nli.class.getName());
    public final nme b;
    private final nud c;
    private final nud d;
    private final lgq e;
    private final nko f;
    private final nkv g;
    private nxe h;
    private ScheduledExecutorService i;
    private Executor j;
    private boolean k;
    private final pac l;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nud] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, nud] */
    public nli(nlg nlgVar) {
        Object obj = nlgVar.b;
        hgz.at(obj);
        this.f = (nko) obj;
        ?? r0 = nlgVar.c;
        hgz.at(r0);
        this.d = r0;
        this.c = nlgVar.d;
        List list = nlgVar.a;
        a.x(list, "streamTracerFactories");
        this.e = lgq.j(list);
        Object obj2 = nlgVar.e;
        Objects.requireNonNull(obj2);
        this.l = new pac(obj2);
        this.g = (nkv) nlgVar.f;
        this.b = new nme(this);
    }

    @Override // defpackage.nmd
    public final synchronized boolean a(int i, Parcel parcel) {
        IBinder readStrongBinder;
        if (i == 1) {
            if (this.k) {
                nlh.a.a(1, parcel);
                return false;
            } else if (parcel.readInt() > 0 && (readStrongBinder = parcel.readStrongBinder()) != null) {
                int callingUid = Binder.getCallingUid();
                nfs nfsVar = nfs.a;
                nfq nfqVar = new nfq(nfs.a);
                nfqVar.b(nhe.b, this.f);
                nfqVar.b(nhe.a, new nlw(callingUid));
                nfqVar.b(nlp.f, Integer.valueOf(callingUid));
                nfqVar.b(nlp.g, this.f.d());
                nfqVar.b(nlp.h, this.g);
                pac pacVar = this.l;
                Executor executor = this.j;
                a.x(executor, "Not started?");
                nfqVar.b(nlt.a, new nls(callingUid, pacVar, executor));
                nfqVar.b(nra.a, njt.PRIVACY_AND_INTEGRITY);
                nud nudVar = this.c;
                nfs a2 = nfqVar.a();
                lgq lgqVar = this.e;
                Logger logger = nmm.a;
                nlo nloVar = new nlo(nudVar, a2, lgqVar, readStrongBinder);
                nxe nxeVar = this.h;
                synchronized (nxeVar) {
                    hgz.an(!((nlb) nxeVar).b, "Illegal transportCreated() after serverShutdown()");
                    ((nlb) nxeVar).c++;
                }
                nloVar.e(new nla((nlb) nxeVar, ((nlb) nxeVar).a.a(nloVar)));
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nrs
    public final List b() {
        return lgq.m(this.f);
    }

    public final synchronized void c() {
        this.d.b(this.j);
        this.j = null;
    }

    @Override // defpackage.nrs
    public final synchronized void d() {
        Runnable b;
        if (!this.k) {
            this.k = true;
            this.b.a = nlh.a;
            nxe nxeVar = this.h;
            ((nlb) nxeVar).a.c();
            synchronized (nxeVar) {
                ((nlb) nxeVar).b = true;
                b = ((nlb) nxeVar).b();
            }
            if (b != null) {
                b.run();
            }
            this.c.b(this.i);
            this.i = null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.nrs
    public final synchronized void e(nxe nxeVar) {
        this.h = new nlb(nxeVar, new Runnable() { // from class: nlf
            @Override // java.lang.Runnable
            public final void run() {
                nli.this.c();
            }
        });
        this.i = (ScheduledExecutorService) this.c.a();
        this.j = this.d.a();
    }

    public final String toString() {
        String obj = this.f.toString();
        return "BinderServer[" + obj + "]";
    }
}
