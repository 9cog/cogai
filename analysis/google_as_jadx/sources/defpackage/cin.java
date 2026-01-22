package defpackage;

import android.content.ComponentName;
import android.content.Context;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cin  reason: default package */
/* loaded from: classes.dex */
public final class cin implements cic {
    public static final lph a = flc.a;
    public final cit b;
    public final cit c;
    public final Context d;
    public final cot e;
    private final ciw f;
    private final cnt g;
    private final maq h;
    private final Optional i;

    public cin(Context context, cji cjiVar, cnt cntVar, crk crkVar, cot cotVar, cly clyVar, Optional optional, maq maqVar) {
        this.d = context;
        this.h = maqVar;
        cja cjaVar = new cja(crkVar, clyVar);
        cjg cjgVar = new cjg(context, cje.PRIVILEGED_PERMISSIONS);
        cjb cjbVar = new cjb(context, cjiVar);
        civ civVar = new civ(new civ(new civ(new cij(), cjgVar), cjbVar), new cii(cjiVar));
        this.f = civVar;
        ciq ciqVar = new ciq(new cis(new ciu(civVar), new cjg(context, cje.USER_LEVEL_PERMISSIONS), maqVar), cjaVar, maqVar);
        this.b = ciqVar;
        this.c = new cis(ciqVar, new cik(cjiVar), maqVar);
        this.g = cntVar;
        this.e = cotVar;
        this.i = optional;
    }

    private final void m(ciw ciwVar, ComponentName componentName) {
        k(ciwVar.a(), componentName, false);
    }

