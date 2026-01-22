package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: fur  reason: default package */
/* loaded from: classes.dex */
public final class fur extends ekv {
    private static final lph a = flo.a;

    public fur(Context context, Executor executor) {
        super(context, executor);
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        fup fupVar = new fup();
        fupVar.b(doz.n(sharedPreferences, resources, R.string.setting_assist_enabled, R.bool.pref_assist_enabled_default, false));
        fupVar.p(doz.n(sharedPreferences, resources, R.string.setting_superpacks_download, R.bool.pref_superpacks_enabled_default, true));
        fupVar.f(doz.n(sharedPreferences, resources, R.string.setting_gleams_enabled, R.bool.pref_gleams_enabled_default, false));
        fupVar.e(doz.n(sharedPreferences, resources, R.string.setting_gleams_dark_launch_enabled, R.bool.pref_gleams_dark_launch_enabled_default, true));
        fupVar.o(doz.n(sharedPreferences, resources, R.string.setting_cease_gleams, R.bool.pref_cease_gleams_default, false));
        fupVar.d(doz.n(sharedPreferences, resources, R.string.persist_gleams_ceased, R.bool.pref_persist_gleams_ceased_default, false));
        fupVar.i(doz.p(sharedPreferences, resources, R.string.setting_gleams_max, R.integer.pref_gleams_max_default, 5));
        fupVar.c(doz.p(sharedPreferences, resources, R.string.setting_gleams_timeout_ms, R.integer.pref_gleams_timeout_ms_default, 250));
        fupVar.g(doz.n(sharedPreferences, resources, R.string.setting_gleams_enforce_limit, R.bool.pref_gleams_enforce_limit_default, true));
        fupVar.h(g(sharedPreferences, resources, R.string.settings_gleams_ui, R.integer.pref_gleams_ui_default));
        fupVar.k(doz.n(sharedPreferences, resources, R.string.setting_ocr_filter_enabled, R.bool.pref_ocr_filter_enabled_default, true));
        fupVar.n(doz.p(sharedPreferences, resources, R.string.setting_ocr_min_height, R.integer.pref_ocr_min_height_default, 30));
        fupVar.l(doz.p(sharedPreferences, resources, R.string.setting_ocr_max_asp_ratio, R.integer.pref_ocr_max_asp_ratio_default, 250));
        fupVar.j(doz.p(sharedPreferences, resources, R.string.setting_ocr_chips_max_asp_ratio, R.integer.pref_ocr_chips_max_asp_ratio_default, 450));
        fupVar.m(doz.p(sharedPreferences, resources, R.string.setting_ocr_min_downscale_res, R.integer.pref_ocr_min_downscale_res_default, 1000));
        fupVar.q(e(sharedPreferences, resources, R.string.setting_template_table, R.string.pref_template_table_default, ""));
        fupVar.s(e(sharedPreferences, resources, R.string.setting_webref_model, R.string.pref_webref_model_default, ""));
        fupVar.t(doz.p(sharedPreferences, resources, R.string.setting_webref_model_version, R.integer.pref_webref_model_version_default, -1));
        fupVar.r(doz.p(sharedPreferences, resources, R.string.setting_template_table_version, R.integer.pref_template_table_version_default, -1));
        fuq a2 = fupVar.a();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/settings/MatchmakerSettingsReader", "fromSharedPreferences", 161, "MatchmakerSettingsReader.java")).J("Prefs: gleams: %s, assist: %s", a2.f, a2.a);
        return a2;
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object b(Resources resources) {
        fup fupVar = new fup();
        fupVar.b(false);
        fupVar.p(true);
        fupVar.f(false);
        fupVar.e(true);
        fupVar.o(false);
        fupVar.d(false);
        fupVar.i(5);
        fupVar.c(250);
        fupVar.g(true);
        fupVar.h(0);
        fupVar.k(true);
        fupVar.n(30);
        fupVar.l(250.0f);
        fupVar.j(450.0f);
        fupVar.m(1000);
        fupVar.q("");
        fupVar.s("");
        fupVar.t(-1L);
        fupVar.r(-1L);
        return fupVar.a();
    }
}
