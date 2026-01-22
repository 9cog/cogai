package defpackage;

import android.util.Base64;
/* compiled from: PG */
/* renamed from: gjo  reason: default package */
/* loaded from: classes.dex */
public final class gjo extends hdv {
    public static final heg a = new heg("SpeechPack__superpacks_manifest_url", "https://dl.google.com/android/voice/aiai/speech_manifest_20220324.json");
    public static final hee b = new hee("SpeechPack__resource_version", 20220324);
    public static final heg c = new heg("SpeechPack__downloadable_language_packs_raw", Base64.encodeToString(gjm.a.toByteArray(), 0));
    public static final heg d = new heg("SpeechPack__downloadable_training_plans_config", Base64.encodeToString(gjm.b.toByteArray(), 0));
    public static final heb e = new heb("SpeechPack__use_mdd_download_system", Boolean.valueOf(gjm.c));
    public static final heb f = new heb("SpeechPack__enable_mdd_download_notifications", Boolean.valueOf(gjm.d));
    public static final heb g = new heb("SpeechPack__speech_recognition_service_settings_enabled", false);
    public final hei h;

    public gjo(hei heiVar) {
        this.h = heiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012f  */
    @Override // defpackage.hdv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        mda mdaVar;
        mor e2;
        gjl gjlVar;
        String str;
        mda mdaVar2;
        jni jniVar;
        mda mdaVar3 = mda.a;
        jni jniVar2 = jni.a;
        try {
            mdaVar = (mda) mnz.parseFrom(mda.a, Base64.decode(hfc.g(this.h, c), 0), mnl.a());
        } catch (mor e3) {
            mdaVar = mdaVar3;
            e2 = e3;
        }
        try {
            jniVar2 = (jni) mnz.parseFrom(jni.a, Base64.decode(hfc.g(this.h, d), 0), mnl.a());
        } catch (mor e4) {
            e2 = e4;
            ((lpe) ((lpe) fmb.a.g()).i(e2)).s("Unable to parse SpeechPack LanguagePack flag");
            mda mdaVar4 = gjm.a;
            gjlVar = new gjl();
            gjlVar.f("https://dl.google.com/android/voice/aiai/speech_manifest_20220324.json");
            gjlVar.d(20220324);
            gjlVar.a(gjm.a);
            gjlVar.b(gjm.b);
            gjlVar.g(gjm.c);
            gjlVar.c(gjm.d);
            gjlVar.e(false);
            gjlVar.f(hfc.g(this.h, a));
            gjlVar.d(hfc.e(this.h, b).intValue());
            gjlVar.a(mdaVar);
            gjlVar.b(jniVar2);
            gjlVar.g(hfc.c(this.h, e).booleanValue());
            gjlVar.c(hfc.c(this.h, f).booleanValue());
            gjlVar.e(hfc.c(this.h, g).booleanValue());
            if (gjlVar.h != 15) {
            }
            StringBuilder sb = new StringBuilder();
            if (gjlVar.a == null) {
            }
            if ((gjlVar.h & 1) == 0) {
            }
            if (gjlVar.c == null) {
            }
            if (gjlVar.d == null) {
            }
            if ((gjlVar.h & 2) == 0) {
            }
            if ((gjlVar.h & 4) == 0) {
            }
            if ((gjlVar.h & 8) == 0) {
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        mda mdaVar42 = gjm.a;
        gjlVar = new gjl();
        gjlVar.f("https://dl.google.com/android/voice/aiai/speech_manifest_20220324.json");
        gjlVar.d(20220324);
        gjlVar.a(gjm.a);
        gjlVar.b(gjm.b);
        gjlVar.g(gjm.c);
        gjlVar.c(gjm.d);
        gjlVar.e(false);
        gjlVar.f(hfc.g(this.h, a));
        gjlVar.d(hfc.e(this.h, b).intValue());
        gjlVar.a(mdaVar);
        gjlVar.b(jniVar2);
        gjlVar.g(hfc.c(this.h, e).booleanValue());
        gjlVar.c(hfc.c(this.h, f).booleanValue());
        gjlVar.e(hfc.c(this.h, g).booleanValue());
        if (gjlVar.h != 15 && (str = gjlVar.a) != null && (mdaVar2 = gjlVar.c) != null && (jniVar = gjlVar.d) != null) {
            return new gjm(str, gjlVar.b, mdaVar2, jniVar, gjlVar.e, gjlVar.f, gjlVar.g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (gjlVar.a == null) {
            sb2.append(" superpacksManifestUrl");
        }
        if ((gjlVar.h & 1) == 0) {
            sb2.append(" resourceVersion");
        }
        if (gjlVar.c == null) {
            sb2.append(" downloadableLanguagePacksRaw");
        }
        if (gjlVar.d == null) {
            sb2.append(" downloadableTrainingPlansConfig");
        }
        if ((gjlVar.h & 2) == 0) {
            sb2.append(" useMddDownloadSystem");
        }
        if ((gjlVar.h & 4) == 0) {
            sb2.append(" enableMddDownloadNotifications");
        }
        if ((gjlVar.h & 8) == 0) {
            sb2.append(" speechRecognitionServiceSettingsEnabled");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