    @Override // defpackage.cic
    public final void a() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl", "updateBasicComponents", 218, "ComponentsManagerImpl.java")).s("updateBasicComponents::updateBasicComponents()");
        m(this.f, new ComponentName(this.d, "com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity"));
        m(this.f, new ComponentName(this.d, "com.google.android.apps.miphone.aiai.captions.CaptionsSettingsActivity"));
        m(this.f, new ComponentName(this.d, "com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService"));
    }

    @Override // defpackage.cic
    public final void b() {
        mgb.Q(j(), new cim(0), lzj.a);
    }

    @Override // defpackage.cic
    public final boolean c() {
        return cio.d(this.d, "com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService");
    }

    @Override // defpackage.cic
    public final boolean d() {
        return cio.d(this.d, "com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity");
    }

    @Override // defpackage.cic
    public final boolean e() {
        return this.e.f();
    }

    @Override // defpackage.cic
    public final man f(final int i) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl", "updateAsync", 162, "ComponentsManagerImpl.java")).s("ComponentsManagerImpl::update()");
        a();
        return lys.h(lys.h(lys.h(lys.h(lys.h(maf.q(i(this.b, new ComponentName(this.d, "com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService"), true)), new lzc(this) { // from class: cie
            public final /* synthetic */ cin a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i2 = r2;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            Void r4 = (Void) obj;
                            cin cinVar = this.a;
                            return cinVar.i(cinVar.b, new ComponentName(cinVar.d, "com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService"), false);
                        }
                        Void r42 = (Void) obj;
                        cin cinVar2 = this.a;
                        return cinVar2.i(cinVar2.b, new ComponentName(cinVar2.d, "com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver.CaptionsNotificationBroadcastReceiver"), false);
                    }
                    Void r43 = (Void) obj;
                    return this.a.j();
                }
                Void r44 = (Void) obj;
                cin cinVar3 = this.a;
                return cinVar3.i(cinVar3.b, new ComponentName(cinVar3.d, "com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService"), false);
            }
        }, this.h), new lzc(this) { // from class: cie
            public final /* synthetic */ cin a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i2 = r2;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            Void r4 = (Void) obj;
                            cin cinVar = this.a;
                            return cinVar.i(cinVar.b, new ComponentName(cinVar.d, "com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService"), false);
                        }
                        Void r42 = (Void) obj;
                        cin cinVar2 = this.a;
                        return cinVar2.i(cinVar2.b, new ComponentName(cinVar2.d, "com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver.CaptionsNotificationBroadcastReceiver"), false);
                    }
                    Void r43 = (Void) obj;
                    return this.a.j();
                }
                Void r44 = (Void) obj;
                cin cinVar3 = this.a;
                return cinVar3.i(cinVar3.b, new ComponentName(cinVar3.d, "com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService"), false);
            }
        }, this.h), new lzc(this) { // from class: cie
            public final /* synthetic */ cin a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i2 = r2;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            Void r4 = (Void) obj;
                            cin cinVar = this.a;
                            return cinVar.i(cinVar.b, new ComponentName(cinVar.d, "com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService"), false);
                        }
                        Void r42 = (Void) obj;
                        cin cinVar2 = this.a;
                        return cinVar2.i(cinVar2.b, new ComponentName(cinVar2.d, "com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver.CaptionsNotificationBroadcastReceiver"), false);
                    }
                    Void r43 = (Void) obj;
                    return this.a.j();
                }
                Void r44 = (Void) obj;
                cin cinVar3 = this.a;
                return cinVar3.i(cinVar3.b, new ComponentName(cinVar3.d, "com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService"), false);
            }
        }, this.h), new lzc(this) { // from class: cie
            public final /* synthetic */ cin a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i2 = r2;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            Void r4 = (Void) obj;
                            cin cinVar = this.a;
                            return cinVar.i(cinVar.b, new ComponentName(cinVar.d, "com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService"), false);
                        }
                        Void r42 = (Void) obj;
                        cin cinVar2 = this.a;
                        return cinVar2.i(cinVar2.b, new ComponentName(cinVar2.d, "com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver.CaptionsNotificationBroadcastReceiver"), false);
                    }
                    Void r43 = (Void) obj;
                    return this.a.j();
                }
                Void r44 = (Void) obj;
                cin cinVar3 = this.a;
                return cinVar3.i(cinVar3.b, new ComponentName(cinVar3.d, "com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService"), false);
            }
        }, this.h), new lzc() { // from class: cif
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r1 = (Void) obj;
                return cin.this.l(i);
            }
        }, this.h);
    }

    @Override // defpackage.cic
    public final void g(int i) {
        mgb.Q(l(i), new cil(), this.h);
    }

    @Override // defpackage.cic
    public final void h() {
        mgb.Q(f(2), new cim(1), lzj.a);
    }

    public final man i(cit citVar, final ComponentName componentName, final boolean z) {
        return lys.g(citVar.a(), new kza() { // from class: cid
            @Override // defpackage.kza
            public final Object a(Object obj) {
                cin.this.k((cix) obj, componentName, z);
                return null;
            }
        }, this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man j() {
        man q = maf.q(mai.a);
        this.i.isPresent();
        lnr listIterator = ((lgq) this.i.get()).listIterator();
        while (listIterator.hasNext()) {
            final String str = (String) listIterator.next();
            q = lys.h(q, new lzc() { // from class: cih
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    Void r3 = (Void) obj;
                    cin cinVar = cin.this;
                    return cinVar.i(cinVar.c, new ComponentName(cinVar.d, str), true);
                }
            }, this.h);
        }
        return q;
    }

    public final void k(cix cixVar, ComponentName componentName, boolean z) {
        cio.a(this.d, this.g, cixVar.a, cixVar.b, componentName, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man l(final int i) {
        return lys.g(maf.q(this.b.a()), new kza() { // from class: cig
            @Override // defpackage.kza
            public final Object a(Object obj) {
                String str;
                cix cixVar = (cix) obj;
                boolean z = cixVar.a;
                cin cinVar = cin.this;
                boolean z2 = false;
                if (z) {
                    cinVar.e.d(false, cixVar.b);
                    return null;
                }
                int i2 = i;
                if (i2 != 3) {
                    if (i2 == 1) {
                        z2 = true;
                    }
                    cot cotVar = cinVar.e;
                    Locale locale = Locale.US;
                    if (i2 != 1) {
                        str = "DISABLE";
                    } else {
                        str = "ENABLE";
                    }
                    cotVar.d(z2, Optional.of(String.format(locale, "volume control behavior is: %s", str)));
                    return null;
                }
                return null;
            }
        }, this.h);
    }
}
