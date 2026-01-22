package defpackage;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.UserManager;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ddf  reason: default package */
/* loaded from: classes.dex */
public final class ddf implements dcw {
    public static final lph a = flc.a;
    static final lhz b = new lmy("us.zoom.videomeetings");
    public final Context c;
    public final cfb d;
    public final cpd e;
    public final ekz f;
    public final dct g;
    public final cji h;
    public final cic i;
    public final cot j;
    public final cnt k;
    public final maq n;
    final ddi o;
    private final PowerManager q;
    private final KeyguardManager r;
    private final UserManager s;
    private final Optional w;
    private final Optional x;
    private final Optional y;
    private boolean p = false;
    public boolean l = false;
    public boolean m = false;
    private Instant t = Instant.EPOCH;
    private final BroadcastReceiver u = new ddb(this);
    private final BroadcastReceiver v = new ddc(this);

    public ddf(Context context, cfb cfbVar, cpd cpdVar, ekz ekzVar, cji cjiVar, dct dctVar, cic cicVar, cot cotVar, cnt cntVar, ddi ddiVar, maq maqVar, Optional optional, Optional optional2, Optional optional3) {
        this.c = context;
        this.d = cfbVar;
        this.e = cpdVar;
        this.f = ekzVar;
        this.h = cjiVar;
        this.g = dctVar;
        this.q = (PowerManager) context.getSystemService(PowerManager.class);
        this.r = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        this.s = (UserManager) context.getSystemService(UserManager.class);
        this.i = cicVar;
        this.j = cotVar;
        this.k = cntVar;
        this.o = ddiVar;
        this.n = maqVar;
        this.w = optional;
        this.x = optional2;
        this.y = optional3;
    }

    private final void j() {
        this.e.A();
    }

    private final boolean k(boolean z) {
        PowerManager powerManager = this.q;
        if (powerManager != null && powerManager.isInteractive()) {
            if (!this.r.isKeyguardLocked() || z) {
                Intent registerReceiver = this.c.registerReceiver(null, new IntentFilter("android.intent.action.DOCK_EVENT"));
                if (registerReceiver == null || registerReceiver.getIntExtra("android.intent.extra.DOCK_STATE", -1) != 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private final boolean l() {
        if (((cpp) this.f.d()).f == cps.DISABLED) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dcw
    public final synchronized void a(boolean z) {
        chv chvVar;
        boolean z2;
        if (!this.p) {
            if (!this.s.isUserForeground()) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "start", 213, "CaptionsTriggerImpl.java")).s("start(): not a foreground User");
                return;
            }
            this.m = z;
            this.t = Instant.now();
            this.d.g(new dde(this));
            if (!this.d.h()) {
                this.m = false;
            }
            cfd a2 = this.d.a();
            if (a2 != null) {
                chvVar = a2.b;
            } else {
                chvVar = null;
            }
            if (z) {
                z2 = i(chvVar, false);
            } else {
                z2 = false;
            }
            if (!h(a2)) {
                if (z2) {
                    j();
                    if (f()) {
                        e();
                    } else {
                        this.l = true;
                    }
                } else if (z && this.e.y() && f()) {
                    this.e.j();
                    this.g.d();
                }
            }
            this.c.registerReceiver(this.v, new IntentFilter("android.intent.action.DOCK_EVENT"));
            this.c.registerReceiver(this.u, new IntentFilter("android.intent.action.USER_PRESENT"));
            Object orElse = this.y.map(new Function() { // from class: dcz
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((dgf) obj).b());
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(false);
            this.y.isPresent();
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "start", 267, "CaptionsTriggerImpl.java")).H("CaptionsTriggerImpl::start(): Started. TTS models fetched: %s. Fetcher present: %s", orElse, true);
            this.p = true;
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "start", 208, "CaptionsTriggerImpl.java")).s("start(): CaptionsTriggerImpl is already in started state");
    }

