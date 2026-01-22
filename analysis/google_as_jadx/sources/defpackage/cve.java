package defpackage;

import android.content.Context;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cve  reason: default package */
/* loaded from: classes.dex */
public final class cve implements cuj {
    public static final /* synthetic */ int r = 0;
    private static final lph s = flc.a;
    public final cji a;
    public final cpc b;
    public final dci c;
    public final dzd d;
    public final Optional e;
    public final ceg f;
    public final Optional g;
    public final cqm h;
    public final Optional i;
    public final Context j;
    public final maq k;
    public final mar l;
    public final Executor m;
    public final Optional n;
    public final Optional o;
    public final Optional p;
    public final lxu q;
    private final cnt t;
    private final Optional u;
    private cul v;

    public cve(cji cjiVar, lxu lxuVar, cpc cpcVar, dci dciVar, dzd dzdVar, Optional optional, ceg cegVar, Optional optional2, cnt cntVar, cqm cqmVar, Optional optional3, Optional optional4, Optional optional5, Optional optional6, Optional optional7, Context context, maq maqVar, Executor executor, mar marVar) {
        this.a = cjiVar;
        this.q = lxuVar;
        this.b = cpcVar;
        this.c = dciVar;
        this.d = dzdVar;
        this.e = optional;
        this.f = cegVar;
        this.g = optional2;
        this.t = cntVar;
        this.h = cqmVar;
        this.i = optional3;
        this.u = optional4;
        this.n = optional5;
        this.o = optional6;
        this.p = optional7;
        this.j = context;
        this.k = maqVar;
        this.m = executor;
        this.l = marVar;
    }

    private final boolean b() {
        if (this.a.J()) {
            this.u.isPresent();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x010d, code lost:
        if (((java.lang.Boolean) r14.map(new defpackage.cvd(r2)).orElse(false)).booleanValue() != false) goto L36;
     */
    /* JADX WARN: Type inference failed for: r0v17, types: [cuc, java.lang.Object] */
    @Override // defpackage.cuj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cul a(cuh cuhVar, final crk crkVar, cxl cxlVar) {
        cul a;
        cul culVar = this.v;
        if (culVar != null) {
            lph lphVar = s;
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl", "start", 170, "CaptionsRunnerImpl.java")).J("start(): Previous session status: 'closed = %s' | 'closing = %s'", culVar.B(), culVar.C());
            if (!culVar.B() && !culVar.C()) {
                try {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl", "start", 177, "CaptionsRunnerImpl.java")).s("CaptionsRunner::start(): There is an active session in progress - closing");
                    culVar.close();
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) s.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl", "start", (char) 181, "CaptionsRunnerImpl.java")).s("CaptionsRunner::start(): IO error closing the session");
                }
            }
            this.v = null;
        }
        final chv chvVar = cxlVar.b;
        boolean a2 = chv.a(chvVar);
        if (a2 && !b()) {
            throw new IllegalStateException("start(): Call audio source is not supported.");
        }
        lph lphVar2 = s;
        ((lpe) ((lpe) lphVar2.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl", "start", 195, "CaptionsRunnerImpl.java")).v("start(): Creating new CaptionsSession for audio source: %s", chvVar);
        this.t.y();
        cub cubVar = new cub() { // from class: cvc
            @Override // defpackage.cub
            public final cul a(cuh cuhVar2, boolean z) {
                Optional empty;
                Optional empty2;
                cve cveVar = cve.this;
                dci dciVar = cveVar.c;
                chv chvVar2 = chvVar;
                dch a3 = dciVar.a(chvVar2);
                if (cveVar.a.T()) {
                    empty = cveVar.o;
                } else {
                    empty = Optional.empty();
                }
                Optional optional = empty;
                Optional optional2 = cveVar.p;
                cqm cqmVar = cveVar.h;
                if (z) {
                    cveVar.n.isPresent();
                    cveVar.n.get();
                    empty2 = Optional.of(new dfh());
                } else {
                    empty2 = Optional.empty();
                }
                Optional optional3 = cveVar.g;
                ceg cegVar = cveVar.f;
                Optional optional4 = cveVar.e;
                dzd dzdVar = cveVar.d;
                cpc cpcVar = cveVar.b;
                lxu lxuVar = cveVar.q;
                cji cjiVar = cveVar.a;
                crk crkVar2 = crkVar;
                cveVar.i.isPresent();
                return new cvs(cjiVar, lxuVar, cpcVar, a3, chvVar2, dzdVar, optional4, cegVar, optional3, cuhVar2, crkVar2, optional, optional2, cqmVar, empty2, Optional.empty(), cveVar.j, cveVar.m, cveVar.k, cveVar.l);
            }
        };
        boolean z = false;
        if (a2 && b()) {
            ((lpe) ((lpe) lphVar2.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsRunnerImpl", "start", 209, "CaptionsRunnerImpl.java")).s("start(): Creating new CallSession.");
            a = this.u.get().a(cuhVar, cubVar, this.j, cxlVar);
        } else {
            a = cubVar.a(cuhVar, false);
        }
        cji cjiVar = this.a;
        Locale locale = Locale.US;
        if (cjiVar.T()) {
            this.o.isPresent();
            if (cxlVar.l.isPresent()) {
                locale = Locale.forLanguageTag((String) cxlVar.l.get());
            }
        }
        Optional optional = cxlVar.c;
        if (!a2) {
            final Set u = this.a.u();
            Objects.requireNonNull(u);
        }
        z = true;
        a.x(true, locale, z);
        this.v = a;
        return a;
    }
}
