package defpackage;

import android.content.Context;
import j$.time.Instant;
import j$.util.Optional;
import java.io.Closeable;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cxb  reason: default package */
/* loaded from: classes.dex */
public final class cxb implements cul {
    public static final lph a = flc.a;
    private final cwr A;
    public final cpc b;
    public final cji c;
    public final dzd d;
    public final Optional e;
    public final crk f;
    public final cuh g;
    public final Object h;
    public final ExecutorService i;
    public final Optional j;
    public clw k;
    public cxa l;
    public dze m;
    public cuf n;
    public Optional o;
    public int p;
    private final dch q;
    private final chv r;
    private final ceg s;
    private final Object t;
    private boolean u;
    private cxa v;
    private ceh w;
    private final int x;
    private final int y;
    private final int z;

    public cxb(cji cjiVar, lxu lxuVar, cpc cpcVar, dch dchVar, chv chvVar, dzd dzdVar, Optional optional, ceg cegVar, cuh cuhVar, crk crkVar, Optional optional2, Optional optional3, cqm cqmVar, Optional optional4, Optional optional5, Context context, Executor executor, ExecutorService executorService, mar marVar) {
        cwr cwrVar = new cwr(context, cjiVar, cuhVar, marVar, cqmVar, optional5, optional4, optional2, optional3, executor);
        this.t = new Object();
        this.h = new Object();
        this.u = true;
        this.o = Optional.empty();
        this.p = 0;
        this.c = cjiVar;
        this.b = cpcVar;
        this.q = dchVar;
        this.r = chvVar;
        this.d = dzdVar;
        this.e = optional;
        this.s = cegVar;
        this.g = cuhVar;
        this.f = crkVar;
        this.j = optional2;
        this.A = cwrVar;
        this.i = executorService;
        this.x = ((Integer) optional2.map(new cwo(1)).orElse(0)).intValue();
        this.y = ((Integer) optional2.map(new cwo(3)).orElse(0)).intValue();
        this.z = ((Integer) optional2.map(new cwo(4)).orElse(0)).intValue();
    }

