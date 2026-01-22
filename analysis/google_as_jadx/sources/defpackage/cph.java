package defpackage;

import android.content.Context;
import j$.time.Instant;
import j$.util.Optional;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: cph  reason: default package */
/* loaded from: classes.dex */
public final class cph implements cpd {
    private static final lph a = flc.a;
    private final cpk b;

    public cph(Context context) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "<init>", 83, "CaptionsPersistentProcessPrefsImpl.java")).s("CaptionsPersistentProcessPrefsImpl::ctor()");
        cpk cpkVar = new cpk(context, "LCPersistentProcessPreferences");
        this.b = cpkVar;
        cpkVar.d();
    }

    private final long D(Optional optional) {
        long h;
        long epochMilli = Instant.now().toEpochMilli();
        String str = "download_start_time";
        if (optional.isPresent()) {
            h = this.b.h(E((Locale) optional.get()));
        } else {
            h = this.b.h("download_start_time");
        }
        if (h == -1) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "getDownloadTimeInternal", 247, "CaptionsPersistentProcessPrefsImpl.java")).s("CaptionsPersistentProcessPrefsImpl::getDownloadTime: model is not being downloaded.");
            return -1L;
        }
        if (optional.isPresent()) {
            str = E((Locale) optional.get());
        }
        this.b.b().edit().remove(str).apply();
        return epochMilli - h;
    }

    private static String E(Locale locale) {
        return "download_start_time-".concat(String.valueOf(locale.toLanguageTag()));
    }

    @Override // defpackage.cpd
    public final void A() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "setIsFirstRun", 99, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsPersistentProcessPrefsImpl::setIsFirstRun: %b", false);
        this.b.b().edit().putBoolean("is_first_run", false).apply();
    }

    @Override // defpackage.cpd
    public final void B() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "setIsFirstTInit", 117, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsPersistentProcessPrefsImpl::setIsFirstTInit: %b", false);
        this.b.b().edit().putBoolean("is_first_t_init", false).apply();
    }

    final int C() {
        return this.b.g("start_reminder_count");
    }

    @Override // defpackage.cpd
    public final int a() {
        int a2 = this.b.a("activation_boost_dismissal_count", 0);
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "getActivationPromoChipDismissalCount", 363, "CaptionsPersistentProcessPrefsImpl.java")).t("CaptionsNonPersistentProcessPrefsImpl::getActivationPromoChipDismissalCount: %d", a2);
        return a2;
    }

    @Override // defpackage.cpd
    public final long b() {
        return D(Optional.empty());
    }

    @Override // defpackage.cpd
    public final long c(Locale locale) {
        return D(Optional.of(locale));
    }

    @Override // defpackage.cpd
    public final String d(String str) {
        return this.b.b().getString("latest_active_language", str);
    }

    @Override // defpackage.cpd
    public final Locale e(Locale locale) {
        return Locale.forLanguageTag(this.b.b().getString("latest_user_language", locale.toLanguageTag()));
    }

    @Override // defpackage.cpd
    public final Set f() {
        return this.b.b().getStringSet("requested_languages", new HashSet());
    }

    @Override // defpackage.cpd
    public final void g(String str) {
        Set<String> f = f();
        f.add(str);
        this.b.b().edit().putStringSet("requested_languages", f).apply();
    }

    @Override // defpackage.cpd
    public final void h() {
        int max = Math.max(0, a() - 1);
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "decrementActivationPromoChipDismissalCountIfAboveOne", 387, "CaptionsPersistentProcessPrefsImpl.java")).t("CaptionsNonPersistentProcessPrefsImpl::decrementActivationPromoChipDismissalCountIfAboveOne: %d", max);
        this.b.b().edit().putInt("activation_boost_dismissal_count", max).apply();
    }

    @Override // defpackage.cpd
    public final void i() {
        int a2 = a() + 1;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "incrementActivationPromoChipDismissalCount", 373, "CaptionsPersistentProcessPrefsImpl.java")).t("CaptionsNonPersistentProcessPrefsImpl::incrementActivationPromoChipDismissalCount: %d", a2);
        this.b.b().edit().putInt("activation_boost_dismissal_count", a2).apply();
    }

    @Override // defpackage.cpd
    public final void j() {
        this.b.b().edit().putInt("start_reminder_count", C() + 1).apply();
    }

    @Override // defpackage.cpd
    public final void k(String str) {
        Set<String> f = f();
        f.remove(str);
        this.b.b().edit().putStringSet("requested_languages", f).apply();
    }

    @Override // defpackage.cpd
    public final void l() {
        this.b.i("download_start_time");
    }

    @Override // defpackage.cpd
    public final void m(Locale locale) {
        this.b.i(E(locale));
    }

    @Override // defpackage.cpd
    public final void n(String str) {
        this.b.b().edit().putString("latest_active_language", str).apply();
    }

    @Override // defpackage.cpd
    public final void o(Locale locale) {
        this.b.b().edit().putString("latest_user_language", locale.toLanguageTag()).apply();
    }

    @Override // defpackage.cpd
    public final void p(boolean z) {
        this.b.b().edit().putBoolean("should_activate_translate", z).apply();
    }

    @Override // defpackage.cpd
    public final void q(boolean z) {
        this.b.b().edit().putBoolean("should_log_audio_record_revoked", z).apply();
    }

    @Override // defpackage.cpd
    public final void r(boolean z) {
        this.b.b().edit().putBoolean("should_log_draw_overlays_revoked", z).apply();
    }

    @Override // defpackage.cpd
    public final boolean s() {
        boolean e = this.b.e("activation_boost_enabled", true);
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "isActivationBoostEnabled", 339, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isActivationBoostEnabled: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpd
    public final boolean t() {
        boolean f = this.b.f("is_first_run");
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "isFirstRun", 93, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsPersistentProcessPrefsImpl::isFirstRun: %b", Boolean.valueOf(f));
        return f;
    }

    @Override // defpackage.cpd
    public final boolean u() {
        boolean f = this.b.f("is_first_t_init");
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "isFirstTInit", 111, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsPersistentProcessPrefsImpl::isFirstTInit: %b", Boolean.valueOf(f));
        return f;
    }

    @Override // defpackage.cpd
    public final boolean v() {
        return this.b.b().getBoolean("should_activate_translate", false);
    }

    @Override // defpackage.cpd
    public final boolean w() {
        return this.b.f("should_log_audio_record_revoked");
    }

    @Override // defpackage.cpd
    public final boolean x() {
        return this.b.f("should_log_draw_overlays_revoked");
    }

    @Override // defpackage.cpd
    public final boolean y() {
        if (C() < 5) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cpd
    public final void z() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPersistentProcessPrefsImpl", "setActivationBoostEnabled", 348, "CaptionsPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setActivationBoostEnabled: %b", false);
        this.b.b().edit().putBoolean("activation_boost_enabled", false).apply();
    }
}
