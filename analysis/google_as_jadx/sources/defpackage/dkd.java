package defpackage;

import android.view.accessibility.CaptioningManager;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: dkd  reason: default package */
/* loaded from: classes.dex */
public final class dkd {
    public static final lph a = flc.a;
    public final crk b;
    public final ScheduledExecutorService c;
    public final abl d = new abl(dkc.ACTIVE_HIDDEN);
    public final abl e = new abl(dkc.ACTIVE_HIDDEN);
    public final abl f = new abl(dkb.a);
    public final abl g = new abl();
    public final abl h = new abl(false);
    public final abl i = new abl(null);
    public final abl j = new abl(null);
    public final abl k;
    public final abl l;
    public final abl m;
    public final abl n;
    public final abl o;
    public final abl p;
    public final abl q;
    public final cpf r;
    private final cnt s;

    public dkd(cpc cpcVar, cnt cntVar, crk crkVar, ScheduledExecutorService scheduledExecutorService) {
        abl ablVar = new abl();
        this.k = ablVar;
        abl ablVar2 = new abl();
        this.l = ablVar2;
        abl ablVar3 = new abl();
        this.m = ablVar3;
        abl ablVar4 = new abl();
        this.n = ablVar4;
        abl ablVar5 = new abl();
        this.o = ablVar5;
        abl ablVar6 = new abl();
        this.p = ablVar6;
        this.q = new abl(false);
        this.r = cpcVar.K();
        this.s = cntVar;
        this.b = crkVar;
        this.c = scheduledExecutorService;
        int f = cpcVar.f();
        Integer valueOf = Integer.valueOf(f);
        valueOf.getClass();
        if (f >= 0) {
            ablVar.h(valueOf);
        }
        int e = cpcVar.e();
        Integer valueOf2 = Integer.valueOf(e);
        valueOf2.getClass();
        if (e >= 0) {
            ablVar2.h(valueOf2);
        }
        int h = cpcVar.h();
        Integer valueOf3 = Integer.valueOf(h);
        valueOf3.getClass();
        if (h >= 0) {
            ablVar3.h(valueOf3);
        }
        int g = cpcVar.g();
        Integer valueOf4 = Integer.valueOf(g);
        valueOf4.getClass();
        if (g >= 0) {
            ablVar4.h(valueOf4);
        }
        int c = cpcVar.c();
        Integer valueOf5 = Integer.valueOf(c);
        valueOf5.getClass();
        if (c >= 0) {
            ablVar6.h(valueOf5);
        }
        int d = cpcVar.d();
        Integer valueOf6 = Integer.valueOf(d);
        valueOf6.getClass();
        if (d >= 0) {
            ablVar5.h(valueOf6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f.h(dkb.a);
    }

    public final void b(CaptioningManager.CaptionStyle captionStyle) {
        this.j.i(captionStyle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(boolean z) {
        this.h.i(Boolean.valueOf(z));
    }

    public final void d(dkb dkbVar) {
        this.f.i(dkbVar);
    }

    public final void e(dkc dkcVar) {
        this.d.i((dkc) this.e.a());
        this.e.i(dkcVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(dkb dkbVar, boolean z, nzn nznVar) {
        if (dkb.a.equals(dkbVar)) {
            ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewModel", "toggleSize", 294, "CaptionViewModel.java")).v("toggleSize(): found init size:%s", dkbVar);
            dkbVar = nznVar.O();
        }
        boolean P = nznVar.P(dkbVar);
        int indexOf = ((lgq) nznVar.b).indexOf(dkbVar);
        lgq lgqVar = (lgq) nznVar.b;
        d((dkb) lgqVar.get((indexOf + 1) % lgqVar.size()));
        if (z && !P) {
            this.s.d();
        }
    }
}
