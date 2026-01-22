package defpackage;

import android.content.Context;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cwm  reason: default package */
/* loaded from: classes.dex */
public final class cwm implements cuj {
    public static final /* synthetic */ int q = 0;
    private static final lph r = flc.a;
    public final cji a;
    public final cpc b;
    public final dci c;
    public final dzd d;
    public final Optional e;
    public final ceg f;
    public final cqm g;
    public final Optional h;
    public final Context i;
    public final maq j;
    public final mar k;
    public final Executor l;
    public final Optional m;
    public final Optional n;
    public final Optional o;
    public final lxu p;
    private final cnt s;
    private final Optional t;
    private cul u;

    public cwm(cji cjiVar, lxu lxuVar, cpc cpcVar, dci dciVar, dzd dzdVar, Optional optional, ceg cegVar, cnt cntVar, cqm cqmVar, Optional optional2, Optional optional3, Optional optional4, Optional optional5, Optional optional6, Context context, maq maqVar, Executor executor, mar marVar) {
        this.a = cjiVar;
        this.p = lxuVar;
        this.b = cpcVar;
        this.c = dciVar;
        this.d = dzdVar;
        this.e = optional;
        this.f = cegVar;
        this.s = cntVar;
        this.g = cqmVar;
        this.h = optional2;
        this.t = optional3;
        this.m = optional4;
        this.n = optional5;
        this.o = optional6;
        this.i = context;
        this.j = maqVar;
        this.l = executor;
        this.k = marVar;
    }

    private final boolean b() {
        if (this.a.J()) {
            this.t.isPresent();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x010d, code lost:
        if (((java.lang.Boolean) r14.map(new defpackage.cwl(r2)).orElse(false)).booleanValue() != false) goto L36;
     */
    /* JADX WARN: Type inference failed for: r0v17, types: [cuc, java.lang.Object] */
    @Override // defpackage.cuj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cul a(cuh cuhVar, final crk crkVar, cxl cxlVar) {
        cul a;
        cul culVar = this.u;
        if (culVar != null) {
            lph lphVar = r;
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsRunnerImpl", "start", 165, "CaptionsRunnerImpl.java")).J("start(): Previous session status: 'closed = %s' | 'closing = %s'", culVar.B(), culVar.C());
            if (!culVar.B() && !culVar.C()) {
                try {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsRunnerImpl", "start", 172, "CaptionsRunnerImpl.java")).s("CaptionsRunner::start(): There is an active session in progress - closing");
                    culVar.close();
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) r.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsRunnerImpl", "start", (char) 176, "CaptionsRunnerImpl.java")).s("CaptionsRunner::start(): IO error closing the session");
                }
            }
            this.u = null;
        }
        final chv chvVar = cxlVar.b;
        boolean a2 = chv.a(chvVar);
        if (a2 && !b()) {
            throw new IllegalStateException("start(): Call audio source is not supported.");
        }
        lph lphVar2 = r;
        ((lpe) ((lpe) lphVar2.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsRunnerImpl", "start", 190, "CaptionsRunnerImpl.java")).v("start(): Creating new CaptionsSession for audio source: %s", chvVar);
        this.s.y();
        cub cubVar = new cub() { // from class: cwk
            @Override // defpackage.cub
            public final cul a(cuh cuhVar2, boolean z) {
                Optional empty;
                Optional empty2;
                cwm cwmVar = cwm.this;
                dci dciVar = cwmVar.c;
                chv chvVar2 = chvVar;
                dch a3 = dciVar.a(chvVar2);
                if (cwmVar.a.T()) {
                    empty = cwmVar.n;
                } else {
                    empty = Optional.empty();
                }
                Optional optional = empty;
                Optional optional2 = cwmVar.o;
                cqm cqmVar = cwmVar.g;
                if (z) {
                    cwmVar.m.isPresent();
                    cwmVar.m.get();
                    empty2 = Optional.of(new dfh());
                } else {
                    empty2 = Optional.empty();
                }
                ceg cegVar = cwmVar.f;
                Optional optional3 = cwmVar.e;
                dzd dzdVar = cwmVar.d;
                cpc cpcVar = cwmVar.b;
                lxu lxuVar = cwmVar.p;
                cji cjiVar = cwmVar.a;
                crk crkVar2 = crkVar;
                cwmVar.h.isPresent();
                return new cxb(cjiVar, lxuVar, cpcVar, a3, chvVar2, dzdVar, optional3, cegVar, cuhVar2, crkVar2, optional, optional2, cqmVar, empty2, Optional.empty(), cwmVar.i, cwmVar.l, cwmVar.j, cwmVar.k);
            }
        };
        boolean z = false;
        if (a2 && b()) {
            ((lpe) ((lpe) lphVar2.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsRunnerImpl", "start", 204, "CaptionsRunnerImpl.java")).s("start(): Creating new CallSession.");
            a = this.t.get().a(cuhVar, cubVar, this.i, cxlVar);
        } else {
            a = cubVar.a(cuhVar, false);
        }
        cji cjiVar = this.a;
        Locale locale = Locale.US;
        if (cjiVar.T()) {
            this.n.isPresent();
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
        this.u = a;
        return a;
    }
}
