package defpackage;

import android.os.RemoteException;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cnk  reason: default package */
/* loaded from: classes.dex */
final class cnk implements maa {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public cnk(cnl cnlVar, String str, int i) {
        this.c = i;
        this.a = cnlVar;
        this.b = str;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.c != 0) {
            cnq.x(th, "triggerLanguageResourcesDelete(): Failed to initialize remote language manager.", (Optional) this.a);
        } else {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$9", "onFailure", 801, "RemoteLanguageManagerImpl.java")).v("%s(): Failed to initialize remote language manager.", this.b);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [cnl, java.lang.Object] */
    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.c != 0) {
            cky ckyVar = (cky) obj;
            String languageTag = ((Locale) this.b).toLanguageTag();
            try {
                ckn cknVar = ckyVar.b;
                Object obj2 = this.a;
                lph lphVar = cnq.a;
                cknVar.l(languageTag, (cku) ((Optional) obj2).map(new cmz(2)).orElse(null));
                return;
            } catch (RemoteException e) {
                cnq.x(e, "triggerLanguageResourcesDelete(): Remote error while triggering delete.", (Optional) this.a);
                return;
            }
        }
        try {
            this.a.a((cky) obj);
        } catch (RemoteException e2) {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$9", "onSuccess", 794, "RemoteLanguageManagerImpl.java")).v("%s(): Remote error while running on remote language manager", this.b);
        }
    }

    public cnk(Locale locale, Optional optional, int i) {
        this.c = i;
        this.b = locale;
        this.a = optional;
    }
}