    @Override // defpackage.dcw
    public final synchronized void b() {
        if (!this.p) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "stop", 445, "CaptionsTriggerImpl.java")).s("stop(): stop is called but CaptionsTriggerImpl already stopped");
            return;
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "stop", 448, "CaptionsTriggerImpl.java")).s("stop(): Stopping listening to audio events");
        this.d.f();
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "stop", 450, "CaptionsTriggerImpl.java")).s("stop(): Stopping CaptionsForegroundService if running");
        this.o.b();
        this.c.unregisterReceiver(this.u);
        this.c.unregisterReceiver(this.v);
        this.p = false;
    }

    public final cpn c(cpo cpoVar, Optional optional) {
        if (cpoVar.b == cpn.NO_RECENT_CHOICE) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 278, "CaptionsTriggerImpl.java")).s("recentRelevantConfirmationDialogChoiceType(): No info about last confirmation dialog choice");
            return cpn.NO_RECENT_CHOICE;
        } else if (!optional.isEmpty() && b.contains(optional.get())) {
            Instant ofEpochMilli = Instant.ofEpochMilli(cpoVar.d);
            if (!this.t.isAfter(ofEpochMilli)) {
                Instant minusSeconds = Instant.now().minusSeconds(60L);
                if (!minusSeconds.isAfter(ofEpochMilli)) {
                    if (!optional.equals(cpoVar.c)) {
                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 313, "CaptionsTriggerImpl.java")).G("recentRelevantConfirmationDialogChoiceType(): Current package (%s) differs from last one (%s)", optional, cpoVar.c);
                        return cpn.NO_RECENT_CHOICE;
                    }
                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 321, "CaptionsTriggerImpl.java")).v("recentRelevantConfirmationDialogChoiceType(): Found a recent relevant confirmation dialog choice type (%s)", cpoVar.b);
                    return cpoVar.b;
                }
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 305, "CaptionsTriggerImpl.java")).G("recentRelevantConfirmationDialogChoiceType(): Last choice (%s) isn't recent (cutoff=%s), ignoring", ofEpochMilli, minusSeconds);
                return cpn.NO_RECENT_CHOICE;
            }
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 296, "CaptionsTriggerImpl.java")).G("recentRelevantConfirmationDialogChoiceType(): Captions restarted (%s) after last choice was made (%s), ignoring", this.t, ofEpochMilli);
            return cpn.NO_RECENT_CHOICE;
        } else {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "recentRelevantConfirmationDialogChoiceType", 286, "CaptionsTriggerImpl.java")).v("recentRelevantConfirmationDialogChoiceType(): Current package (%s) not part of confirmation dialog remembered packages.", optional);
            return cpn.NO_RECENT_CHOICE;
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r2v29, types: [dgf, java.lang.Object] */
    public final void d(boolean z, boolean z2, final cfd cfdVar) {
        Locale g;
        boolean z3;
        boolean z4;
        final Intent intent = new Intent();
        intent.setClassName(this.c, "com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService");
        intent.putExtra("extra_show_onboarding", z);
        if (chv.a(cfdVar.b) && this.h.J()) {
            cpp cppVar = (cpp) this.f.d();
            intent.putExtra("extra_did_use_call_captions", cppVar.i);
            Optional optional = cfdVar.d;
            if (cppVar.f == cps.ALWAYS_ENABLE) {
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "shouldSkipCallConfirmation", 701, "CaptionsTriggerImpl.java")).s("CaptionsTriggerImpl::shouldSkipCallConfirmation(): User chose always enable, returning true");
            } else if (c(cppVar.j, optional) == cpn.CHOSE_CAPTION_CALL) {
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "shouldSkipCallConfirmation", 710, "CaptionsTriggerImpl.java")).s("CaptionsTriggerImpl::shouldSkipCallConfirmation(): User recently chose caption call for this package, returning true");
            } else {
                if (!cppVar.i) {
                    ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "shouldSkipCallConfirmation", 718, "CaptionsTriggerImpl.java")).s("CaptionsTriggerImpl::shouldSkipCallConfirmation(): User didn't use call captions before, returning false");
                    z3 = false;
                } else {
                    ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "shouldSkipCallConfirmation", 725, "CaptionsTriggerImpl.java")).v("CaptionsTriggerImpl::shouldSkipCallConfirmation(): invokedByUser=%s", Boolean.valueOf(z2));
                    z3 = z2;
                }
                intent.putExtra("extra_skip_call_confirmation", z3);
                z4 = cppVar.g;
                Optional optional2 = cppVar.h;
                if (z4 && !this.h.S()) {
                    this.x.ifPresent(new Consumer() { // from class: dcx
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((clv) obj).j();
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                this.y.isPresent();
                boolean b2 = this.y.get().b() & z4;
                Optional of = Optional.of(dgm.CUSTOM_ENGINE_VOICE);
                intent.putExtra("extra_enable_typing_for_calls", b2);
                of.ifPresent(new Consumer() { // from class: dcy
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            lph lphVar = ddf.a;
                            intent.putExtra("extra_preferred_tts_voice", ((dgm) obj).name());
                            return;
                        }
                        lph lphVar2 = ddf.a;
                        intent.putExtra("extra_biasing_context", (String) ((cgl) obj).a());
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            z3 = true;
            intent.putExtra("extra_skip_call_confirmation", z3);
            z4 = cppVar.g;
            Optional optional22 = cppVar.h;
            if (z4) {
                this.x.ifPresent(new Consumer() { // from class: dcx
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((clv) obj).j();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            this.y.isPresent();
            boolean b22 = this.y.get().b() & z4;
            Optional of2 = Optional.of(dgm.CUSTOM_ENGINE_VOICE);
            intent.putExtra("extra_enable_typing_for_calls", b22);
            of2.ifPresent(new Consumer() { // from class: dcy
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    if (r2 != 0) {
                        lph lphVar = ddf.a;
                        intent.putExtra("extra_preferred_tts_voice", ((dgm) obj).name());
                        return;
                    }
                    lph lphVar2 = ddf.a;
                    intent.putExtra("extra_biasing_context", (String) ((cgl) obj).a());
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    if (r2 != 0) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (this.h.K()) {
            this.w.ifPresent(new Consumer() { // from class: dcy
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    if (r2 != 0) {
                        lph lphVar = ddf.a;
                        intent.putExtra("extra_preferred_tts_voice", ((dgm) obj).name());
                        return;
                    }
                    lph lphVar2 = ddf.a;
                    intent.putExtra("extra_biasing_context", (String) ((cgl) obj).a());
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    if (r2 != 0) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (this.h.T()) {
            this.x.isPresent();
            if (this.h.S()) {
                g = this.x.get().h();
            } else {
                g = this.x.get().g();
            }
            intent.putExtra("extra_active_language", g.toLanguageTag());
        }
        final ddi ddiVar = this.o;
        final boolean booleanExtra = intent.getBooleanExtra("extra_skip_call_confirmation", false);
        final boolean booleanExtra2 = intent.getBooleanExtra("extra_did_use_call_captions", false);
        final boolean booleanExtra3 = intent.getBooleanExtra("extra_show_onboarding", false);
        final boolean booleanExtra4 = intent.getBooleanExtra("extra_enable_typing_for_calls", false);
        final String stringExtra = intent.getStringExtra("extra_preferred_tts_voice");
        final String stringExtra2 = intent.getStringExtra("extra_active_language");
        final String ax = hgz.ax(intent.getStringExtra("extra_biasing_context"));
        ddiVar.c.execute(new Runnable() { // from class: ddg
            /* JADX WARN: Type inference failed for: r1v16, types: [obt, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                Parcelable.Creator creator = cxl.CREATOR;
                cxk cxkVar = new cxk();
                cfd cfdVar2 = cfdVar;
                cxkVar.a = cfdVar2.a;
                cxkVar.b = cfdVar2.b;
                cxkVar.d = cfdVar2.c;
                cxkVar.b((String) cfdVar2.d.orElse(null));
                cxkVar.g = booleanExtra2;
                cxkVar.f = booleanExtra;
                cxkVar.h = booleanExtra3;
                cxkVar.i = booleanExtra4;
                cxkVar.j = ax;
                cxkVar.c(stringExtra);
                cxkVar.a(stringExtra2);
                cxl cxlVar = new cxl(cxkVar);
                ddi ddiVar2 = ddi.this;
                ddiVar2.e = cxlVar;
                if (ddiVar2.d == null) {
                    Intent intent2 = intent;
                    bdy bdyVar = ddiVar2.f;
                    pac pacVar = new pac(ddiVar2);
                    ExecutorService executorService = ddiVar2.b;
                    executorService.getClass();
                    Context context = (Context) bdyVar.a.a();
                    context.getClass();
                    ddiVar2.d = new cyc(intent2, pacVar, executorService, context);
                }
                cxo cxoVar = ddiVar2.d;
                final cxl cxlVar2 = ddiVar2.e;
                hgz.at(cxlVar2);
                cxl cxlVar3 = ddiVar2.e;
                hgz.at(cxlVar3);
                final cxe cxeVar = new cxe(ddiVar2, cxlVar3.e);
                ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "postStartSession", 69, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::postStartSession()");
                cyc cycVar = (cyc) cxoVar;
                cycVar.f.a(cycVar.a(new cia() { // from class: cxx
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.cia
                    public final void a(Object obj) {
                        lph lphVar = cyc.a;
                        obj.g(cxl.this, cxeVar);
                    }
                }), "SessionServiceBinding::postStartSession()", null, cycVar.g);
            }
        });
        this.m = false;
    }

    public final void e() {
        Intent intent = new Intent();
        intent.setClassName(this.c, "com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService");
        this.c.startForegroundService(intent);
    }

    public final boolean f() {
        return k(false);
    }

    public final boolean g() {
        if (this.c.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        return false;
    }

    public final boolean h(cfd cfdVar) {
        boolean z;
        if (cfdVar == null || !this.d.h()) {
            return false;
        }
        chv chvVar = cfdVar.b;
        if (chvVar != chv.AUDIO_SOURCE_VOICE_CALL && chvVar != chv.AUDIO_SOURCE_VOIP_CALL) {
            z = false;
        } else {
            z = true;
        }
        if (!k(z)) {
            return false;
        }
        if (chv.a(cfdVar.b) && l()) {
            return false;
        }
        return true;
    }

    public final boolean i(chv chvVar, boolean z) {
        if (this.e.t()) {
            if (chvVar == null || !chv.a(chvVar) || (chv.a(chvVar) && l())) {
                if (z) {
                    j();
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
