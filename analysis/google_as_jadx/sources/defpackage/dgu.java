package defpackage;

import java.io.File;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dgu  reason: default package */
/* loaded from: classes.dex */
final class dgu implements maa {
    final /* synthetic */ Locale a;

    public dgu(Locale locale) {
        this.a = locale;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) dgw.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1", "onFailure", 138, "TtsLangFetcherImpl.java")).v("TtsLangFetcherImpl::onFailure(). Fetching %s locale lang pack is failed.", this.a);
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        dgi dgiVar = (dgi) obj;
        ((lpe) ((lpe) dgw.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1", "onSuccess", 125, "TtsLangFetcherImpl.java")).v("TtsLangFetcherImpl::onSuccess(). Fetching %s locale lang pack was successful.", this.a);
        try {
            new File(dgiVar.a.f).delete();
        } catch (SecurityException e) {
            ((lpe) ((lpe) ((lpe) dgw.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1", "onSuccess", (char) 131, "TtsLangFetcherImpl.java")).s("TtsLangFetcherImpl::onSuccess(). Error deleting temp file");
        }
    }
}
