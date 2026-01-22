package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import j$.time.Instant;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cpk  reason: default package */
/* loaded from: classes.dex */
public final class cpk {
    private static final lph b = flc.a;
    String a;
    private final Context c;
    private final String d;
    private final Executor e;
    private final Object f;
    private SharedPreferences g;

    public cpk(Context context, String str) {
        lph lphVar = dwy.a;
        mar marVar = dvg.a;
        this.f = new Object();
        this.c = context;
        this.d = str;
        this.e = marVar;
    }

    private final int j(String str, int i, String str2) {
        SharedPreferences b2 = b();
        if (b2.contains(str)) {
            return b2.getInt(str, i);
        }
        int i2 = k(str2).getInt(str, i);
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsUtil", "getIntValueOrFallbackAndMigrate", 149, "CaptionsPrefsUtil.java")).E("getIntegerValueOrFallbackAndMigrate(): setting key %s to: %d", str, i2);
        b2.edit().putInt(str, i2).apply();
        return i2;
    }

    private final SharedPreferences k(String str) {
        return this.c.getSharedPreferences(str, 0);
    }

    private final boolean l(String str, boolean z, String str2) {
        SharedPreferences b2 = b();
        if (b2.contains(str)) {
            return b2.getBoolean(str, z);
        }
        boolean z2 = k(str2).getBoolean(str, z);
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsUtil", "getBooleanValueOrFallbackAndMigrate", 130, "CaptionsPrefsUtil.java")).H("getBooleanValueOrFallbackAndMigrate(): setting key %s to: %b", str, z2);
        b2.edit().putBoolean(str, z2).apply();
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(String str, int i) {
        return j(str, i, "captionsUserInterfaceSettings");
    }

    public final SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (this.f) {
            c();
            sharedPreferences = this.g;
        }
        return sharedPreferences;
    }

    public final void c() {
        synchronized (this.f) {
            if (this.g == null) {
                this.g = this.c.getSharedPreferences(this.d, 0);
                this.a = PreferenceManager.getDefaultSharedPreferencesName(this.c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        this.e.execute(new Runnable() { // from class: cpj
            @Override // java.lang.Runnable
            public final void run() {
                cpk.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e(String str, boolean z) {
        return l(str, z, this.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean f(String str) {
        return l(str, true, "Tap2CaptionsPreferences");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int g(String str) {
        return j(str, 0, "Tap2CaptionsPreferences");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long h(String str) {
        SharedPreferences b2 = b();
        if (b2.contains(str)) {
            return b2.getLong(str, -1L);
        }
        long j = k("Tap2CaptionsPreferences").getLong(str, -1L);
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsUtil", "getLongValueOrFallbackAndMigrate", 168, "CaptionsPrefsUtil.java")).F("getLongValueOrFallbackAndMigrate(): setting key %s to: %d", str, j);
        b2.edit().putLong(str, j).apply();
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(String str) {
        SharedPreferences b2 = b();
        long epochMilli = Instant.now().toEpochMilli();
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsUtil", "setToCurrentTime", 189, "CaptionsPrefsUtil.java")).u("CaptionsPrefsUtil::setTime: %d", epochMilli);
        b2.edit().putLong(str, epochMilli).apply();
    }
}
