package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.as.R;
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
/* renamed from: cvs  reason: default package */
/* loaded from: classes.dex */
public final class cvs implements cul {
    public static final lph a = flc.a;
    private final Object A;
    private boolean B;
    private cvr C;
    private cvr D;
    private ceh E;
    private cdr F;
    private SharedPreferences.OnSharedPreferenceChangeListener G;
    private boolean H;
    private final int I;
    private final int J;
    private final int K;
    private final int L;
    private final cwr M;
    public final cpc b;
    public final cji c;
    public final dzd d;
    public final Optional e;
    public final crk f;
    public final cuh g;
    public final Object h;
    public final ExecutorService i;
    public final Optional j;
    public final String k;
    public final String l;
    public final String m;
    public clw n;
    public cvr o;
    public dze p;
    public cuf q;
    public cvx r;
    public Locale s;
    public Optional t;
    public int u;
    private final dch v;
    private final Optional w;
    private final chv x;
    private final ceg y;
    private final Object z;

    public cvs(cji cjiVar, lxu lxuVar, cpc cpcVar, dch dchVar, chv chvVar, dzd dzdVar, Optional optional, ceg cegVar, Optional optional2, cuh cuhVar, crk crkVar, Optional optional3, Optional optional4, cqm cqmVar, Optional optional5, Optional optional6, Context context, Executor executor, ExecutorService executorService, mar marVar) {
        cwr cwrVar = new cwr(context, cjiVar, cuhVar, marVar, cqmVar, optional6, optional5, optional3, optional4, executor);
        this.z = new Object();
        this.h = new Object();
        this.A = new Object();
        this.B = true;
        this.t = Optional.empty();
        this.H = false;
        this.u = 0;
        this.c = cjiVar;
        this.b = cpcVar;
        this.v = dchVar;
        this.x = chvVar;
        this.d = dzdVar;
        this.e = optional;
        this.y = cegVar;
        this.w = optional2;
        this.g = cuhVar;
        this.f = crkVar;
        this.j = optional3;
        this.M = cwrVar;
        this.i = executorService;
        this.I = ((Integer) optional3.map(new cvh(5)).orElse(0)).intValue();
        this.J = ((Integer) optional3.map(new cvh(6)).orElse(0)).intValue();
        this.K = ((Integer) optional3.map(new cvh(1)).orElse(0)).intValue();
        this.l = context.getString(R.string.captions_settings_sound_labels_switch_key);
        this.m = context.getString(R.string.captions_settings_emotion_intensity_switch_key);
        this.k = context.getString(R.string.captions_settings_ec_effects_switch_key);
        this.L = cjiVar.e() * 1024;
    }

