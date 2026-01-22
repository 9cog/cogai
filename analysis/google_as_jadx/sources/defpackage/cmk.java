package defpackage;

import java.util.Locale;
import java.util.Map;
/* compiled from: PG */
/* renamed from: cmk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmk implements lzc {
    public final /* synthetic */ cmw a;
    public final /* synthetic */ Locale b;
    private final /* synthetic */ int c;

    public /* synthetic */ cmk(cmw cmwVar, Locale locale, int i) {
        this.c = i;
        this.a = cmwVar;
        this.b = locale;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.c != 0) {
            Void r7 = (Void) obj;
            cmw cmwVar = this.a;
            Map map = cmwVar.n;
            Locale locale = this.b;
            cll cllVar = (cll) map.get(locale);
            ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "getDownloadSizeAsync", 403, "PersistentLanguageManagerImpl.java")).G("Requested size of %s which is %s", locale, cllVar);
            if (cllVar == cll.AVAILABLE_FOR_DOWNLOAD) {
                return cmwVar.c.f(locale);
            }
            return mgb.I(0L);
        } else if (((Boolean) obj).booleanValue()) {
            Locale locale2 = this.b;
            cmw cmwVar2 = this.a;
            cmwVar2.e.r(locale2.toLanguageTag());
            return cmwVar2.c.c(locale2);
        } else {
            return mai.a;
        }
    }
}
