package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.SwitchPreference;
/* compiled from: PG */
/* renamed from: aez  reason: default package */
/* loaded from: classes.dex */
public final class aez {
    public boolean a;
    public PreferenceScreen b;
    public aey c;
    public aew d;
    public aex e;
    public wr f;
    private final Context g;
    private long h = 0;
    private SharedPreferences i;
    private SharedPreferences.Editor j;
    private String k;

    public aez(Context context) {
        this.g = context;
        f(h(context));
    }

    public static void g(Context context, int i) {
        String h = h(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("_has_set_default_values", 0);
        if (!sharedPreferences.getBoolean("_has_set_default_values", false)) {
            aez aezVar = new aez(context);
            aezVar.f(h);
            aezVar.i = null;
            aezVar.e(context, i, null);
            sharedPreferences.edit().putBoolean("_has_set_default_values", true).apply();
        }
    }

    private static String h(Context context) {
        return String.valueOf(context.getPackageName()).concat("_preferences");
    }

    private final void i(boolean z) {
        SharedPreferences.Editor editor;
        if (!z && (editor = this.j) != null) {
            editor.apply();
        }
        this.a = z;
    }

    public final long a() {
        long j;
        synchronized (this) {
            j = this.h;
            this.h = 1 + j;
        }
        return j;
    }

    public final SharedPreferences.Editor b() {
        if (this.f != null) {
            return null;
        }
        if (this.a) {
            if (this.j == null) {
                this.j = c().edit();
            }
            return this.j;
        }
        return c().edit();
    }

    public final SharedPreferences c() {
        if (this.f != null) {
            return null;
        }
        if (this.i == null) {
            this.i = this.g.getSharedPreferences(this.k, 0);
        }
        return this.i;
    }

    public final Preference d(CharSequence charSequence) {
        PreferenceScreen preferenceScreen = this.b;
        if (preferenceScreen == null) {
            return null;
        }
        return preferenceScreen.l(charSequence);
    }

    public final PreferenceScreen e(Context context, int i, PreferenceScreen preferenceScreen) {
        i(true);
        int i2 = aev.a;
        Object[] objArr = new Object[2];
        String[] strArr = {String.valueOf(Preference.class.getPackage().getName()).concat("."), String.valueOf(SwitchPreference.class.getPackage().getName()).concat(".")};
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            Preference a = aev.a(xml, preferenceScreen, context, objArr, this, strArr);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) a;
            preferenceScreen2.B(this);
            i(false);
            return preferenceScreen2;
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public final void f(String str) {
        this.k = str;
        this.i = null;
    }
}
