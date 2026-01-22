package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.as.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cwe  reason: default package */
/* loaded from: classes.dex */
public final class cwe implements cuf {
    public static final lph a = flc.a;
    private static final lhz t = lhz.M(chz.LAUGHTER, chz.CLAPPING, chz.CHEERING, chz.APPLAUSE, chz.MUSIC);
    private final Optional A;
    private Optional G;
    private volatile boolean H;
    private boolean I;
    public final cji b;
    public final cwj c;
    public final Optional d;
    public final cqm e;
    public final Optional f;
    public final maq g;
    private final Context u;
    private final cuh v;
    private final cue w;
    private final chy x;
    private final boolean y;
    private final Optional z;
    private final AtomicBoolean B = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicReference i = new AtomicReference(Locale.ROOT);
    public final AtomicReference j = new AtomicReference(Locale.ROOT);
    public final AtomicReference k = new AtomicReference(lmi.a);
    public final HashSet l = new HashSet();
    public final List m = new ArrayList();
    private final List C = new ArrayList();
    private int D = 1;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public long q = 0;
    public Optional r = Optional.empty();
    public Optional s = Optional.empty();
    private Optional E = Optional.empty();
    private final Optional F = Optional.empty();

    public cwe(Context context, cji cjiVar, cuh cuhVar, cue cueVar, cwj cwjVar, chy chyVar, boolean z, cqm cqmVar, Optional optional, Optional optional2, Optional optional3, Optional optional4, maq maqVar) {
        Optional.empty();
        this.G = Optional.empty();
        this.H = true;
        this.I = false;
        this.u = context;
        this.b = cjiVar;
        this.v = cuhVar;
        this.w = cueVar;
        this.c = cwjVar;
        this.x = chyVar;
        this.y = z;
        this.e = cqmVar;
        this.f = optional;
        this.d = optional2;
        this.z = optional3;
        this.A = optional4;
        this.g = new hsx(maqVar);
    }

