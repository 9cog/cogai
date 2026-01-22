package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: jky  reason: default package */
/* loaded from: classes.dex */
public final class jky {
    public static final lph a = lph.o("LPDownloadSettingsState");
    public final Context b;
    public final jir c;
    public final maq d;
    public final kas e;

    public jky(Context context, kas kasVar, jir jirVar, maq maqVar) {
        this.b = context;
        this.e = kasVar;
        this.c = jirVar;
        this.d = maqVar;
    }

    public final man a() {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackDownloadSettingsState", "getBackgroundDownloadCondition", 37, "LanguagePackDownloadSettingsState.java")).s("getBackgroundDownloadCondition");
        return knj.C(this.e.a(), new jkx(this, 0), this.d);
    }
}
