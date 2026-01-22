package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.format.DateUtils;
import com.google.android.as.R;
import j$.time.Instant;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cpg  reason: default package */
/* loaded from: classes.dex */
public final class cpg implements cpc {
    private static final lph l = flc.a;
    final String a;
    final String b;
    final String c;
    final String d;
    final String e;
    final String f;
    final String g;
    final String h;
    final String i;
    final String j;
    public final cpk k;

    public cpg(Context context) {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "<init>", 146, "CaptionsNonPersistentProcessPrefsImpl.java")).s("CaptionsNonPersistentProcessPrefsImpl::ctor()");
        cpk cpkVar = new cpk(context, "LCNonPersistentProcessPreferences");
        this.k = cpkVar;
        cpkVar.d();
        this.a = context.getString(R.string.captions_settings_profanity_switch_key);
        this.b = context.getString(R.string.captions_settings_sound_labels_switch_key);
        this.c = context.getString(R.string.captions_settings_emotion_intensity_switch_key);
        context.getString(R.string.captions_settings_emotion_emoji_icon_switch_key);
        context.getString(R.string.captions_settings_emotion_tag_switch_key);
        context.getString(R.string.captions_settings_word_duration_switch_key);
        this.d = context.getString(R.string.captions_settings_ec_effects_switch_key);
        this.e = context.getString(R.string.captions_settings_lang_id_switch_key);
        this.f = context.getString(R.string.captions_settings_download_chip_dismissal_count_key);
        this.g = context.getString(R.string.captions_settings_show_onboarding_key);
        this.h = context.getString(R.string.captions_settings_background_transparency_switch_key);
        this.i = context.getString(R.string.captions_settings_hats_survey_trigger_criteria_count_prefix_key);
        this.j = context.getString(R.string.captions_settings_hats_survey_is_prompted_prefix_key);
    }

    private final int T() {
        return this.k.g("session_durations_logged_count");
    }

    private static String U(Locale locale) {
        return String.format(Locale.US, "default_tts_voice_locale_%s", locale.toLanguageTag());
    }

    private final void V(int i) {
        this.k.b().edit().putInt("session_durations_logged_count", i).apply();
    }

    private final boolean W() {
        if (DateUtils.isToday(this.k.h("last_session_duration_log_day"))) {
            return false;
        }
        this.k.i("last_session_duration_log_day");
        V(0);
        return true;
    }

    @Override // defpackage.cpc
    public final boolean A() {
        boolean e = this.k.e(this.h, true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isBackgroundTransparencyEnabled", 558, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isBackgroundTransparencyEnabled: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean B() {
        boolean e = this.k.e("is_drag_resize_bar_first_shown", true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isDragResizeBarFirstShown", 206, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isDragResizeBarFirstShown: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean C() {
        boolean e = this.k.e("is_ec_effects_icon_first_shown", true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isEcEffectsIconFirstShown", 244, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isEcEffectsIconFirstShown: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean D() {
        boolean e = this.k.e(this.e, true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isLangIdEnabled", 474, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isLangIdEnabled: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean E() {
        boolean e = this.k.e("is_live_transcribe_icon_first_shown", true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isLiveTranscribeIconFirstShown", 225, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isLiveTranscribeIconFirstShown: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean F() {
        boolean e = this.k.e(this.g, false);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "isShowOnboardingFirstMigrationUse", 533, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::isShowOnboardingFirstMigrationUse: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean G(cpb cpbVar) {
        String valueOf = String.valueOf(cpbVar.name());
        long h = this.k.h(String.valueOf(this.i).concat(valueOf));
        String valueOf2 = String.valueOf(cpbVar.name());
        boolean e = this.k.e(String.valueOf(this.j).concat(valueOf2), false);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "needToPromptHatsSurveyByType", 588, "CaptionsNonPersistentProcessPrefsImpl.java")).K("CaptionsNonPersistentProcessPrefsImpl::getHatsSurveyTriggerCriteriaTimestampsByType: %d(%b) (%s)", Long.valueOf(h), Boolean.valueOf(e), cpbVar.name());
        if (e || h < 0 || Instant.now().minusMillis(h).toEpochMilli() > cpbVar.c.toMillis()) {
            return false;
        }
        return true;
    }

    @Override // defpackage.cpc
    public final boolean H() {
        boolean e = this.k.e(this.d, true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "showEcEffects", 453, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::showEcEffects: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean I() {
        boolean e = this.k.e(this.c, true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "showEmotionalIntensity", 368, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::showEmotionalIntensity: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final boolean J() {
        boolean e = this.k.e(this.b, true);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "showSoundLabels", 347, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::showSoundLabels: %b", Boolean.valueOf(e));
        return e;
    }

    @Override // defpackage.cpc
    public final cpf K() {
        return new cpf(this);
    }

    @Override // defpackage.cpc
    public final void L() {
        this.k.b().edit().putBoolean("is_drag_resize_bar_first_shown", false).apply();
    }

    @Override // defpackage.cpc
    public final void M() {
        this.k.b().edit().putBoolean("is_ec_effects_icon_first_shown", false).apply();
    }

    @Override // defpackage.cpc
    public final void N(cpb cpbVar) {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setHatsSurveyByTypeIsPrompted", 601, "CaptionsNonPersistentProcessPrefsImpl.java")).Y(cpbVar.name());
        this.k.b().edit().putBoolean(String.valueOf(this.j).concat(String.valueOf(cpbVar.name())), true).apply();
    }

    @Override // defpackage.cpc
    public final void O() {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setIsShowOnboardingFirstMigrationUse", 542, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setIsShowOnboardingFirstMigrationUse: %b", true);
        this.k.b().edit().putBoolean(this.g, true).apply();
    }

    @Override // defpackage.cpc
    public final void P() {
        this.k.b().edit().putBoolean("is_live_transcribe_icon_first_shown", false).apply();
    }

    @Override // defpackage.cpc
    public final void Q(Locale locale) {
        this.k.b().edit().putInt(String.format(Locale.US, "translation_chip_click_count_locale_%s", locale.toLanguageTag()), 5).apply();
    }

    @Override // defpackage.cpc
    public final void R(Locale locale) {
        this.k.b().edit().putInt(String.format(Locale.US, "translation_dismiss_count_locale_%s", locale.toLanguageTag()), 5).apply();
    }

    @Override // defpackage.cpc
    public final void S(Locale locale) {
        this.k.b().edit().putInt(String.format(Locale.US, "translation_ignore_count_locale_%s", locale.toLanguageTag()), 5).apply();
    }

    @Override // defpackage.cpc
    public final int a() {
        int a = this.k.a(this.f, 0);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "getDownloadChipDismissalCount", 497, "CaptionsNonPersistentProcessPrefsImpl.java")).t("CaptionsNonPersistentProcessPrefsImpl::getDownloadChipDismissalCount: %d", a);
        return a;
    }

    @Override // defpackage.cpc
    public final int b() {
        return this.k.b().getInt("displayId", -1);
    }

    @Override // defpackage.cpc
    public final int c() {
        return this.k.a("boxHeightLandscape", -1);
    }

    @Override // defpackage.cpc
    public final int d() {
        return this.k.a("boxHeightPortrait", -1);
    }

    @Override // defpackage.cpc
    public final int e() {
        return this.k.a("xPositionLandscape", -1);
    }

    @Override // defpackage.cpc
    public final int f() {
        return this.k.a("xPositionPortrait", -1);
    }

    @Override // defpackage.cpc
    public final int g() {
        return this.k.a("yPositionLandscape", -1);
    }

    @Override // defpackage.cpc
    public final int h() {
        return this.k.a("yPositionPortrait", -1);
    }

    @Override // defpackage.cpc
    public final String i(Locale locale) {
        return this.k.b().getString(U(locale), null);
    }

    @Override // defpackage.cpc
    public final String j() {
        return "LCNonPersistentProcessPreferences";
    }

    @Override // defpackage.cpc
    public final void k() {
        int a = a() + 1;
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "incrementDownloadChipDismissalCount", 506, "CaptionsNonPersistentProcessPrefsImpl.java")).t("CaptionsNonPersistentProcessPrefsImpl::incrementDownloadChipDismissalCount: %d", a);
        this.k.b().edit().putInt(this.f, a).apply();
    }

    @Override // defpackage.cpc
    public final void l() {
        W();
        V(T() + 1);
    }

    @Override // defpackage.cpc
    public final void m(cpb cpbVar) {
        long epochMilli = Instant.now().toEpochMilli();
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "markHatsSurveyTriggerCriteriaTimestampsByType", 615, "CaptionsNonPersistentProcessPrefsImpl.java")).D("CaptionsNonPersistentProcessPrefsImpl::markHatsSurveyTriggerCriteriaTimestampsByType: %d (%s)", epochMilli, cpbVar.name());
        this.k.b().edit().putLong(String.valueOf(this.i).concat(String.valueOf(cpbVar.name())), epochMilli).apply();
    }

    @Override // defpackage.cpc
    public final void n(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.k.b().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // defpackage.cpc
    public final void o() {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "resetDownloadChipDismissalCount", 519, "CaptionsNonPersistentProcessPrefsImpl.java")).s("CaptionsNonPersistentProcessPrefsImpl::resetDownloadChipDismissalCount");
        this.k.b().edit().putInt(this.f, 0).apply();
    }

    @Override // defpackage.cpc
    public final void p(boolean z) {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setBackgroundTransparencyEnabled", 567, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setBackgroundTransparencyEnabled: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.h, z).apply();
    }

    @Override // defpackage.cpc
    public final void q(Locale locale, String str) {
        this.k.b().edit().putString(U(locale), str).apply();
    }

    @Override // defpackage.cpc
    public final void r(boolean z) {
        ((lpe) ((lpe) l.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setHideProfanity", 332, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setHideProfanity: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.a, z).apply();
    }

    @Override // defpackage.cpc
    public final void s(boolean z) {
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setLangIdEnabled", 482, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setLangIdEnabled: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.e, z).apply();
    }

    @Override // defpackage.cpc
    public final void t(int i) {
        this.k.b().edit().putInt("displayId", i).apply();
    }

    @Override // defpackage.cpc
    public final void u(boolean z) {
        ((lpe) ((lpe) l.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setShowEcEffects", 460, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setShowEcEffects: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.d, z).apply();
    }

    @Override // defpackage.cpc
    public final void v(boolean z) {
        ((lpe) ((lpe) l.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setShowEmotionalIntensity", 376, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setShowEmotionalIntensity: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.c, z).apply();
    }

    @Override // defpackage.cpc
    public final void w(boolean z) {
        ((lpe) ((lpe) l.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "setShowSoundLabels", 354, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::setShowSoundLabels: %b", Boolean.valueOf(z));
        this.k.b().edit().putBoolean(this.b, z).apply();
    }

    @Override // defpackage.cpc
    public final void x(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.k.b().unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // defpackage.cpc
    public final boolean y() {
        if (W() || T() < 5000) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cpc
    public final boolean z() {
        boolean e = this.k.e(this.a, false);
        ((lpe) ((lpe) l.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsNonPersistentProcessPrefsImpl", "hideProfanity", 325, "CaptionsNonPersistentProcessPrefsImpl.java")).v("CaptionsNonPersistentProcessPrefsImpl::hideProfanity: %b", Boolean.valueOf(e));
        return e;
    }
}
