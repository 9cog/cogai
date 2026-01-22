package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: hhi  reason: default package */
/* loaded from: classes.dex */
public final class hhi extends mer {
    public final String a;
    public final mbc b;
    public final hfu c;
    public final boolean d;
    private final hhe m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;

    public hhi(hhh hhhVar) {
        super(hhhVar);
        hhe hheVar = hhhVar.a;
        hgz.at(hheVar);
        this.m = hheVar;
        hfu hfuVar = hhhVar.b;
        hgz.at(hfuVar);
        this.c = hfuVar;
        this.d = hhhVar.c;
        String str = this.f.a;
        hgz.at(str);
        this.a = str;
        this.n = new AtomicBoolean(false);
        this.b = new mbc();
        this.o = new AtomicBoolean(false);
    }

    private final void e() {
        mpe mpeVar = this.k;
        if (mpeVar != null && !mpeVar.a()) {
            this.j.f("Cancelling download for url [%s] since download constraints are no longer met.", this.a);
            b();
        }
    }

    @Override // defpackage.mer
    public final man a() {
        if (!this.o.getAndSet(true)) {
            this.b.c(new Runnable() { // from class: hhg
                @Override // java.lang.Runnable
                public final void run() {
                    hhi hhiVar = hhi.this;
                    if (hhiVar.b.isCancelled()) {
                        hhiVar.b();
                    }
                }
            }, lzj.a);
        }
        return this.b;
    }

    @Override // defpackage.mer
    public final void b() {
        if (this.n.getAndSet(true)) {
            return;
        }
        this.b.cancel(true);
        men menVar = this.g;
        meu meuVar = this.f;
        String str = this.a;
        menVar.a(meuVar, new RuntimeException("Download for url [" + str + "] was cancelled."));
    }

    @Override // defpackage.mer
    public final boolean c() {
        return this.n.get();
    }

    @Override // defpackage.mer
    public final mpe d() {
        return this.k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mns createBuilder = hgw.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = this.e;
        mnz mnzVar = createBuilder.b;
        hgw hgwVar = (hgw) mnzVar;
        hgwVar.b |= 2;
        hgwVar.d = str;
        String str2 = this.a;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        hgw hgwVar2 = (hgw) mnzVar2;
        hgwVar2.b |= 1;
        hgwVar2.c = str2;
        int i = this.i;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        hgw hgwVar3 = (hgw) mnzVar3;
        hgwVar3.b |= 4;
        hgwVar3.e = i;
        long j = this.h;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        hgw hgwVar4 = (hgw) createBuilder.b;
        hgwVar4.b |= 8;
        hgwVar4.f = j;
        final hgw hgwVar5 = (hgw) createBuilder.m();
        e();
        if (this.n.get()) {
            this.j.d("Download for url [%s] was cancelled.", this.a);
            return;
        }
        mbc mbcVar = this.b;
        hhe hheVar = this.m;
        final pac pacVar = new pac(this, null);
        final oap c = oap.c(new hgy(), hheVar.b);
        mbcVar.p(lys.g(kr.y(new qq() { // from class: hhb
            @Override // defpackage.qq
            public final Object a(qo qoVar) {
                final mbc mbcVar2 = new mbc();
                final hgw hgwVar6 = hgw.this;
                qoVar.a(new Runnable() { // from class: hha
                    @Override // java.lang.Runnable
                    public final void run() {
                        mgb.Q(mbc.this, new hhc(hgwVar6), lzj.a);
                    }
                }, lzj.a);
                ((lnz) ((lnz) hhe.a.f()).j("com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient", "download", 76, "AstreaRemotePirDownloadClient.java")).v("Initiating download for url [%s]", hgwVar6.c);
                hhd hhdVar = new hhd(hgwVar6, mbcVar2, pacVar, qoVar);
                njc njcVar = hgz.a;
                if (njcVar == null) {
                    synchronized (hgz.class) {
                        njcVar = hgz.a;
                        if (njcVar == null) {
                            niz a = njc.a();
                            a.c = njb.SERVER_STREAMING;
                            a.d = njc.c("com.google.android.apps.miphone.astrea.pir.api.PirService", "Download");
                            a.b();
                            hgw hgwVar7 = hgw.a;
                            mnl mnlVar = oam.a;
                            a.a = new oal(hgwVar7);
                            a.b = new oal(hgx.a);
                            njcVar = a.a();
                            hgz.a = njcVar;
                        }
                    }
                }
                oap oapVar = c;
                oax.b(oapVar.a.a(njcVar, oapVar.b), hgwVar6, hhdVar);
                return "PIR download scheduled for ".concat(String.valueOf(hgwVar6.c));
            }
        }), new kza() { // from class: hhf
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r1 = (Void) obj;
                return new meo(hhi.this.f);
            }
        }, lzj.a));
        while (!this.b.isDone() && !this.b.isCancelled()) {
            try {
                this.b.get(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                if (!this.n.get()) {
                    this.j.e(e, "Download for url [%s] was interrupted.", this.a);
                }
            } catch (CancellationException e2) {
                this.j.e(e2, "Download for url [%s] was cancelled.", this.a);
            } catch (ExecutionException e3) {
                this.j.e(e3, "Failed to download URL [%s].", this.a);
            } catch (TimeoutException unused) {
                e();
            }
        }
    }
}
