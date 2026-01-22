package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dfr  reason: default package */
/* loaded from: classes.dex */
public final class dfr implements cul {
    public static final lph a = flc.a;
    private clw A;
    private final ndp B;
    public final cuh b;
    public final boolean c;
    public final ddx d;
    public final mar e;
    public final Context f;
    public final cxl g;
    public final boolean h;
    public Optional i;
    public Optional j;
    public Optional k;
    final cuh l;
    final dfq m;
    public final cul n;
    public final dft o;
    public final AtomicReference p = new AtomicReference(Locale.US);
    public final AtomicReference q = new AtomicReference(Locale.US);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final Object s = new Object();
    public final AtomicBoolean t = new AtomicBoolean(true);
    public boolean u = true;
    public boolean v = false;
    public volatile boolean w;
    private final chv x;
    private final boolean y;
    private final Optional z;

    public dfr(cuh cuhVar, ddx ddxVar, cub cubVar, cxl cxlVar, mar marVar, Context context, cji cjiVar, ndp ndpVar, Optional optional) {
        boolean z;
        this.i = Optional.empty();
        this.j = Optional.empty();
        this.k = Optional.empty();
        boolean z2 = true;
        this.b = cuhVar;
        this.d = ddxVar;
        this.g = cxlVar;
        chv chvVar = cxlVar.b;
        this.x = chvVar;
        Optional optional2 = cxlVar.c;
        if (cjiVar.aa() && chvVar == chv.AUDIO_SOURCE_VOIP_CALL && (!optional2.isPresent() || !cjiVar.z().contains(optional2.get()))) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.e = marVar;
        this.f = context;
        this.B = ndpVar;
        this.z = optional;
        this.w = !z;
        this.m = new dfq(this);
        z2 = (cjiVar.ac() && cxlVar.i) ? z2 : false;
        this.y = z2;
        this.o = new dft(marVar, cuhVar, context.getResources().getInteger(R.integer.silence_after_final_for_turn_indicator_millis));
        this.h = cjiVar.T();
        dfo dfoVar = new dfo(this);
        this.l = dfoVar;
        this.n = cubVar.a(dfoVar, z);
        if (z2) {
            this.i = Optional.of(0);
            this.j = Optional.of(0);
            this.k = Optional.of(0);
        }
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "<init>", 148, "CallSessionImpl.java")).K("CallSessionImpl: Created for audioSource: %s, package: %s, detectStreamStart: %s", chvVar, cxlVar.c, Boolean.valueOf(z));
    }

    @Override // defpackage.cul
    public final boolean A() {
        return this.n.A();
    }

    @Override // defpackage.cul
    public final boolean B() {
        boolean z;
        synchronized (this.s) {
            z = this.u;
        }
        return z;
    }

    @Override // defpackage.cul
    public final boolean C() {
        boolean z;
        synchronized (this.s) {
            z = this.v;
        }
        return z;
    }

    @Override // defpackage.cul
    public final void D() {
        throw new UnsupportedOperationException("CallSessionImpl::enableAsr() is not supported.");
    }

    @Override // defpackage.cul
    public final void E() {
        this.n.E();
    }

    public final void F(final der derVar) {
        final deq deqVar = derVar.a;
        if (derVar.c.isPresent()) {
            ndp ndpVar = this.B;
            final Consumer consumer = new Consumer() { // from class: dfl
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    lph lphVar = dfr.a;
                    int intValue = ((Integer) derVar.c.get()).intValue();
                    deq deqVar2 = deq.this;
                    ((crc) obj).l(deqVar2.b, deqVar2.a, intValue);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    return Consumer$CC.$default$andThen(this, consumer2);
                }
            };
            Object obj = ndpVar.a;
            Objects.requireNonNull(consumer);
            ((Optional) obj).ifPresent(new Consumer() { // from class: crd
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    Consumer.this.accept((crc) obj2);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    return Consumer$CC.$default$andThen(this, consumer2);
                }
            });
            return;
        }
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "notifyListenerPlaybackProgress", 565, "CallSessionImpl.java")).v("notifyListenerPlaybackProgress(): Unexpected empty progress for request type: %s", deqVar.getClass().getName());
    }

    public final void G() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "startCallAnsweredSession", 496, "CallSessionImpl.java")).s("CallSessionImpl::startCallAnsweredSession()");
        mgb.Q(lys.g(maf.q(this.d.c(this.x)), new dfj(this, 1), this.e), new dfm(this, 2), this.e);
    }

    @Override // defpackage.cul
    public final int a() {
        return this.n.a();
    }

    @Override // defpackage.cul
    public final /* synthetic */ int b() {
        return 0;
    }

    @Override // defpackage.cul
    public final int c() {
        return this.n.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        clw clwVar;
        synchronized (this.s) {
            if (!this.u && !this.v) {
                this.v = true;
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "close", 210, "CallSessionImpl.java")).s("CallSessionImpl::close(): Shutting down call pipeline.");
                this.n.close();
                this.t.set(true);
                this.o.close();
                if (this.h && (clwVar = this.A) != null) {
                    this.z.ifPresent(new dfk(clwVar, 1));
                }
                mgb.Q(lys.g(maf.q(this.d.d()), new dfj(this, 0), this.e), new dfm(this, 1), this.e);
                return;
            }
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "close", 205, "CallSessionImpl.java")).s("CallSessionImpl::close(): Is already closed or closing, aborting.");
        }
    }

    @Override // defpackage.cul
    public final int d() {
        return this.n.d();
    }

    @Override // defpackage.cul
    public final int e() {
        return this.n.e();
    }

    @Override // defpackage.cul
    public final /* synthetic */ int f() {
        return 0;
    }

    @Override // defpackage.cul
    public final /* synthetic */ int g() {
        return 0;
    }

    @Override // defpackage.cul
    public final /* synthetic */ int h() {
        return 0;
    }

    @Override // defpackage.cul
    public final long i() {
        return this.n.i();
    }

    @Override // defpackage.cul
    public final cuk j() {
        return this.n.j();
    }

    @Override // defpackage.cul
    public final /* synthetic */ lgq k() {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.cul
    public final /* synthetic */ lgq l() {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.cul
    public final Optional m() {
        return Optional.of(this.m);
    }

    @Override // defpackage.cul
    public final Optional n() {
        return this.j;
    }

    @Override // defpackage.cul
    public final Optional o() {
        return this.k;
    }

    @Override // defpackage.cul
    public final Optional p() {
        return this.i;
    }

    @Override // defpackage.cul
    public final Locale q() {
        return this.n.q();
    }

    @Override // defpackage.cul
    public final Locale r() {
        return this.n.r();
    }

    @Override // defpackage.cul
    public final Locale s() {
        return this.n.s();
    }

    @Override // defpackage.cul
    public final Locale t() {
        return this.n.t();
    }

    @Override // defpackage.cul
    public final Locale u() {
        return this.n.u();
    }

    @Override // defpackage.cul
    public final Locale v() {
        return this.n.v();
    }

    @Override // defpackage.cul
    public final Set w() {
        return this.n.w();
    }

    @Override // defpackage.cul
    public final void x(boolean z, Locale locale, boolean z2) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "start", 156, "CallSessionImpl.java")).H("CallSessionImpl::start(): starting CallSessionImpl. Audio source: %s. Should detect stream start: %s", this.x, this.c);
        synchronized (this.s) {
            if (this.v) {
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "start", 163, "CallSessionImpl.java")).s("CallSessionImpl::start(): called while session is in closing state");
                return;
            }
            this.u = false;
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "start", 170, "CallSessionImpl.java")).v("CallSessionImpl::start(): stream started: %s.", Boolean.valueOf(this.w));
            if (this.h) {
                this.p.set(locale);
                if (this.A == null) {
                    this.A = new dfn(this);
                }
                this.z.ifPresent(new dfk(this.A, 0));
            }
            if (this.w) {
                G();
                return;
            }
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "start", 189, "CallSessionImpl.java")).s("CallSessionImpl::start(): stream start is not detected. Starting captions session for detection process.");
            this.n.x(false, Locale.US, true);
        }
    }

    @Override // defpackage.cul
    public final /* synthetic */ boolean y() {
        return false;
    }

    @Override // defpackage.cul
    public final boolean z() {
        return this.n.z();
    }
}
