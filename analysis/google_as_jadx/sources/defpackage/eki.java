package defpackage;

import android.content.SharedPreferences;
import java.util.Set;
/* compiled from: PG */
/* renamed from: eki  reason: default package */
/* loaded from: classes.dex */
public final class eki implements ekb, ekf, ekg, ekk, ekj {
    private final int a;
    private final SharedPreferences b;

    public eki(int i, SharedPreferences sharedPreferences) {
        this.a = i;
        this.b = sharedPreferences;
    }

    public static final eki h(int i, SharedPreferences sharedPreferences) {
        ogo.e(sharedPreferences, "prefs");
        return new eki(i, sharedPreferences);
    }

    @Override // defpackage.ekh
    public final int a() {
        return this.a;
    }

    @Override // defpackage.ekb
    public final void b(String str, boolean z) {
        ogo.e(str, "key");
        this.b.edit().putBoolean(str, z).apply();
    }

    @Override // defpackage.ekb
    public final boolean c(String str, boolean z) {
        ogo.e(str, "key");
        return this.b.getBoolean(str, z);
    }

    @Override // defpackage.ekf
    public final int d(String str, int i) {
        ogo.e(str, "key");
        return this.b.getInt(str, i);
    }

    @Override // defpackage.ekf
    public final void e(String str, int i) {
        ogo.e(str, "key");
        this.b.edit().putInt(str, i).apply();
    }

    @Override // defpackage.ekg
    public final long f(String str, long j) {
        ogo.e(str, "key");
        return this.b.getLong(str, j);
    }

    @Override // defpackage.ekg
    public final void g(String str, long j) {
        ogo.e(str, "key");
        this.b.edit().putLong(str, j).apply();
    }

    @Override // defpackage.ekk
    public final String i(String str, String str2) {
        ogo.e(str, "key");
        return this.b.getString(str, str2);
    }

    @Override // defpackage.ekj
    public final Set j(String str, Set set) {
        ogo.e(str, "key");
        Set<String> stringSet = this.b.getStringSet(str, set);
        if (stringSet == null) {
            return set;
        }
        return stringSet;
    }

    @Override // defpackage.ekk
    public final void k(String str, String str2) {
        ogo.e(str, "key");
        this.b.edit().putString(str, str2).apply();
    }

    @Override // defpackage.ekj
    public final void l(String str, Set set) {
        ogo.e(str, "key");
        this.b.edit().putStringSet(str, set).apply();
    }
}
