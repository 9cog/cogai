package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: cad  reason: default package */
/* loaded from: classes.dex */
public final class cad implements ekb {
    private static final lph a = flb.a;
    private final SharedPreferences b;
    private final String c;
    private final boolean d;
    private final String e;
    private final boolean f;

    public cad(Context context, SharedPreferences sharedPreferences) {
        this.c = context.getString(R.string.setting_autofill_enabled);
        this.d = context.getResources().getBoolean(R.bool.pref_autofill_enabled_default);
        this.e = context.getString(R.string.setting_autofill_smart_reply_enabled);
        this.f = context.getResources().getBoolean(R.bool.pref_autofill_smart_reply_enabled_default);
        this.b = sharedPreferences;
    }

    @Override // defpackage.ekh
    public final int a() {
        return 1;
    }

    @Override // defpackage.ekb
    public final void b(String str, boolean z) {
        if (str.equals(this.c)) {
            if (this.b.getBoolean(str, this.d) != z) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/autofill/settings/keyboard/KeyboardSuggestionsSettingsRepository", "setBoolean", 35, "KeyboardSuggestionsSettingsRepository.java")).v("autofill enabled = %b", Boolean.valueOf(z));
                this.b.edit().putBoolean(str, z).apply();
            }
        } else if (str.equals(this.e) && this.b.getBoolean(str, this.f) != z) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/autofill/settings/keyboard/KeyboardSuggestionsSettingsRepository", "setBoolean", 41, "KeyboardSuggestionsSettingsRepository.java")).v("smart reply enabled = %b", Boolean.valueOf(z));
            this.b.edit().putBoolean(str, z).apply();
        }
    }

    @Override // defpackage.ekb
    public final boolean c(String str, boolean z) {
        return this.b.getBoolean(str, this.d);
    }
}
