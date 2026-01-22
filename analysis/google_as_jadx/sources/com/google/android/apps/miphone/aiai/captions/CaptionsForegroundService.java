package com.google.android.apps.miphone.aiai.captions;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.IBinder;
import android.provider.Settings;
import android.view.accessibility.CaptioningManager;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import com.google.android.as.R;
import j$.time.Instant;
import j$.util.DesugarArrays;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsForegroundService extends ccp implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final lph a = flc.a;
    public Context b;
    public dhw c;
    public crk d;
    public cfb e;
    public dca f;
    public cic g;
    public cot h;
    public cha i;
    public Optional j;
    public cji k;
    public Optional l;
    public cpc m;
    public mar n;
    public eqg o;
    public cxn p;
    public cxm q;
    public CaptioningManager r;
    public CaptioningManager.CaptioningChangeListener s;
    public BroadcastReceiver t;
    public icw w;
    public fhq x;
    public pac z;
    public final pac y = new pac(this, null);
    public final chv u = chv.AUDIO_SOURCE_MEDIA;
    public final Optional v = Optional.empty();
    private Optional A = Optional.empty();

    public final synchronized Optional a() {
        if (this.A.isEmpty()) {
            this.A = this.j.map(new Function() { // from class: cbx
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.Executor, java.lang.Object] */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    csx csxVar = (csx) obj;
                    aaz J = CaptionsForegroundService.this.J();
                    okh U = ogy.U(ogl.M(new omf(), new ole(csxVar.b)));
                    J.a(new cpz(U, J));
                    return new cqi((Context) csxVar.a, J, U);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        }
        return this.A;
    }

    public final void d() {
        cxn cxnVar = this.p;
        ((lpe) ((lpe) cxv.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "unbindSelf", 64, "SessionServiceBinderImpl.java")).s("SessionServiceBinder::unbindSelf(). Unbinding...");
        cxv cxvVar = (cxv) cxnVar;
        cxvVar.c.execute(new cxr(cxvVar, 2));
    }

    @Override // android.app.Service
    protected final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("CAPTIONS SERVICE (dumpsys service com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService)");
        printWriter.print("  Active Audio Source: ");
        printWriter.println(this.u.name());
    }

    public final void e(CaptioningManager captioningManager) {
        if (!captioningManager.isEnabled()) {
            int i = us.a;
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "updateInitialCaptioningSettings", 384, "CaptionsForegroundService.java")).s("setupCaptioningManager(): User disabled captions in Settings -> Accessibility -> Captions preference, unsetting custom style");
            this.c.b(null);
            this.c.e(null);
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "updateInitialCaptioningSettings", 378, "CaptionsForegroundService.java")).s("setupCaptioningManager(): Captioning manager enabled, or running in backward-compatible mode. Setting custom caption style");
        this.c.b(captioningManager.getUserStyle());
        this.c.e(Float.valueOf(captioningManager.getFontScale()));
    }

    public final void f(final boolean z, final boolean z2, final Runnable runnable) {
        this.i.a((man) a().map(new Function() { // from class: cby
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cpn cpnVar;
                cps cpsVar;
                cpq cpqVar = (cpq) obj;
                cpm cpmVar = new cpm((byte[]) null);
                boolean z3 = z;
                if (z3) {
                    cpnVar = cpn.CHOSE_CAPTION_CALL;
                } else {
                    cpnVar = cpn.CHOSE_DO_NOT_CAPTION_CALL;
                }
                boolean z4 = z2;
                CaptionsForegroundService captionsForegroundService = CaptionsForegroundService.this;
                cpmVar.b(cpnVar);
                cpmVar.c(captionsForegroundService.v);
                cpmVar.d(Instant.now().toEpochMilli());
                man d = cpqVar.d(cpmVar.a());
                if (z4) {
                    man[] manVarArr = new man[2];
                    manVarArr[0] = d;
                    if (z3) {
                        cpsVar = cps.ALWAYS_ENABLE;
                    } else {
                        cpsVar = cps.DISABLED;
                    }
                    manVarArr[1] = cpqVar.c(cpsVar);
                    return mgb.F(manVarArr);
                }
                return d;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(mgb.H(new IllegalStateException("Trying to update call captions state in preferences but updater optional was unexpectedly empty"))), "CaptionsForegroundService::updateMultiprocessPrefsForDialogChoice()", new Consumer() { // from class: cbz
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                if (r2 != 0) {
                    lph lphVar = CaptionsForegroundService.a;
                    lph lphVar2 = dwy.a;
                    dvx.a.execute(runnable);
                    return;
                }
                Throwable th = (Throwable) obj;
                lph lphVar3 = CaptionsForegroundService.a;
                lph lphVar4 = dwy.a;
                dvx.a.execute(runnable);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                if (r2 != 0) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new Consumer() { // from class: cbz
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                if (r2 != 0) {
                    lph lphVar = CaptionsForegroundService.a;
                    lph lphVar2 = dwy.a;
                    dvx.a.execute(runnable);
                    return;
                }
                Throwable th = (Throwable) obj;
                lph lphVar3 = CaptionsForegroundService.a;
                lph lphVar4 = dwy.a;
                dvx.a.execute(runnable);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                if (r2 != 0) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.abe, android.app.Service
    public final IBinder onBind(Intent intent) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "onBind", 253, "CaptionsForegroundService.java")).s("CaptionsForegroundService::onBind(). Service is being bound.");
        super.onBind(intent);
        if (this.k.ah()) {
            Map.EL.forEach(chw.d, new BiConsumer() { // from class: cce
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    final String str = (String) obj;
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    final CaptionsForegroundService captionsForegroundService = CaptionsForegroundService.this;
                    captionsForegroundService.i.a((man) captionsForegroundService.a().map(new ccb(str, booleanValue, 1)).orElse(mgb.H(new IllegalStateException("Trying to get the user settings in preferences but updater optional was unexpectedly empty"))), "CaptionsForegroundService::internalGetBooleanFutureAndUpdatePrefs()", new Consumer() { // from class: cca
                        @Override // java.util.function.Consumer
                        public final void accept(final Object obj3) {
                            final CaptionsForegroundService captionsForegroundService2 = CaptionsForegroundService.this;
                            final String str2 = str;
                            captionsForegroundService2.n.execute(new Runnable() { // from class: ccf
                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    char c;
                                    Object obj4 = obj3;
                                    if (obj4 == null) {
                                        return;
                                    }
                                    String str3 = str2;
                                    CaptionsForegroundService captionsForegroundService3 = CaptionsForegroundService.this;
                                    switch (str3.hashCode()) {
                                        case -1256836370:
                                            if (str3.equals("captions_settings_emotion_intensity_switch_key")) {
                                                c = 4;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 333064949:
                                            if (str3.equals("captions_settings_profanity_switch_key")) {
                                                c = 0;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 511204788:
                                            if (str3.equals("captions_settings_background_transparency_switch_key")) {
                                                c = 5;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 993005178:
                                            if (str3.equals("captions_settings_sound_labels_switch_key")) {
                                                c = 1;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1767493512:
                                            if (str3.equals("captions_settings_ec_effects_switch_key")) {
                                                c = 3;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1981727633:
                                            if (str3.equals("captions_settings_lang_id_switch_key")) {
                                                c = 2;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        default:
                                            c = 65535;
                                            break;
                                    }
                                    if (c != 0) {
                                        if (c != 1) {
                                            if (c != 2) {
                                                if (c != 3) {
                                                    if (c != 4) {
                                                        if (c != 5) {
                                                            ((lpe) ((lpe) CaptionsForegroundService.a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "updateCaptionsProcessPrefsIfNeeded", 546, "CaptionsForegroundService.java")).v("Unknown settings preference key: %s", str3);
                                                            return;
                                                        } else {
                                                            captionsForegroundService3.m.p(((Boolean) obj4).booleanValue());
                                                            return;
                                                        }
                                                    }
                                                    captionsForegroundService3.m.v(((Boolean) obj4).booleanValue());
                                                    return;
                                                }
                                                captionsForegroundService3.m.u(((Boolean) obj4).booleanValue());
                                                return;
                                            }
                                            captionsForegroundService3.m.s(((Boolean) obj4).booleanValue());
                                            return;
                                        }
                                        captionsForegroundService3.m.w(((Boolean) obj4).booleanValue());
                                        return;
                                    }
                                    captionsForegroundService3.m.r(((Boolean) obj4).booleanValue());
                                }
                            });
                            ((lpe) ((lpe) CaptionsForegroundService.a.e()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "internalGetBooleanFutureAndUpdateCaptionsProcessPrefs", 496, "CaptionsForegroundService.java")).s("Get Boolean future and update the captions process prefs to success.");
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    }, new ccc(1));
                }

                public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                    return BiConsumer$CC.$default$andThen(this, biConsumer);
                }
            });
        }
        String[] packagesForUid = ((cxv) this.p).f.getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid != null && DesugarArrays.stream(packagesForUid).anyMatch(new Predicate() { // from class: cxu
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
                lph lphVar2 = cxv.a;
                return ((String) obj).equals("com.google.android.as");
            }
        })) {
            return this.p;
        }
        ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "onBind", 261, "CaptionsForegroundService.java")).s("CaptionsForegroundService::onBind(). The client is not allowed to bind!");
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(final Configuration configuration) {
        eqg eqgVar = this.o;
        eqgVar.a("CaptionsForegroundService", "onConfigurationChanged");
        eqgVar.h(new Runnable() { // from class: ccd
            @Override // java.lang.Runnable
            public final void run() {
                CaptionsForegroundService.this.c.d(configuration);
            }
        });
    }

    @Override // defpackage.ccp, defpackage.abe, android.app.Service
    public final void onCreate() {
        super.onCreate();
        eqg eqgVar = this.o;
        eqgVar.a("CaptionsForegroundService", "onCreate");
        eqgVar.h(new Runnable() { // from class: ccg
            /* JADX WARN: Type inference failed for: r1v23, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v26, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v15, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v17, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v19, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v21, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v23, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v25, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v27, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v32, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v39, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v41, types: [obt, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v43, types: [obt, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                ((lpe) ((lpe) CaptionsForegroundService.a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "onCreate", 195, "CaptionsForegroundService.java")).s("onCreate(): Creating CaptionsForegroundService...");
                final CaptionsForegroundService captionsForegroundService = CaptionsForegroundService.this;
                Context context = captionsForegroundService.b;
                if (context != null && Settings.canDrawOverlays(context)) {
                    int i = us.a;
                    ((NotificationManager) captionsForegroundService.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("Captions", captionsForegroundService.getString(R.string.captions_live_caption_name), 2));
                    Intent intent = new Intent("com.android.settings.action.live_caption_from_notification").setPackage("com.google.android.as");
                    intent.setFlags(268468224);
                    PendingIntent a2 = jkf.a(captionsForegroundService, 7348, intent, 67108864);
                    Intent intent2 = new Intent("com.google.android.apps.miphone.aiai.captions.CLOSE_CAPTIONS").setPackage("com.google.android.as");
                    intent2.setClassName(captionsForegroundService, "com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver.CaptionsNotificationBroadcastReceiver");
                    PendingIntent broadcast = PendingIntent.getBroadcast(captionsForegroundService, 8791, jkf.b(intent2, 67108864), 67108864);
                    String string = captionsForegroundService.getString(R.string.captions_notification_text);
                    captionsForegroundService.startForeground(558, new Notification.Builder(captionsForegroundService, "Captions").setContentTitle(captionsForegroundService.getString(R.string.captions_notification_header_text)).setContentText(string).setSmallIcon(R.drawable.ic_volume_odi_captions).setStyle(new Notification.BigTextStyle().bigText(string)).setContentIntent(a2).addAction(new Notification.Action.Builder(Icon.createWithResource(captionsForegroundService, (int) R.drawable.quantum_gm_ic_close_black_24), captionsForegroundService.getString(R.string.captions_notification_close_action), broadcast).build()).addAction(new Notification.Action.Builder(Icon.createWithResource(captionsForegroundService, (int) R.drawable.quantum_gm_ic_info_black_24), captionsForegroundService.getString(R.string.captions_learn_more_button), a2).build()).build(), 1073741824);
                    captionsForegroundService.z = new pac(captionsForegroundService);
                    icw icwVar = captionsForegroundService.w;
                    pac pacVar = captionsForegroundService.z;
                    Supplier supplier = new Supplier() { // from class: cch
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return CaptionsForegroundService.this.a();
                        }
                    };
                    pacVar.getClass();
                    dhw dhwVar = (dhw) icwVar.f.a();
                    dhwVar.getClass();
                    cji cjiVar = (cji) icwVar.k.a();
                    cjiVar.getClass();
                    cuj cujVar = (cuj) icwVar.j.a();
                    cujVar.getClass();
                    Optional optional = (Optional) icwVar.e.a();
                    optional.getClass();
                    crk crkVar = (crk) icwVar.i.a();
                    crkVar.getClass();
                    cha chaVar = (cha) icwVar.h.a();
                    chaVar.getClass();
                    cnt cntVar = (cnt) icwVar.g.a();
                    cntVar.getClass();
                    Set set = (Set) ((nee) icwVar.a).a;
                    ((lxu) icwVar.d.a()).getClass();
                    cpc cpcVar = (cpc) icwVar.c.a();
                    cpcVar.getClass();
                    captionsForegroundService.q = new cyh(pacVar, supplier, dhwVar, cjiVar, cujVar, optional, crkVar, chaVar, cntVar, set, (Optional) ((nee) icwVar.b).a, cpcVar);
                    fhq fhqVar = captionsForegroundService.x;
                    cxm cxmVar = captionsForegroundService.q;
                    cxmVar.getClass();
                    dca dcaVar = (dca) fhqVar.d.a();
                    dcaVar.getClass();
                    dhw dhwVar2 = (dhw) fhqVar.a.a();
                    dhwVar2.getClass();
                    Context context2 = (Context) fhqVar.b.a();
                    context2.getClass();
                    cpc cpcVar2 = (cpc) fhqVar.c.a();
                    cpcVar2.getClass();
                    captionsForegroundService.p = new cxv(cxmVar, dcaVar, dhwVar2, context2, cpcVar2);
                    captionsForegroundService.h.m(captionsForegroundService.y);
                    CaptioningManager captioningManager = (CaptioningManager) captionsForegroundService.getSystemService(CaptioningManager.class);
                    if (captioningManager == null) {
                        ((lpe) ((lpe) CaptionsForegroundService.a.g()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "setupCaptioningManager", 342, "CaptionsForegroundService.java")).s("setupCaptioningManager(): Could not get CaptioningManager");
                        captionsForegroundService.d();
                    } else {
                        captionsForegroundService.e(captioningManager);
                        captionsForegroundService.s = new cci(captionsForegroundService, captioningManager);
                        captioningManager.addCaptioningChangeListener(captionsForegroundService.s);
                        captionsForegroundService.r = captioningManager;
                    }
                    captionsForegroundService.t = new ccl(captionsForegroundService);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS");
                    intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING");
                    intentFilter.addAction("com.google.android.apps.miphone.aiai.captions.DISMISS_CALL_CONFIRMATION");
                    adg.a(captionsForegroundService).c(captionsForegroundService.t, intentFilter);
                    if (captionsForegroundService.k.ah()) {
                        captionsForegroundService.m.n(captionsForegroundService);
                    }
                    captionsForegroundService.f.d(new pac(captionsForegroundService));
                    captionsForegroundService.l.ifPresent(new ccc(3));
                    return;
                }
                if (captionsForegroundService.b != null) {
                    captionsForegroundService.g.h();
                }
                ((lpe) ((lpe) CaptionsForegroundService.a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "onCreate", 201, "CaptionsForegroundService.java")).s("onCreate(): Can't start CaptionsForegroundService");
                captionsForegroundService.d();
            }
        });
    }

    @Override // defpackage.abe, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        eqg eqgVar = this.o;
        eqgVar.a("CaptionsForegroundService", "onDestroy");
        eqgVar.h(new cck(this, 1));
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (chw.d.containsKey(str)) {
            boolean z = sharedPreferences.getBoolean(str, ((Boolean) chw.d.get(str)).booleanValue());
            this.i.a((man) a().map(new ccb(str, z, 0)).orElse(mgb.H(new IllegalStateException("Trying to set the user settings in preferences but updater optional was unexpectedly empty"))), "CaptionsForegroundService::internalSetBooleanFuture()", new ccc(0), new ccc(2));
        }
    }
}
