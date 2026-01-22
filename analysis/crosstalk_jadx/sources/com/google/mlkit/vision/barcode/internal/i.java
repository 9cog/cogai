package com.google.mlkit.vision.barcode.internal;

import android.os.SystemClock;
import b3.r;
import java.util.Iterator;
import java.util.List;
import q3.cd;
import q3.d3;
import q3.dd;
import q3.e3;
import q3.ec;
import q3.ed;
import q3.fd;
import q3.g3;
import q3.gh;
import q3.h1;
import q3.ic;
import q3.jc;
import q3.pc;
import q3.qh;
import q3.rd;
import q3.rh;
import q3.th;
import q3.vh;
/* loaded from: classes.dex */
public final class i extends x5.f {

    /* renamed from: j  reason: collision with root package name */
    private static final f6.d f8195j = f6.d.b();

    /* renamed from: k  reason: collision with root package name */
    static boolean f8196k = true;

    /* renamed from: d  reason: collision with root package name */
    private final z5.b f8197d;

    /* renamed from: e  reason: collision with root package name */
    private final j f8198e;

    /* renamed from: f  reason: collision with root package name */
    private final rh f8199f;

    /* renamed from: g  reason: collision with root package name */
    private final th f8200g;

    /* renamed from: h  reason: collision with root package name */
    private final f6.a f8201h = new f6.a();

    /* renamed from: i  reason: collision with root package name */
    private boolean f8202i;

    public i(x5.i iVar, z5.b bVar, j jVar, rh rhVar) {
        r.l(iVar, "MlKitContext can not be null");
        r.l(bVar, "BarcodeScannerOptions can not be null");
        this.f8197d = bVar;
        this.f8198e = jVar;
        this.f8199f = rhVar;
        this.f8200g = th.a(iVar.b());
    }

    private final void m(final dd ddVar, long j10, final e6.a aVar, List list) {
        final h1 h1Var = new h1();
        final h1 h1Var2 = new h1();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b6.a aVar2 = (b6.a) it.next();
                h1Var.e(b.a(aVar2.h()));
                h1Var2.e(b.b(aVar2.o()));
            }
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f8199f.f(new qh() { // from class: com.google.mlkit.vision.barcode.internal.g
            @Override // q3.qh
            public final gh zza() {
                return i.this.j(elapsedRealtime, ddVar, h1Var, h1Var2, aVar);
            }
        }, ed.ON_DEVICE_BARCODE_DETECT);
        e3 e3Var = new e3();
        e3Var.e(ddVar);
        e3Var.f(Boolean.valueOf(f8196k));
        e3Var.g(b.c(this.f8197d));
        e3Var.c(h1Var.g());
        e3Var.d(h1Var2.g());
        final g3 h10 = e3Var.h();
        final h hVar = new h(this);
        final rh rhVar = this.f8199f;
        final ed edVar = ed.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        x5.g.d().execute(new Runnable() { // from class: q3.oh
            @Override // java.lang.Runnable
            public final void run() {
                rh.this.h(edVar, h10, elapsedRealtime, hVar);
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        this.f8200g.c(true != this.f8202i ? 24301 : 24302, ddVar.zza(), currentTimeMillis - elapsedRealtime, currentTimeMillis);
    }

    @Override // x5.k
    public final synchronized void b() {
        this.f8202i = this.f8198e.a();
    }

    @Override // x5.k
    public final synchronized void d() {
        this.f8198e.zzb();
        f8196k = true;
        rh rhVar = this.f8199f;
        fd fdVar = new fd();
        fdVar.e(this.f8202i ? cd.TYPE_THICK : cd.TYPE_THIN);
        rd rdVar = new rd();
        rdVar.i(b.c(this.f8197d));
        fdVar.g(rdVar.j());
        rhVar.d(vh.e(fdVar), ed.ON_DEVICE_BARCODE_CLOSE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ gh j(long j10, dd ddVar, h1 h1Var, h1 h1Var2, e6.a aVar) {
        rd rdVar = new rd();
        pc pcVar = new pc();
        pcVar.c(Long.valueOf(j10));
        pcVar.d(ddVar);
        pcVar.e(Boolean.valueOf(f8196k));
        Boolean bool = Boolean.TRUE;
        pcVar.a(bool);
        pcVar.b(bool);
        rdVar.h(pcVar.f());
        rdVar.i(b.c(this.f8197d));
        rdVar.e(h1Var.g());
        rdVar.f(h1Var2.g());
        int f10 = aVar.f();
        int c10 = f8195j.c(aVar);
        ic icVar = new ic();
        icVar.a(f10 != -1 ? f10 != 35 ? f10 != 842094169 ? f10 != 16 ? f10 != 17 ? jc.UNKNOWN_FORMAT : jc.NV21 : jc.NV16 : jc.YV12 : jc.YUV_420_888 : jc.BITMAP);
        icVar.b(Integer.valueOf(c10));
        rdVar.g(icVar.d());
        fd fdVar = new fd();
        fdVar.e(this.f8202i ? cd.TYPE_THICK : cd.TYPE_THIN);
        fdVar.g(rdVar.j());
        return vh.e(fdVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ gh k(g3 g3Var, int i10, ec ecVar) {
        fd fdVar = new fd();
        fdVar.e(this.f8202i ? cd.TYPE_THICK : cd.TYPE_THIN);
        d3 d3Var = new d3();
        d3Var.a(Integer.valueOf(i10));
        d3Var.c(g3Var);
        d3Var.b(ecVar);
        fdVar.d(d3Var.e());
        return vh.e(fdVar);
    }

    @Override // x5.f
    /* renamed from: l */
    public final synchronized List i(e6.a aVar) {
        List b10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f8201h.a(aVar);
        try {
            b10 = this.f8198e.b(aVar);
            m(dd.NO_ERROR, elapsedRealtime, aVar, b10);
            f8196k = false;
        } catch (t5.a e10) {
            m(e10.a() == 14 ? dd.MODEL_NOT_DOWNLOADED : dd.UNKNOWN_ERROR, elapsedRealtime, aVar, null);
            throw e10;
        }
        return b10;
    }
}
