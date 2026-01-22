package defpackage;

import android.provider.Settings;
/* compiled from: PG */
/* renamed from: jkx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jkx implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jkx(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        jnl jnlVar;
        if (this.b != 0) {
            jnm jnmVar = (jnm) obj;
            lpe lpeVar = (lpe) ((lpe) jky.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackDownloadSettingsState", "setBackgroundDownloadCondition", 63, "LanguagePackDownloadSettingsState.java");
            jnl b = jnl.b(jnmVar.c);
            if (b == null) {
                b = jnl.SETTING_UNSPECIFIED;
            }
            jnl jnlVar2 = (jnl) this.a;
            lpeVar.x("Updating LanguagePack background download condition from %d -> %d", b.e, jnlVar2.e);
            mns builder = jnmVar.toBuilder();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            jnm jnmVar2 = (jnm) builder.b;
            jnmVar2.c = jnlVar2.e;
            jnmVar2.b |= 1;
            return (jnm) builder.m();
        }
        jnl b2 = jnl.b(((jnm) obj).c);
        if (b2 == null) {
            b2 = jnl.SETTING_UNSPECIFIED;
        }
        if (b2.equals(jnl.SETTING_UNSPECIFIED)) {
            if (Settings.Global.getInt(((jky) this.a).b.getContentResolver(), "repair_mode_active", 0) > 0) {
                jnlVar = jnl.MANUAL_UPDATES_ONLY;
            } else {
                jnlVar = jnl.WIFI_ONLY;
            }
            jnl jnlVar3 = jnlVar;
            ((lpe) ((lpe) jky.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackDownloadSettingsState", "getBackgroundDownloadCondition", 47, "LanguagePackDownloadSettingsState.java")).v("Defaulting LP download condition to %s as user has not edited settings.", jnlVar3);
            return jnlVar3;
        }
        return b2;
    }
}