    private final void l(Locale locale, boolean z) {
        this.g.execute(new cwc(this, locale, z, 1));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [cqn, java.lang.Object] */
    @Override // defpackage.dza
    public final void a(dyz dyzVar, mzz mzzVar) {
        Optional empty;
        boolean isEmpty = TextUtils.isEmpty(dyzVar.a);
        if (!isEmpty || !this.H) {
            cwj cwjVar = this.c;
            if (!cwjVar.e.c.get()) {
                ((lpe) ((lpe) cwj.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "update", 96, "CaptionsModelsStateMachine.java")).s("canProcessAsrRecognitionEvent(): ASR result reported after ASR was turned off.");
                return;
            }
            cwjVar.i.c();
            if (!TextUtils.isEmpty(dyzVar.a)) {
                cwjVar.j.d();
            }
            cwjVar.g = !dyzVar.b;
            if (!dyzVar.b && cwjVar.f) {
                ((lpe) ((lpe) cwj.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "update", 111, "CaptionsModelsStateMachine.java")).t("Forcing ASR restart (final event observed following the %d minutes timeout)", cwjVar.b.k());
                cwjVar.d(cwjVar.e);
            }
            lph lphVar = a;
            ((lpe) ((lpe) ((lpe) lphVar.f()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", 211, "CaptionsEventFuserImpl.java")).s("onAsrResult(): receive ASR result");
            Optional optional = dyzVar.c;
            optional.isPresent();
            if (((Long) optional.get()).longValue() >= 5000) {
                ((lpe) ((lpe) ((lpe) lphVar.h()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", 216, "CaptionsEventFuserImpl.java")).v("onAsrResult(): ASR latency %d millis exceeded the limit", optional.get());
            }
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", 219, "CaptionsEventFuserImpl.java")).v("onAsrResult(): detected ASR latency of: %d millis", optional.get());
            this.A.isPresent();
            this.q += ((Long) optional.get()).longValue();
            this.p++;
            boolean z = dyzVar.b;
            String str = dyzVar.a;
            if (this.s.isPresent()) {
                try {
                    str = this.s.get().b(str, z);
                } catch (Throwable th) {
                    ((lpe) ((lpe) ((lpe) a.h()).i(th)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", (char) 234, "CaptionsEventFuserImpl.java")).s("onAsrResult(): error while punctuating text");
                }
            } else {
                Instant now = Instant.now();
                if (this.G.isPresent() && this.r.isPresent()) {
                    str = ((csx) this.r.get()).a(str, (String) this.G.get());
                }
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", 239, "CaptionsEventFuserImpl.java")).u("onAsrResult(): Flicker reduce run duration: %s ms", Duration.between(now, Instant.now()).toMillis());
                if (z) {
                    empty = Optional.of(str);
                } else {
                    empty = Optional.empty();
                }
                this.G = empty;
            }
            boolean z2 = false;
            if (this.h.get()) {
                this.g.execute(new cwc(this, str, z, 0));
            } else {
                int i = this.D;
                this.A.isPresent();
                boolean isEmpty2 = TextUtils.isEmpty(str);
                cho h = chu.h();
                if (isEmpty2 || z) {
                    z2 = true;
                }
                h.d(z2);
                h.e(str);
                h.f(i);
                chp b = h.b();
                if (this.x.a(b) == 2) {
                    this.v.a(b);
                    this.E = Optional.empty();
                    if (!isEmpty2 && !z) {
                        this.o += str.length();
                    }
                }
                this.H = !z;
            }
            if (!isEmpty && !z) {
                this.D++;
                ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onAsrResult", 259, "CaptionsEventFuserImpl.java")).s("onAsrResult(): Final recognition event was received");
            }
        }
    }

    @Override // defpackage.cdp
    public final void b(cdn cdnVar) {
    }

    @Override // defpackage.dza
    public final void c(dzj dzjVar) {
        final Locale d;
        if (!this.B.get()) {
            if (!this.c.e.c.get()) {
                ((lpe) ((lpe) cwj.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "update", 124, "CaptionsModelsStateMachine.java")).s("canProcessLangIdRecognitionEvent(): Lang id result reported after ASR was turned off.");
            } else {
                final dzi dziVar = dzjVar.b;
                if (dziVar == dzi.SWITCH_ERROR) {
                    ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onLangIdRecognitionEvent", 288, "CaptionsEventFuserImpl.java")).v("onLangIdRecognitionEvent(): ASR switch failed, resources for locale %s are corrupted.", dzjVar.a);
                    return;
                }
                if (dziVar != dzi.SWITCH_SKIPPED_NO_LP && dziVar != dzi.NO_SWITCH_NOT_DOWNLOADED) {
                    d = dzjVar.a;
                } else {
                    d = clu.d(dzjVar.a, this.u.getResources().getConfiguration().getLocales(), this.b);
                }
                this.z.ifPresent(new Consumer() { // from class: cvz
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        lph lphVar = cwe.a;
                        ((clx) obj).n(Optional.of(d), dziVar);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                if (dziVar == dzi.SWITCH_SUCCEEDED) {
                    l(d, false);
                    return;
                }
                return;
            }
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onLangIdRecognitionEvent", 279, "CaptionsEventFuserImpl.java")).v("onLangIdRecognitionEvent(): got locale %s but was ignored.", dzjVar.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.B.set(true);
        cwj cwjVar = this.c;
        cwjVar.e.g.set(false);
        cwjVar.a();
        this.g.execute(new Runnable() { // from class: cwb
            @Override // java.lang.Runnable
            public final void run() {
                cwe.this.k();
            }
        });
    }

    @Override // defpackage.cef
    public final void d(ceb cebVar) {
        this.v.b(new cug("Error running Sound Recognition", cebVar, cug.a(cebVar.a)));
        this.w.a(cebVar);
    }

    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object, cua] */
    @Override // defpackage.cef
    public final void e(cee ceeVar) {
        boolean z;
        lph lphVar = a;
        ((lpe) ((lpe) ((lpe) lphVar.f()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onSoundRecognitionEvent", 319, "CaptionsEventFuserImpl.java")).s("onSoundRecognitionEvent(): receive sound recognition result");
        if (this.d.isPresent() && !this.I && this.d.get().b(ceeVar)) {
            this.I = true;
            this.v.c(cui.a);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "onSoundRecognitionEvent", 328, "CaptionsEventFuserImpl.java")).s("onSoundRecognitionEvent(): CALL_ANSWERED event is identified and reported");
        }
        cwj cwjVar = this.c;
        if (Collection.EL.stream(ceeVar.a).anyMatch(new Predicate() { // from class: cwf
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                lph lphVar2 = cwj.a;
                if (((ced) obj).a == chz.SPEECH) {
                    return true;
                }
                return false;
            }
        })) {
            cwjVar.c();
            cwjVar.h.d();
            cwjVar.i.c();
            cwjVar.j.b();
            if (cwjVar.j.e()) {
                z = true;
            }
            z = true;
        } else {
            chx chxVar = cwjVar.h;
            if (!chxVar.e()) {
                chxVar.b();
                if (cwjVar.h.e()) {
                    cwjVar.b();
                }
            }
            cwjVar.j.a();
            cwjVar.i.a();
            if (cwjVar.i.a == 0) {
                z = true;
            }
            z = true;
        }
        if (this.b.T() && z) {
            Locale e = clu.e(j());
            String u = ws.u(this.u, e, R.string.captions_non_transcribable_speech_format, ((Locale) this.i.get()).getDisplayLanguage(e));
            cho h = chu.h();
            h.d(true);
            h.e(u);
            h.f(this.D);
            chp b = h.b();
            if (this.x.a(b) == 2) {
                this.v.a(b);
            }
        } else if (z && this.b.ag() && this.y && this.H && !ceeVar.a.isEmpty()) {
            if (t.contains(((ced) ceeVar.a.get(0)).a)) {
                chz chzVar = ((ced) ceeVar.a.get(0)).a;
                chi g = chu.g();
                g.f(chzVar);
                g.c(j());
                chj b2 = g.b();
                if (this.x.a(b2) == 2) {
                    this.v.a(b2);
                    if (this.E.isEmpty() || !chzVar.equals(this.E.get())) {
                        this.E = Optional.of(chzVar);
                        this.n++;
                        return;
                    }
                    return;
                }
                this.F.isPresent();
            }
        }
    }

    @Override // defpackage.cef
    public final boolean f() {
        return this.d.isPresent();
    }

    @Override // defpackage.cuf
    public final lgq g() {
        return lgq.j(this.m);
    }

    @Override // defpackage.cuf
    public final lgq h() {
        return lgq.j(this.C);
    }

    @Override // defpackage.cuf
    public final void i(Locale locale) {
        l(locale, true);
    }

    public final Locale j() {
        AtomicReference atomicReference;
        if (this.h.get()) {
            atomicReference = this.j;
        } else {
            atomicReference = this.i;
        }
        return (Locale) atomicReference.get();
    }

    public final void k() {
        if (this.h.getAndSet(false)) {
            this.f.ifPresent(new cwa(0));
        }
        cun cunVar = new cun((Locale) this.i.get(), (Locale) this.j.get(), this.h.get(), Instant.now().toEpochMilli());
        if (!this.C.isEmpty() && cunVar.a((cun) hgz.v(this.C))) {
            return;
        }
        this.C.add(cunVar);
    }

    @Override // defpackage.dza
    public final void b(dzl dzlVar) {
        this.v.b(new cug("Error running ASR", dzlVar, cug.b(dzlVar.a)));
        this.w.a(dzlVar);
    }

    @Override // defpackage.cdp
    public final void aU(cdo cdoVar, mzz mzzVar) {
    }
}
