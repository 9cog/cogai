package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cld  reason: default package */
/* loaded from: classes.dex */
public final class cld implements SharedPreferences.OnSharedPreferenceChangeListener, ccu, cos {
    public static final lph a = flc.a;
    public final cji b;
    public final cto c;
    public final cot d;
    public final Optional e;
    public final ekv f;
    public final SharedPreferences g;
    public final ctn h = new clb(this);
    private final Context i;
    private final cic j;
    private final dcw k;
    private final cnt l;
    private final cpd m;

    public cld(Context context, cic cicVar, dcw dcwVar, cto ctoVar, cji cjiVar, cnt cntVar, cpd cpdVar, cot cotVar, Optional optional, ekz ekzVar, SharedPreferences sharedPreferences) {
        this.i = context;
        this.j = cicVar;
        this.k = dcwVar;
        this.b = cjiVar;
        this.l = cntVar;
        this.m = cpdVar;
        this.c = ctoVar;
        this.d = cotVar;
        this.e = optional;
        this.f = (ekv) ekzVar;
        this.g = sharedPreferences;
    }

    private final void h() {
        if (this.m.s()) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) this.i.getSystemService(ActivityManager.class)).getRunningServices(Integer.MAX_VALUE)) {
                if ("com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService".equals(runningServiceInfo.service.getClassName())) {
                    this.i.startForegroundService(new Intent().setAction("com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_HIDE_PROMO_CHIP").setClassName(this.i, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService"));
                    this.m.h();
                    return;
                }
            }
        }
    }

    @Override // defpackage.cos
    public final void a(boolean z) {
        f(z);
    }

    @Override // defpackage.ccu
    public final void b() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator", "onCaptionsEnabled", 160, "CaptionsActivationOrchestrator.java")).s("CaptionsActivationOrchestrator::onCaptionsEnabled()");
        if (!this.b.F()) {
            return;
        }
        h();
    }

    @Override // defpackage.ccu
    public final void c(cct cctVar, Locale locale, String str) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator", "onMeetActivationCondition", 135, "CaptionsActivationOrchestrator.java")).K("CaptionsActivationOrchestrator::onMeetActivationCondition(): event:%s, locale: %s packageName: %s", cctVar, locale, str);
        if (this.m.s()) {
            this.i.startForegroundService(new Intent().setAction("com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_SHOW_PROMO_CHIP").setClassName(this.i, "com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService").putExtra("android.intent.extra.PACKAGE_NAME", str).putExtra("extra_locale", locale));
            this.m.i();
            if (this.m.a() >= 3) {
                this.m.z();
            }
        }
    }

    @Override // defpackage.ccu
    public final void d() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator", "onNoMediaPlaybackStarted", 153, "CaptionsActivationOrchestrator.java")).s("CaptionsActivationOrchestrator::onNoMediaPlaybackStarted()");
        h();
    }

    public final synchronized void f(boolean z) {
        if (this.d.e()) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator", "updateTriggerState", 219, "CaptionsActivationOrchestrator.java")).s("updateTriggerState(): starting trigger.");
            this.k.a(z);
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator", "updateTriggerState", 222, "CaptionsActivationOrchestrator.java")).s("updateTriggerState(): stopping trigger.");
        this.k.b();
        if (z) {
            this.m.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i) {
        mgb.Q(this.j.f(i), new clc(this), lzj.a);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        String string = this.i.getString(R.string.captions_settings_lang_id_switch_key);
        if (string.equals(str)) {
            this.l.w(str, sharedPreferences.getBoolean(string, true) ? 1 : 0);
        }
        this.f.f(sharedPreferences);
    }

    @Override // defpackage.ccu
    public final /* synthetic */ void e() {
    }
}
