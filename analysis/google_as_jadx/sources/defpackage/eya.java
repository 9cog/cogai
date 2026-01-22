package defpackage;

import android.app.prediction.AppPredictionContext;
import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTargetEvent;
import android.content.Context;
import android.os.Bundle;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: eya  reason: default package */
/* loaded from: classes.dex */
public final class eya {
    public final bnv a;
    public final exo b;
    public final ofi c;
    public final okh d;
    public final hdy e;
    public final Optional f;
    public final hdy g;
    public final fjp h;
    public final fhy i;
    public final jzm j;
    private final ehd k;
    private final ebm l;
    private final Optional m;
    private final lxu n;

    public eya(Context context, ehd ehdVar, jzm jzmVar, bnv bnvVar, fjp fjpVar, fil filVar, fhy fhyVar, exo exoVar, lxu lxuVar, ofi ofiVar, okh okhVar, ebm ebmVar, hdy hdyVar, Optional optional, Optional optional2, hdy hdyVar2) {
        ogo.e(context, "context");
        ogo.e(ehdVar, "activeUsersLogger");
        ogo.e(jzmVar, "modelCoordinator");
        ogo.e(bnvVar, "uiSurfaceToBackendMapProvider");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(filVar, "echoSettingsRepository");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(exoVar, "outputConnector");
        ogo.e(lxuVar, "timeSource");
        ogo.e(ofiVar, "isHotseatSuggestionsEnabled");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(ebmVar, "buildInfo");
        ogo.e(hdyVar, "configReader");
        ogo.e(optional, "peopleModuleState");
        ogo.e(optional2, "postureManager");
        ogo.e(hdyVar2, "appPredictionConfigReader");
        this.k = ehdVar;
        this.j = jzmVar;
        this.a = bnvVar;
        this.h = fjpVar;
        this.i = fhyVar;
        this.b = exoVar;
        this.n = lxuVar;
        this.c = ofiVar;
        this.d = okhVar;
        this.l = ebmVar;
        this.e = hdyVar;
        this.f = optional;
        this.m = optional2;
        this.g = hdyVar2;
        filVar.h(new exr(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[LOOP:1: B:33:0x00a6->B:35:0x00ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016c  */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v28, types: [fjf, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AppPredictionSessionId appPredictionSessionId, AppTargetEvent appTargetEvent, oei oeiVar) {
        exs exsVar;
        int i;
        String b;
        AppTargetEvent appTargetEvent2;
        ewk a;
        int i2;
        if (oeiVar instanceof exs) {
            exsVar = (exs) oeiVar;
            int i3 = exsVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                exsVar.c = i3 - Integer.MIN_VALUE;
                Object obj = exsVar.a;
                oeq oeqVar = oeq.a;
                i = exsVar.c;
                if (i == 0) {
                    if (i == 1) {
                        String str = exsVar.f;
                        AppTargetEvent appTargetEvent3 = exsVar.e;
                        eya eyaVar = exsVar.d;
                        obr.k(obj);
                        appTargetEvent2 = appTargetEvent3;
                        b = str;
                        this = eyaVar;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    b = this.i.b(appPredictionSessionId);
                    if (b != null && (ogo.i(b, "share") || ((fjw) this.g.f()).d)) {
                        if (!ewd.l.contains(b)) {
                            long j = ((exb) this.e.f()).e;
                            exsVar.d = this;
                            exsVar.e = appTargetEvent;
                            exsVar.f = b;
                            exsVar.c = 1;
                            if (okl.e(j, exsVar) == oeqVar) {
                                return oeqVar;
                            }
                        }
                        appTargetEvent2 = appTargetEvent;
                    }
                    return ocn.a;
                }
                Set c = this.i.c();
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : c) {
                    if (!this.i.f((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                for (String str2 : arrayList) {
                    this.b.b(str2);
                }
                lxu lxuVar = this.n;
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                a = ewj.a(appTargetEvent2, b, now, this.h, ((fey) ogy.d(this.m, new fey() { // from class: exp
                    @Override // defpackage.fey
                    public final eww a() {
                        return eww.a;
                    }
                })).a(), this.e);
                if (a != null) {
                    jzm jzmVar = this.j;
                    ogo.e(b, "uiSurface");
                    int hashCode = b.hashCode();
                    if (hashCode != -1787522851) {
                        if (hashCode != -906336856) {
                            if (hashCode == 109400031 && b.equals("share")) {
                                jzmVar.a.h(b, a);
                                i2 = a.b;
                                if (i2 != 3 || i2 == 4) {
                                    this.a.c();
                                }
                                if (ogo.i(a.d, ewe.h.s)) {
                                    this.k.b(ehc.ECHO_ALL_APPS);
                                }
                            }
                            ((fjv) jzmVar.e).a(b, a);
                            i2 = a.b;
                            if (i2 != 3) {
                            }
                            this.a.c();
                            if (ogo.i(a.d, ewe.h.s)) {
                            }
                        } else {
                            if (b.equals("search")) {
                                for (fff fffVar : jzmVar.d.values()) {
                                    fffVar.g();
                                }
                                i2 = a.b;
                                if (i2 != 3) {
                                }
                                this.a.c();
                                if (ogo.i(a.d, ewe.h.s)) {
                                }
                            }
                            ((fjv) jzmVar.e).a(b, a);
                            i2 = a.b;
                            if (i2 != 3) {
                            }
                            this.a.c();
                            if (ogo.i(a.d, ewe.h.s)) {
                            }
                        }
                    } else {
                        if (b.equals("smartspace")) {
                            for (ffd ffdVar : jzmVar.b.values()) {
                                ffdVar.g();
                            }
                            i2 = a.b;
                            if (i2 != 3) {
                            }
                            this.a.c();
                            if (ogo.i(a.d, ewe.h.s)) {
                            }
                        }
                        ((fjv) jzmVar.e).a(b, a);
                        i2 = a.b;
                        if (i2 != 3) {
                        }
                        this.a.c();
                        if (ogo.i(a.d, ewe.h.s)) {
                        }
                    }
                }
                return ocn.a;
            }
        }
        exsVar = new exs(this, oeiVar);
        Object obj3 = exsVar.a;
        oeq oeqVar2 = oeq.a;
        i = exsVar.c;
        if (i == 0) {
        }
        Set c2 = this.i.c();
        ArrayList<String> arrayList2 = new ArrayList();
        while (r13.hasNext()) {
        }
        while (r13.hasNext()) {
        }
        lxu lxuVar2 = this.n;
        Instant now2 = Instant.now();
        ogo.d(now2, "instant(...)");
        a = ewj.a(appTargetEvent2, b, now2, this.h, ((fey) ogy.d(this.m, new fey() { // from class: exp
            @Override // defpackage.fey
            public final eww a() {
                return eww.a;
            }
        })).a(), this.e);
        if (a != null) {
        }
        return ocn.a;
    }

    public final Object b(oei oeiVar) {
        if (((fjw) this.g.f()).d) {
            Set<String> c = this.i.c();
            ArrayList arrayList = new ArrayList(obr.aC(c));
            for (String str : c) {
                arrayList.add(new exy(this).a(str));
            }
            Object v = ogl.v(arrayList, oeiVar);
            if (v == oeq.a) {
                return v;
            }
        }
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, boolean z, oei oeiVar) {
        exz exzVar;
        int i;
        if (oeiVar instanceof exz) {
            exzVar = (exz) oeiVar;
            int i2 = exzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                exzVar.d = i2 - Integer.MIN_VALUE;
                Object obj = exzVar.b;
                oeq oeqVar = oeq.a;
                i = exzVar.d;
                if (i == 0) {
                    if (i == 1) {
                        z = exzVar.a;
                        str = exzVar.f;
                        this = exzVar.e;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    fhy fhyVar = this.i;
                    ogo.e(str, "uiSurface");
                    AtomicBoolean atomicBoolean = (AtomicBoolean) fhyVar.a.get(str);
                    if (atomicBoolean == null) {
                        atomicBoolean = fhyVar.b;
                    }
                    atomicBoolean.set(z);
                    if (((fjw) this.g.f()).d) {
                        if (!z) {
                            this.b.b(str);
                        } else {
                            exzVar.e = this;
                            exzVar.f = str;
                            exzVar.a = true;
                            exzVar.d = 1;
                            if (b(exzVar) == oeqVar) {
                                return oeqVar;
                            }
                        }
                    }
                    return ocn.a;
                }
                if (ogo.i(str, "hotseat") && z) {
                    ebm ebmVar = this.l;
                }
                return ocn.a;
            }
        }
        exzVar = new exz(this, oeiVar);
        Object obj2 = exzVar.b;
        oeq oeqVar2 = oeq.a;
        i = exzVar.d;
        if (i == 0) {
        }
        if (ogo.i(str, "hotseat")) {
            ebm ebmVar2 = this.l;
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [fjf, java.lang.Object] */
    public final void d(AppPredictionContext appPredictionContext, AppPredictionSessionId appPredictionSessionId) {
        ogo.e(appPredictionContext, "context");
        ogo.e(appPredictionSessionId, "sessionId");
        ((lpe) fli.a.f()).s("AppPredictionInputConnectorImpl#createPredictionSession");
        String uiSurface = appPredictionContext.getUiSurface();
        ogo.d(uiSurface, "getUiSurface(...)");
        int predictedTargetCount = appPredictionContext.getPredictedTargetCount();
        Bundle extras = appPredictionContext.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        fhy fhyVar = this.i;
        ogo.b(extras);
        ogo.e(uiSurface, "uiSurface");
        ogo.e(extras, "extras");
        if (!extras.getBoolean("preserve_previous_sessions", false) && ewd.l.contains(uiSurface)) {
            for (Object obj : fhyVar.d(uiSurface)) {
                fhyVar.e(obj);
            }
        }
        synchronized (fhyVar) {
            fhyVar.d.q(uiSurface, appPredictionSessionId);
            fhyVar.e = false;
            if (predictedTargetCount > 0) {
                fhyVar.c.put(uiSurface, Integer.valueOf(predictedTargetCount));
            }
        }
        jzm jzmVar = this.j;
        String uiSurface2 = appPredictionContext.getUiSurface();
        ogo.d(uiSurface2, "getUiSurface(...)");
        Bundle extras2 = appPredictionContext.getExtras();
        ogo.e(uiSurface2, "uiSurface");
        fjv fjvVar = (fjv) jzmVar.e;
        fjvVar.b.e(uiSurface2, extras2);
        fjvVar.c.isPresent();
        jzmVar.a.e(uiSurface2, extras2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        if (defpackage.ogo.i(r5, "hotseat") != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(AppPredictionSessionId appPredictionSessionId) {
        String b = this.i.b(appPredictionSessionId);
        if (b != null) {
            if (ogo.i(b, "share")) {
                this.j.d(b, new ext(this.b, 1, null));
                return ocn.a;
            } else if (((fjw) this.g.f()).d) {
                if (!ogo.i(b, "overview") && !this.i.f(b)) {
                    this.b.b(b);
                }
                if (!ogo.i(b, "home") || !((Boolean) this.c.a()).booleanValue()) {
                    if (ogo.i(b, "overview")) {
                        if (!this.i.f("home")) {
                            this.b.c(new ewx("overview"));
                        }
                    } else {
                        this.j.d(b, new ext(this.b, 0));
                        return ocn.a;
                    }
                }
            }
        }
        return ocn.a;
    }
}
