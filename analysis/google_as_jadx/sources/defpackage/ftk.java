package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ftk  reason: default package */
/* loaded from: classes.dex */
public final class ftk extends ekv {
    private static final lph a = fly.a;

    public ftk(Context context, Executor executor) {
        super(context, executor);
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        fti ftiVar = new fti();
        ftiVar.l(doz.n(sharedPreferences, resources, R.string.setting_overview_enabled, R.bool.pref_overview_enabled_default, true));
        ftiVar.e(doz.n(sharedPreferences, resources, R.string.setting_chips_enabled, R.bool.pref_chips_enabled_default, false));
        ftiVar.m(doz.n(sharedPreferences, resources, R.string.setting_screen_processor_enabled, R.bool.pref_screen_processor_enabled_default, true));
        ftiVar.k(doz.n(sharedPreferences, resources, R.string.setting_debug_chip_enabled, R.bool.pref_debug_chip_enabled_default, false));
        ftiVar.i(doz.n(sharedPreferences, resources, R.string.setting_chips_vkp_ocr_enabled, R.bool.pref_chips_vkp_ocr_enabled_default, false));
        ftiVar.d(doz.n(sharedPreferences, resources, R.string.setting_chips_content_capture_enabled, R.bool.pref_chips_content_capture_enabled_default, true));
        ftiVar.j(doz.n(sharedPreferences, resources, R.string.setting_chips_vkp_ocr_fallback_enabled, R.bool.pref_chips_vkp_ocr_fallback_enabled_default, false));
        ftiVar.h(doz.n(sharedPreferences, resources, R.string.setting_chips_vkp_ocr_blacklist_enabled, R.bool.pref_chips_vkp_ocr_blacklist_enabled_default, false));
        ftiVar.c(doz.n(sharedPreferences, resources, R.string.setting_chips_content_capture_blacklist_enabled, R.bool.pref_chips_content_capture_blacklist_enabled_default, false));
        ftiVar.f(doz.p(sharedPreferences, resources, R.string.setting_chips_screen_max_char_count, R.integer.pref_chips_screen_max_char_count_default, 1200));
        ftiVar.b(doz.p(sharedPreferences, resources, R.string.setting_chips_block_max_char_count, R.integer.pref_chips_block_max_char_count_default, 300));
        ftiVar.g(g(sharedPreferences, resources, R.string.setting_chips_text_entity_ranking_mode, R.integer.pref_chips_text_entity_ranking_mode_default));
        ftj a2 = ftiVar.a();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/overview/settings/OverviewSettingsReader", "fromSharedPreferences", 112, "OverviewSettingsReader.java")).v("Prefs: overview: %s", Boolean.valueOf(a2.a));
        return a2;
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object b(Resources resources) {
        fti ftiVar = new fti();
        ftiVar.l(true);
        ftiVar.e(false);
        ftiVar.m(true);
        ftiVar.k(false);
        ftiVar.i(false);
        ftiVar.d(true);
        ftiVar.j(false);
        ftiVar.h(false);
        ftiVar.c(false);
        ftiVar.f(3200);
        ftiVar.b(800);
        ftiVar.g(0);
        return ftiVar.a();
    }
}
