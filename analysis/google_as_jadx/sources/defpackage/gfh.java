package defpackage;

import android.content.SharedPreferences;
import java.util.Set;
/* compiled from: PG */
/* renamed from: gfh  reason: default package */
/* loaded from: classes.dex */
public final class gfh implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final lph a = fly.a;
    private final Set b;

    public gfh(Set set) {
        this.b = set;
    }

    public final void a(SharedPreferences sharedPreferences) {
        for (ekz ekzVar : this.b) {
            if (ekzVar instanceof ekv) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/settings/impl/OverallSettingsImpl", "cacheSettings", 53, "OverallSettingsImpl.java")).v("Caching settings into %s", ekzVar.getClass().getName());
                ((ekv) ekzVar).f(sharedPreferences);
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/settings/impl/OverallSettingsImpl", "onSharedPreferenceChanged", 46, "OverallSettingsImpl.java")).s("Updating cached prefs.");
        a(sharedPreferences);
    }
}
