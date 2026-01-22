package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hdt  reason: default package */
/* loaded from: classes.dex */
public final class hdt extends ekv {
    private static final lph a = fly.a;

    public hdt(Context context, Executor executor) {
        super(context, executor);
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        hdr a2 = hds.a();
        a2.f(doz.n(sharedPreferences, resources, R.string.setting_visual_cortex_enabled, R.bool.pref_visual_cortex_enabled_default, true));
        a2.e(doz.n(sharedPreferences, resources, R.string.setting_track_view_hierarchy, R.bool.setting_track_view_hierarchy_default, false));
        a2.d(doz.n(sharedPreferences, resources, R.string.setting_fake_contents, R.bool.setting_fake_contents_default, false));
        a2.c(doz.n(sharedPreferences, resources, R.string.setting_screen_content_relaxed_matching_enabled, R.bool.setting_screen_content_relaxed_matching_enabled_default, false));
        a2.b(doz.n(sharedPreferences, resources, R.string.setting_allowlist_all_apps, R.bool.setting_allowlist_all_apps_default, false));
        hds a3 = a2.a();
        lph lphVar = a;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/visualcortex/settings/VisualCortexSettingsReader", "fromSharedPreferences", 62, "VisualCortexSettingsReader.java")).v("Prefs: visual cortex: %s", Boolean.valueOf(a3.a));
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/visualcortex/settings/VisualCortexSettingsReader", "fromSharedPreferences", 63, "VisualCortexSettingsReader.java")).J("Prefs: track view hierarchy: %s; fake contents %s", a3.b, a3.c);
        return a3;
    }

    @Override // defpackage.ekv
    protected final /* bridge */ /* synthetic */ Object b(Resources resources) {
        hdr a2 = hds.a();
        a2.f(true);
        a2.e(false);
        a2.d(false);
        return a2.a();
    }
}