    public static cwy F() {
        PipedInputStream pipedInputStream = new PipedInputStream(20480);
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream);
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "createConnectedPipedInputAndOutputStreams", 800, "CaptionsSessionImpl.java")).s("createConnectedPipedInputAndOutputStreams(): Successfully set up pipe");
            return new cwy(pipedInputStream, pipedOutputStream);
        } catch (IOException e) {
            throw new cug("Failed to set up pipe", e, 33);
        }
    }

    public static void L(cji cjiVar) {
        cjiVar.am();
    }

    private final boolean M(Closeable closeable, cxa cxaVar, boolean z, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                this.g.b(new cug("Failed to disable ".concat(str), e, 31));
                return false;
            }
        }
        if (cxaVar != null) {
            synchronized (cxaVar.a) {
                cxaVar.c = false;
                cxaVar.b.b.close();
                if (z) {
                    try {
                        cxaVar.b = F();
                    } catch (cug e2) {
                        ((lpe) ((lpe) ((lpe) a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl$RecoverableBufferingConnectedPipedStream", "closeStreams", (char) 840, "CaptionsSessionImpl.java")).s("closeStreamsAndRecreate(): Failed to create new streams.");
                    }
                }
            }
            return true;
        }
        return true;
    }

    private final void N() {
        cuf cufVar = this.n;
        if (cufVar != null) {
            ((cwe) cufVar).c.e.b.set(new cww(this, cufVar));
        }
    }

    @Override // defpackage.cul
    public final boolean A() {
        return ((Boolean) this.j.map(new cwo(6)).orElse(false)).booleanValue();
    }

    @Override // defpackage.cul
    public final synchronized boolean B() {
        return this.u;
    }

    @Override // defpackage.cul
    public final boolean C() {
        return false;
    }

    @Override // defpackage.cul
    public final synchronized void D() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "enableAsr", 264, "CaptionsSessionImpl.java")).s("enableAsr(): Enabling ASR engine...");
        N();
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [cqn, java.lang.Object] */
    public final void G(boolean z) {
        synchronized (this.h) {
            if (M(this.m, this.l, z, "asr")) {
                this.m = null;
                cuf cufVar = this.n;
                if (cufVar != null && ((cwe) cufVar).s.isPresent()) {
                    try {
                        ((cwe) cufVar).s.get().close();
                        ((cwe) cufVar).s = Optional.empty();
                    } catch (IOException e) {
                        ((lpe) ((lpe) ((lpe) cwe.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "deactivateExternalPunctuations", (char) 579, "CaptionsEventFuserImpl.java")).s("deactivateExternalPunctuations(): Failed to close punctuation service");
                    }
                }
            }
        }
    }

    public final void H(boolean z) {
        synchronized (this.t) {
            if (M(this.w, this.v, z, "sound recognition")) {
                this.w = null;
            }
        }
    }

    public final void I(cuf cufVar) {
        synchronized (this.t) {
            if (this.w == null && !B()) {
                try {
                    this.w = this.s.a(this.v.a(), cufVar, this.f);
                    this.v.b();
                } catch (ceb e) {
                    this.g.b(new cug("Failed to enable sound recognition", e, 21));
                }
            }
        }
    }

    public final synchronized void J(boolean z, Locale locale, boolean z2) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "startRecognitionStreams", 270, "CaptionsSessionImpl.java")).s("start(): Teeing audio through pipe");
        cue cueVar = new cue() { // from class: cws
            @Override // defpackage.cue
            public final void a(Exception exc) {
                cxb cxbVar = cxb.this;
                try {
                    ((lpe) ((lpe) ((lpe) cxb.a.g()).i(exc)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "onFuserError", (char) 611, "CaptionsSessionImpl.java")).s("onError(): Error, so shutting down Captions pipeline");
                    cxbVar.close();
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) cxb.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "onFuserError", (char) 615, "CaptionsSessionImpl.java")).s("onError(): Unexpected error shutting down Captions pipeline");
                }
            }
        };
        cwr cwrVar = this.A;
        boolean J = this.b.J();
        cji cjiVar = cwrVar.b;
        mar marVar = cwrVar.d;
        cwe cweVar = new cwe(cwrVar.a, cjiVar, cwrVar.c, cueVar, new cwj(cjiVar, marVar), new chy(), J, cwrVar.e, cwrVar.f, cwrVar.g, cwrVar.h, cwrVar.i, marVar);
        this.n = cweVar;
        cweVar.i(locale);
        if (this.c.S()) {
            this.j.ifPresent(new cwt());
        }
        if (this.c.T()) {
            cwz cwzVar = new cwz(this);
            this.k = cwzVar;
            this.j.ifPresent(new cwu(cwzVar, 0));
        }
        cuf cufVar = this.n;
        if (cufVar != null) {
            ((cwe) cufVar).c.d = new cwv(this);
            ((cwe) cufVar).d.ifPresent(new cwa(1));
        }
        if (z) {
            N();
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "startRecognitionStreams", 313, "CaptionsSessionImpl.java")).s("before enabling sound recognition for the first time");
        cuf cufVar2 = this.n;
        if (cufVar2 != null) {
            I(cufVar2);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "startRecognitionStreams", 317, "CaptionsSessionImpl.java")).s("startRecognitionStreams(): Running Sound Recognition on piped audio");
            return;
        }
        ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "startRecognitionStreams", 319, "CaptionsSessionImpl.java")).s("startRecognitionStreams(): Failed to start sound recognition, fuser is not set");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, clx] */
    public final boolean K() {
        if ((this.c.S() || !chv.a(this.r)) && this.j.isPresent() && !this.j.get().q() && this.b.D()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cul
    public final int a() {
        cuf cufVar = this.n;
        if (cufVar == null) {
            return 0;
        }
        return ((cwe) cufVar).o;
    }

    @Override // defpackage.cul
    public final /* synthetic */ int b() {
        return 0;
    }

    @Override // defpackage.cul
    public final int c() {
        return this.c.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.u) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "close", 327, "CaptionsSessionImpl.java")).s("close(): Is already closed, aborting");
            return;
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "close", 331, "CaptionsSessionImpl.java")).s("close(): Shutting down caption pipeline");
        G(false);
        H(false);
        if (this.c.T()) {
            this.j.ifPresent(new cwu(this, 1));
        }
        cuf cufVar = this.n;
        if (cufVar != null) {
            cufVar.close();
            this.n = null;
        }
        this.j.ifPresent(new cwt());
        this.q.b();
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "close", 353, "CaptionsSessionImpl.java")).s("close(): Stopped teeing system audio");
        this.u = true;
    }

    @Override // defpackage.cul
    public final int d() {
        return ((Integer) this.j.map(new cwo(0)).orElse(0)).intValue() - this.z;
    }

    @Override // defpackage.cul
    public final int e() {
        cuf cufVar = this.n;
        if (cufVar == null) {
            return 0;
        }
        return ((cwe) cufVar).n;
    }

    @Override // defpackage.cul
    public final int f() {
        return ((Integer) this.j.map(new cwo(2)).orElse(0)).intValue() - this.x;
    }

    @Override // defpackage.cul
    public final int g() {
        return ((Integer) this.j.map(new cwo(5)).orElse(0)).intValue() - this.y;
    }

    @Override // defpackage.cul
    public final /* synthetic */ int h() {
        return 0;
    }

    @Override // defpackage.cul
    public final long i() {
        cwe cweVar;
        int i;
        cuf cufVar = this.n;
        if (cufVar != null && (i = (cweVar = (cwe) cufVar).p) > 0) {
            return cweVar.q / i;
        }
        return 0L;
    }

    @Override // defpackage.cul
    public final cuk j() {
        this.c.al();
        return cuk.DISABLED_BY_FLAG;
    }

    @Override // defpackage.cul
    public final lgq k() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            lgq g = this.n.g();
            lgl lglVar = new lgl();
            int i = 0;
            while (i < g.size() - 1) {
                int i2 = i + 1;
                lglVar.h(new cty(((ctz) g.get(i)).a, ((ctz) g.get(i2)).b - ((ctz) g.get(i)).b));
                i = i2;
            }
            lglVar.h(new cty(((ctz) hgz.v(g)).a, Instant.now().toEpochMilli() - ((ctz) hgz.v(g)).b));
            return lglVar.f();
        }
        int i3 = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.cul
    public final lgq l() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            lgq h = this.n.h();
            lgl lglVar = new lgl();
            int size = h.size();
            cun cunVar = null;
            for (int i = 0; i < size; i++) {
                cun cunVar2 = (cun) h.get(i);
                if (cunVar != null) {
                    long j = cunVar2.d - cunVar.d;
                    if (j >= 1000) {
                        lglVar.h(new cum(cunVar.a, cunVar.b, j));
                    }
                }
                if (true != cunVar2.c) {
                    cunVar = null;
                } else {
                    cunVar = cunVar2;
                }
            }
            if (cunVar != null) {
                lglVar.h(new cum(cunVar.a, cunVar.b, Instant.now().minusMillis(cunVar.d).toEpochMilli()));
            }
            return lglVar.f();
        }
        int i2 = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.cul
    public final /* synthetic */ Optional m() {
        return Optional.empty();
    }

    @Override // defpackage.cul
    public final /* synthetic */ Optional n() {
        return Optional.empty();
    }

    @Override // defpackage.cul
    public final /* synthetic */ Optional o() {
        return Optional.empty();
    }

    @Override // defpackage.cul
    public final /* synthetic */ Optional p() {
        return Optional.empty();
    }

    @Override // defpackage.cul
    public final Locale q() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            return ((ctz) this.n.g().get(0)).a;
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale r() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            return ((ctz) hgz.v(this.n.g())).a;
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale s() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) this.n.h().get(0);
            if (cunVar.c) {
                return cunVar.a;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale t() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) hgz.v(this.n.h());
            if (cunVar.c) {
                return cunVar.a;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale u() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) this.n.h().get(0);
            if (cunVar.c) {
                return cunVar.b;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale v() {
        cuf cufVar = this.n;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) hgz.v(this.n.h());
            if (cunVar.c) {
                return cunVar.b;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Set w() {
        cuf cufVar = this.n;
        if (cufVar == null) {
            return lmi.a;
        }
        return ((cwe) cufVar).l;
    }

    @Override // defpackage.cul
    public final synchronized void x(final boolean z, final Locale locale, final boolean z2) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl", "start", 232, "CaptionsSessionImpl.java")).v("start(): CaptionsRunner starting. Enable asr: %s", Boolean.valueOf(z));
        this.u = false;
        this.l = new cxa(F(), true);
        this.v = new cxa(F(), false);
        lgl lglVar = new lgl();
        lglVar.h(this.l);
        lglVar.h(this.v);
        try {
            this.q.a(lglVar.f(), new dcg() { // from class: cwq
                @Override // defpackage.dcg
                public final void a() {
                    cxb.this.J(z, locale, z2);
                }
            });
        } catch (dcj e) {
            throw new cug("Failed to start teeing system audio", e, 32);
        }
    }

    @Override // defpackage.cul
    public final /* synthetic */ boolean y() {
        return false;
    }

    @Override // defpackage.cul
    public final boolean z() {
        cuf cufVar = this.n;
        if (cufVar == null) {
            return false;
        }
        lgq h = cufVar.h();
        if (!h.isEmpty() && !((cun) h.get(0)).c) {
            int size = h.size();
            int i = 0;
            while (i < size) {
                boolean z = ((cun) h.get(i)).c;
                i++;
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cul
    public final void E() {
    }
}