    public static cvp F(int i) {
        PipedInputStream pipedInputStream = new PipedInputStream(i);
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream);
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "createConnectedPipedInputAndOutputStreams", 983, "CaptionsSessionImpl.java")).s("createConnectedPipedInputAndOutputStreams(): Successfully set up pipe");
            return new cvp(pipedInputStream, pipedOutputStream);
        } catch (IOException e) {
            throw new cug("Failed to set up pipe", e, 33);
        }
    }

    public static void Q(cji cjiVar) {
        cjiVar.am();
    }

    private final boolean R(Closeable closeable, cvr cvrVar, boolean z, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                this.g.b(new cug("Failed to disable ".concat(str), e, 31));
                return false;
            }
        }
        if (cvrVar != null) {
            synchronized (cvrVar.a) {
                cvrVar.d = false;
                cvrVar.c.b.close();
                if (z) {
                    try {
                        cvrVar.c = F(cvrVar.b);
                    } catch (cug e2) {
                        ((lpe) ((lpe) ((lpe) a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$RecoverableBufferingConnectedPipedStream", "closeStreams", (char) 1026, "CaptionsSessionImpl.java")).s("closeStreamsAndRecreate(): Failed to create new streams.");
                    }
                }
            }
            return true;
        }
        return true;
    }

    private final boolean S() {
        if (this.c.O()) {
            this.w.isPresent();
            return true;
        }
        return false;
    }

    private final void T() {
        cuf cufVar = this.q;
        if (cufVar != null) {
            ((cux) cufVar).d.e.b.set(new cvm(this, cufVar));
        }
    }

    @Override // defpackage.cul
    public final boolean A() {
        return ((Boolean) this.j.map(new cvh(4)).orElse(false)).booleanValue();
    }

    @Override // defpackage.cul
    public final synchronized boolean B() {
        return this.B;
    }

    @Override // defpackage.cul
    public final boolean C() {
        return false;
    }

    @Override // defpackage.cul
    public final synchronized void D() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "enableAsr", 314, "CaptionsSessionImpl.java")).s("enableAsr(): Enabling ASR engine...");
        T();
    }

    public final cvw G() {
        boolean z;
        boolean z2 = true;
        if (this.c.O() && this.b.J() && this.b.H() && !chv.a(this.x)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.c.O() || !this.b.J() || !this.b.H()) {
            z2 = false;
        }
        return new cvw(z, z2, O(), this.c.a());
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [cqn, java.lang.Object] */
    public final void H(boolean z) {
        synchronized (this.h) {
            if (R(this.p, this.o, z, "asr")) {
                this.p = null;
                cuf cufVar = this.q;
                if (cufVar != null && ((cux) cufVar).v.isPresent()) {
                    try {
                        ((cux) cufVar).v.get().close();
                        ((cux) cufVar).v = Optional.empty();
                    } catch (IOException e) {
                        ((lpe) ((lpe) ((lpe) cux.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "deactivateExternalPunctuations", (char) 705, "CaptionsEventFuserImpl.java")).s("deactivateExternalPunctuations(): Failed to close punctuation service");
                    }
                }
            }
        }
    }

    public final void I(boolean z) {
        if (!S()) {
            return;
        }
        synchronized (this.A) {
            if (R(this.F, this.D, z, "emotion recognition")) {
                this.F = null;
            }
        }
    }

    public final void J(boolean z) {
        synchronized (this.z) {
            if (R(this.E, this.C, z, "sound recognition")) {
                this.E = null;
            }
        }
    }

    public final void K(cuf cufVar) {
        synchronized (this.z) {
            if (this.E == null && !B()) {
                try {
                    this.E = this.y.a(this.C.b(), cufVar, this.f);
                    ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "enableSoundRecognition", 705, "CaptionsSessionImpl.java")).u("enableSoundRecognition(): bytesWritten: %d", this.C.a());
                } catch (ceb e) {
                    this.g.b(new cug("Failed to enable sound recognition", e, 21));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [cdq, java.lang.Object] */
    public final void L(cuf cufVar, Locale locale) {
        if (O() && cufVar != null && locale != null && locale.equals(Locale.US)) {
            synchronized (this.A) {
                if (this.F == null && !B()) {
                    try {
                        this.H = true;
                        this.F = this.w.get().a(this.D.b(), cufVar, this.f);
                        long a2 = this.D.a();
                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "startEmotionRecognition", 808, "CaptionsSessionImpl.java")).u("startEmotionRecognition(): bytesWritten: %d", a2);
                        cvx cvxVar = this.r;
                        if (cvxVar != null) {
                            cvxVar.l = (long) (a2 * chw.c);
                            cvxVar.d = cdo.d();
                        }
                        cdr cdrVar = this.F;
                        hgz.at(cdrVar);
                        ((cux) cufVar).w = Optional.of(cdrVar);
                    } catch (cdn e) {
                        this.g.b(new cug("Failed to enable emotion recognition", e));
                    }
                }
            }
        }
    }

    public final synchronized void M(boolean z, Locale locale, boolean z2) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "startRecognitionStreams", 320, "CaptionsSessionImpl.java")).s("start(): Teeing audio through pipe");
        this.r = new cvx(G());
        cue cueVar = new cue() { // from class: cvi
            @Override // defpackage.cue
            public final void a(Exception exc) {
                cvs cvsVar = cvs.this;
                try {
                    ((lpe) ((lpe) ((lpe) cvs.a.g()).i(exc)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "onFuserError", (char) 686, "CaptionsSessionImpl.java")).s("onError(): Error, so shutting down Captions pipeline");
                    cvsVar.close();
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) cvs.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "onFuserError", (char) 690, "CaptionsSessionImpl.java")).s("onError(): Unexpected error shutting down Captions pipeline");
                }
            }
        };
        cvx cvxVar = this.r;
        hgz.at(cvxVar);
        cwr cwrVar = this.M;
        cji cjiVar = cwrVar.b;
        mar marVar = cwrVar.d;
        cux cuxVar = new cux(cwrVar.a, cjiVar, cwrVar.c, cueVar, new cvb(cjiVar, marVar), new iru(), cvxVar, cwrVar.e, cwrVar.f, cwrVar.g, cwrVar.h, cwrVar.i, marVar);
        this.q = cuxVar;
        cuxVar.i(locale);
        if (this.c.S()) {
            this.j.ifPresent(new cvj());
        }
        if (this.c.T()) {
            cvq cvqVar = new cvq(this);
            this.n = cvqVar;
            this.j.ifPresent(new cvk(cvqVar, 1));
        }
        cuf cufVar = this.q;
        if (cufVar != null) {
            ((cux) cufVar).d.d = new cvl(this);
            ((cux) cufVar).e.ifPresent(new cus(1));
        }
        if (z) {
            T();
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "startRecognitionStreams", 365, "CaptionsSessionImpl.java")).s("before enabling sound recognition for the first time");
        cuf cufVar2 = this.q;
        if (cufVar2 != null) {
            K(cufVar2);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "startRecognitionStreams", 369, "CaptionsSessionImpl.java")).s("startRecognitionStreams(): Running Sound Recognition on piped audio");
            return;
        }
        ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "startRecognitionStreams", 371, "CaptionsSessionImpl.java")).s("startRecognitionStreams(): Failed to start sound recognition, fuser is not set");
    }

    public final void N(boolean z) {
        if (z) {
            L(this.q, this.s);
        } else {
            I(true);
        }
    }

    public final boolean O() {
        if (S() && this.b.I() && this.b.H() && !chv.a(this.x)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, clx] */
    public final boolean P() {
        if ((this.c.S() || !chv.a(this.x)) && this.j.isPresent() && !this.j.get().q() && this.b.D()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cul
    public final int a() {
        cuf cufVar = this.q;
        if (cufVar == null) {
            return 0;
        }
        return ((cux) cufVar).p;
    }

    @Override // defpackage.cul
    public final int b() {
        cuf cufVar = this.q;
        if (cufVar == null) {
            return 0;
        }
        return ((cux) cufVar).r;
    }

    @Override // defpackage.cul
    public final int c() {
        return this.c.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.B) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "close", 379, "CaptionsSessionImpl.java")).s("close(): Is already closed, aborting");
            return;
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "close", 383, "CaptionsSessionImpl.java")).s("close(): Shutting down caption pipeline");
        H(false);
        I(false);
        J(false);
        if (this.c.T()) {
            this.j.ifPresent(new cvk(this, 0));
        }
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = this.G;
        if (onSharedPreferenceChangeListener != null) {
            this.b.x(onSharedPreferenceChangeListener);
        }
        cuf cufVar = this.q;
        if (cufVar != null) {
            cufVar.close();
            this.q = null;
        }
        this.j.ifPresent(new cvj());
        this.v.b();
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "close", 410, "CaptionsSessionImpl.java")).s("close(): Stopped teeing system audio");
        this.B = true;
    }

    @Override // defpackage.cul
    public final int d() {
        return ((Integer) this.j.map(new cvh(2)).orElse(0)).intValue() - this.K;
    }

    @Override // defpackage.cul
    public final int e() {
        cuf cufVar = this.q;
        if (cufVar == null) {
            return 0;
        }
        return ((cux) cufVar).o;
    }

    @Override // defpackage.cul
    public final int f() {
        return ((Integer) this.j.map(new cvh(0)).orElse(0)).intValue() - this.I;
    }

    @Override // defpackage.cul
    public final int g() {
        return ((Integer) this.j.map(new cvh(3)).orElse(0)).intValue() - this.J;
    }

    @Override // defpackage.cul
    public final int h() {
        cuf cufVar = this.q;
        if (cufVar == null) {
            return 0;
        }
        return ((cux) cufVar).s;
    }

    @Override // defpackage.cul
    public final long i() {
        cux cuxVar;
        int i;
        cuf cufVar = this.q;
        if (cufVar != null && (i = (cuxVar = (cux) cufVar).q) > 0) {
            return cuxVar.t / i;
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
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            lgq g = this.q.g();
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
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            lgq h = this.q.h();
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
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            return ((ctz) this.q.g().get(0)).a;
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale r() {
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.g().isEmpty()) {
            return ((ctz) hgz.v(this.q.g())).a;
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale s() {
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) this.q.h().get(0);
            if (cunVar.c) {
                return cunVar.a;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale t() {
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) hgz.v(this.q.h());
            if (cunVar.c) {
                return cunVar.a;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale u() {
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) this.q.h().get(0);
            if (cunVar.c) {
                return cunVar.b;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Locale v() {
        cuf cufVar = this.q;
        if (cufVar != null && !cufVar.h().isEmpty()) {
            cun cunVar = (cun) hgz.v(this.q.h());
            if (cunVar.c) {
                return cunVar.b;
            }
        }
        return Locale.ROOT;
    }

    @Override // defpackage.cul
    public final Set w() {
        cuf cufVar = this.q;
        if (cufVar == null) {
            return lmi.a;
        }
        return ((cux) cufVar).m;
    }

    @Override // defpackage.cul
    public final synchronized void x(final boolean z, final Locale locale, final boolean z2) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl", "start", 264, "CaptionsSessionImpl.java")).v("start(): CaptionsRunner starting. Enable asr: %s", Boolean.valueOf(z));
        this.B = false;
        this.s = locale;
        int i = this.L;
        this.o = new cvr(F(i), true, i);
        int i2 = this.L;
        this.C = new cvr(F(i2), false, i2);
        lgl lglVar = new lgl();
        lglVar.h(this.o);
        lglVar.h(this.C);
        if (S()) {
            int i3 = this.L;
            cvr cvrVar = new cvr(F(i3), true, i3);
            this.D = cvrVar;
            lglVar.h(cvrVar);
        }
        try {
            this.v.a(lglVar.f(), new dcg() { // from class: cvf
                @Override // defpackage.dcg
                public final void a() {
                    cvs.this.M(z, locale, z2);
                }
            });
            cvo cvoVar = new cvo(this);
            this.G = cvoVar;
            this.b.n(cvoVar);
        } catch (dcj e) {
            throw new cug("Failed to start teeing system audio", e, 32);
        }
    }

    @Override // defpackage.cul
    public final boolean y() {
        return this.H;
    }

    @Override // defpackage.cul
    public final boolean z() {
        cuf cufVar = this.q;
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
