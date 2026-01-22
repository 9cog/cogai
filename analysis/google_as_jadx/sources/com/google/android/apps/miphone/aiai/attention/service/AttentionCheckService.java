package com.google.android.apps.miphone.aiai.attention.service;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AttentionCheckService extends btt {
    public static final lph a = fkz.a;
    public hdy b;
    public bsx c;
    public nco d;
    public nco e;
    public nco f;
    public nco g;
    public bta h;
    public ehd i;
    public mar j;
    public eqg k;
    public Executor l;
    public htm m;
    public htd n;
    public long s;
    public btm u;
    public ScheduledFuture v;
    public ScheduledFuture w;
    public int x;
    public boolean y;
    public bdy z;
    public boolean o = false;
    public long p = 0;
    public long q = 0;
    public int r = -1;
    public int t = 0;
    private final bty A = new bty(this);

    private final void h() {
        this.o = false;
        ScheduledFuture scheduledFuture = this.w;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.w.cancel(false);
            a();
        }
        if (this.h != null) {
            if (this.c.h) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "finalizeTheCheckLocked", 468, "AttentionCheckService.java")).v("maxDistancedSquared: %s", Double.valueOf(this.h.a()));
                this.u.m = (float) this.h.a();
            }
            this.h.b();
            this.h = null;
        }
    }

    private final synchronized void i(bdy bdyVar, int i) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "cancelWithReason", 495, "AttentionCheckService.java")).t("cancelWithReason: %s", i);
        h();
        bdyVar.a(i);
    }

    public final void a() {
        this.l.execute(new btj(this, 0));
    }

    public final void d(int i) {
        ScheduledFuture scheduledFuture = this.v;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.v = null;
        }
        f(this.z, i);
    }

    public final synchronized void e(bdy bdyVar, int i) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "completeOrCancelWithReason", 478, "AttentionCheckService.java")).s("completeOrCancelWithReason");
        if (!this.o) {
            a();
        } else if (this.x > this.c.m) {
            f(bdyVar, 0);
        } else {
            i(bdyVar, i);
        }
    }

    public final synchronized void f(bdy bdyVar, int i) {
        boolean z;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "reportSuccess", 432, "AttentionCheckService.java")).t("reportSuccess: %s", i);
        h();
        this.q = hnd.L().toMillis();
        this.r = i;
        long millis = hnd.L().toMillis() - this.p;
        btm btmVar = this.u;
        htd htdVar = this.n;
        mns createBuilder = bgj.a.createBuilder();
        int i2 = btmVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgj bgjVar = (bgj) mnzVar;
        bgjVar.b |= 1;
        bgjVar.c = i2;
        int i3 = btmVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgj bgjVar2 = (bgj) mnzVar2;
        bgjVar2.b |= 2;
        bgjVar2.d = i3;
        int i4 = btmVar.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgj bgjVar3 = (bgj) mnzVar3;
        bgjVar3.b |= 4;
        bgjVar3.e = i4;
        int i5 = btmVar.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        bgj bgjVar4 = (bgj) mnzVar4;
        bgjVar4.b |= 8;
        bgjVar4.f = i5;
        int i6 = btmVar.e;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        bgj bgjVar5 = (bgj) mnzVar5;
        bgjVar5.b |= 16;
        bgjVar5.g = i6;
        int i7 = btmVar.f;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        bgj bgjVar6 = (bgj) mnzVar6;
        bgjVar6.b |= 32;
        bgjVar6.h = i7;
        int i8 = btmVar.g;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        bgj bgjVar7 = (bgj) mnzVar7;
        bgjVar7.b |= 262144;
        bgjVar7.u = i8;
        int i9 = btmVar.h;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        bgj bgjVar8 = (bgj) mnzVar8;
        bgjVar8.b |= 524288;
        bgjVar8.v = i9;
        int i10 = btmVar.i;
        if (!mnzVar8.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar9 = createBuilder.b;
        bgj bgjVar9 = (bgj) mnzVar9;
        bgjVar9.b |= 1048576;
        bgjVar9.w = i10;
        if (!mnzVar9.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar10 = createBuilder.b;
        bgj bgjVar10 = (bgj) mnzVar10;
        bgjVar10.b |= 64;
        bgjVar10.i = millis;
        int i11 = htdVar.a.a;
        if (!mnzVar10.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar11 = createBuilder.b;
        bgj bgjVar11 = (bgj) mnzVar11;
        bgjVar11.b |= 256;
        bgjVar11.k = i11;
        int i12 = htdVar.a.b;
        if (!mnzVar11.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar12 = createBuilder.b;
        bgj bgjVar12 = (bgj) mnzVar12;
        bgjVar12.b |= 512;
        bgjVar12.l = i12;
        float f = btmVar.m;
        if (f != 0.0f) {
            if (!mnzVar12.isMutable()) {
                createBuilder.o();
            }
            bgj bgjVar13 = (bgj) createBuilder.b;
            bgjVar13.b |= 33554432;
            bgjVar13.B = f;
        }
        if (btmVar.j != null) {
            float f2 = btmVar.k;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar13 = createBuilder.b;
            bgj bgjVar14 = (bgj) mnzVar13;
            bgjVar14.b |= 2048;
            bgjVar14.n = f2;
            int i13 = btmVar.l;
            if (!mnzVar13.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar14 = createBuilder.b;
            bgj bgjVar15 = (bgj) mnzVar14;
            bgjVar15.b |= 4096;
            bgjVar15.o = i13;
            float f3 = btmVar.j.f;
            if (!mnzVar14.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar15 = createBuilder.b;
            bgj bgjVar16 = (bgj) mnzVar15;
            bgjVar16.b |= 32768;
            bgjVar16.r = f3;
            float f4 = btmVar.j.d;
            if (!mnzVar15.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar16 = createBuilder.b;
            bgj bgjVar17 = (bgj) mnzVar16;
            bgjVar17.b |= 65536;
            bgjVar17.s = f4;
            float f5 = btmVar.j.e;
            if (!mnzVar16.isMutable()) {
                createBuilder.o();
            }
            bgj bgjVar18 = (bgj) createBuilder.b;
            bgjVar18.b |= 131072;
            bgjVar18.t = f5;
            for (mrf mrfVar : btmVar.j.h) {
                int P = mic.P(mrfVar.b);
                boolean z2 = false;
                if (P != 0 && P == 8) {
                    if (mrfVar.c > 0.5d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bgj bgjVar19 = (bgj) createBuilder.b;
                    bgjVar19.b |= 2097152;
                    bgjVar19.x = z;
                }
                int P2 = mic.P(mrfVar.b);
                if (P2 != 0 && P2 == 9) {
                    if (mrfVar.c > 0.5d) {
                        z2 = true;
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bgj bgjVar20 = (bgj) createBuilder.b;
                    bgjVar20.b |= 4194304;
                    bgjVar20.y = z2;
                }
            }
        }
        bgj bgjVar21 = (bgj) createBuilder.m();
        ((egr) this.f.a()).d(bgjVar21);
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "reportSuccess", 441, "AttentionCheckService.java")).P("completed in %s ms using %s frames; %s frames had face detected, %s frames had gaze detected, %s frames had gaze on screen.\nLast face: yaw=%.1f, tilt=%.1f, roll=%.1f", Long.valueOf(this.q - this.p), Integer.valueOf(bgjVar21.c), Integer.valueOf(bgjVar21.d), Integer.valueOf(bgjVar21.g), Integer.valueOf(i), Float.valueOf(bgjVar21.t), Float.valueOf(bgjVar21.r), Float.valueOf(bgjVar21.s));
        bdyVar.b(this.r, this.q);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.A;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        eqg eqgVar = this.k;
        eqgVar.a("AttentionCheckService", "onConfigurationChanged");
        eqgVar.h(new btk(this, configuration, 0));
    }

    @Override // defpackage.btt, android.app.Service
    public final void onCreate() {
        super.onCreate();
        eqg eqgVar = this.k;
        eqgVar.a("AttentionCheckService", "onCreate");
        eqgVar.h(new Runnable() { // from class: bti
            @Override // java.lang.Runnable
            public final void run() {
                htj htjVar;
                pj pjVar;
                boolean z;
                boolean z2;
                boolean z3;
                ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCreate", 181, "AttentionCheckService.java")).s("AttentionCheckService.onCreate()");
                long millis = hnd.L().toMillis();
                AttentionCheckService attentionCheckService = AttentionCheckService.this;
                attentionCheckService.s = millis;
                attentionCheckService.c = (bsx) attentionCheckService.b.f();
                htl htlVar = new htl(null);
                htlVar.b(1000L);
                htlVar.d = 480;
                short s = htlVar.l;
                htlVar.e = 640;
                htlVar.l = (short) (s | 48);
                htlVar.a(htn.d);
                htlVar.c(0);
                if (htn.f != 0) {
                    htlVar.m = 1;
                    htlVar.b = -1L;
                    short s2 = htlVar.l;
                    htlVar.l = (short) (s2 | 4);
                    kzi kziVar = htn.b;
                    if (kziVar != null) {
                        htlVar.f = kziVar;
                        kzi kziVar2 = htn.c;
                        if (kziVar2 != null) {
                            htlVar.g = kziVar2;
                            htlVar.c = -1;
                            htlVar.l = (short) (s2 | 14);
                            pj pjVar2 = htn.e;
                            if (pjVar2 != null) {
                                htlVar.i = pjVar2;
                                htlVar.j = 1.0f;
                                htlVar.l = (short) (s2 | 206);
                                htlVar.a(htj.FRONT_IR_FALLBACK_RGB);
                                htlVar.b(attentionCheckService.c.c);
                                htlVar.c(100);
                                if (htlVar.l == 511 && (htjVar = htlVar.h) != null && (pjVar = htlVar.i) != null && htlVar.m != 0) {
                                    htm htmVar = new htm(htlVar.a, htlVar.b, htlVar.c, htlVar.d, htlVar.e, htlVar.f, htlVar.g, htjVar, pjVar, htlVar.j, htlVar.k);
                                    if (htmVar.a >= 10) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    hgz.an(z, "intervalMillis must be at least 10");
                                    if (htmVar.d >= 480) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    hgz.an(z2, "imageWidth must be at least 480");
                                    if (htmVar.e >= 640) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    hgz.an(z3, "imageHeight must be at least 640");
                                    hgz.an(true, "oomOffset must be non-negative.");
                                    attentionCheckService.m = htmVar;
                                    htc a2 = htd.a();
                                    a2.b(attentionCheckService.c.p);
                                    bsx bsxVar = attentionCheckService.c;
                                    a2.a = htb.a(bsxVar.k, bsxVar.l);
                                    attentionCheckService.n = a2.a();
                                    attentionCheckService.y = hty.b(attentionCheckService.getResources().getConfiguration());
                                    attentionCheckService.l = new mbb(attentionCheckService.j);
                                    return;
                                }
                                StringBuilder sb = new StringBuilder();
                                if ((htlVar.l & 1) == 0) {
                                    sb.append(" intervalMillis");
                                }
                                if ((htlVar.l & 2) == 0) {
                                    sb.append(" faceDetectionEnabled");
                                }
                                if ((htlVar.l & 4) == 0) {
                                    sb.append(" exposureNanoSec");
                                }
                                if ((htlVar.l & 8) == 0) {
                                    sb.append(" sensorISO");
                                }
                                if ((htlVar.l & 16) == 0) {
                                    sb.append(" imageWidth");
                                }
                                if ((htlVar.l & 32) == 0) {
                                    sb.append(" imageHeight");
                                }
                                if (htlVar.h == null) {
                                    sb.append(" cameraType");
                                }
                                if (htlVar.i == null) {
                                    sb.append(" cameraSelector");
                                }
                                if ((htlVar.l & 64) == 0) {
                                    sb.append(" zoomLevel");
                                }
                                if ((htlVar.l & 128) == 0) {
                                    sb.append(" videoStabilization");
                                }
                                if (htlVar.m == 0) {
                                    sb.append(" outputFormat");
                                }
                                if ((htlVar.l & 256) == 0) {
                                    sb.append(" oomOffset");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                            }
                            throw new NullPointerException("Null cameraSelector");
                        }
                        throw new NullPointerException("Null streamUseCase");
                    }
                    throw new NullPointerException("Null autoExposureFpsRange");
                }
                throw new NullPointerException("Null outputFormat");
            }
        });
    }

    @Override // android.app.Service
    public final void onDestroy() {
        eqg eqgVar = this.k;
        eqgVar.a("AttentionCheckService", "onDestroy");
        eqgVar.h(new btj(this, 1));
        super.onDestroy();
    }
}
