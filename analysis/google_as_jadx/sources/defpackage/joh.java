package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: joh  reason: default package */
/* loaded from: classes.dex */
public final class joh {
    public static final lob a = lob.m("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader");
    public final Context b;
    public final hwb c;
    public final jnt d;
    public final mar e;
    public final jms f;

    public joh(Context context, hwb hwbVar, jnt jntVar, mar marVar, jms jmsVar) {
        this.b = context;
        this.c = hwbVar;
        this.d = jntVar;
        this.e = marVar;
        this.f = jmsVar;
    }

    public final man a(jkw jkwVar) {
        this.d.c(jkwVar);
        final String a2 = jor.a(jkwVar.a.toLanguageTag(), jkwVar.b);
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader", "startDownloadInBackground", 60, "MddLanguagePackDownloader.java")).v("MDD.downloadFileGroup(%s)", a2);
        huv a3 = huw.a();
        a3.b(a2);
        a3.c(jkwVar.e);
        return kxc.d(this.c.c(a3.a())).a(Exception.class, new kza() { // from class: jog
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Exception exc = (Exception) obj;
                ((lnz) ((lnz) joh.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackDownloader", "startDownloadInBackground", 71, "MddLanguagePackDownloader.java")).v("Failed to download language pack in bckground: %s", a2);
                return hug.a;
            }
        }, this.e);
    }
}
