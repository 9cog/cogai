package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: gvi  reason: default package */
/* loaded from: classes.dex */
final class gvi implements maa {
    final /* synthetic */ boolean a;
    final /* synthetic */ gvl b;

    public gvi(gvl gvlVar, boolean z) {
        this.a = z;
        this.b = gvlVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) gvl.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$6", "onFailure", (char) 349, "LiveCaptionSettingPortalViewModelImpl.java")).s("getLanguageAsrLocale() failed");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        if (((defpackage.cll) r0.o.get(r1)).equals(defpackage.cll.DOWNLOADING) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        r5 = r5.b;
        r0 = j$.util.Optional.of(new defpackage.gvh());
        r5.m.e((java.util.Locale) r6.get(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (((defpackage.cll) r0.o.get(r1)).equals(defpackage.cll.DOWNLOADED) != false) goto L9;
     */
    @Override // defpackage.maa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Optional optional = (Optional) obj;
        if (optional.isPresent()) {
            if (!this.a) {
                gvl gvlVar = this.b;
                Locale locale = (Locale) optional.get();
                if (gvlVar.o.containsKey(locale)) {
                }
            }
            if (this.a) {
                gvl gvlVar2 = this.b;
                Locale locale2 = (Locale) optional.get();
                if (gvlVar2.o.containsKey(locale2)) {
                }
            }
        }
        ((lpe) ((lpe) gvl.a.h()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$6", "onSuccess", 341, "LiveCaptionSettingPortalViewModelImpl.java")).H("removeLanguage(), empty locale [%s] or infeasible state [%b]", optional, this.a);
    }
}
