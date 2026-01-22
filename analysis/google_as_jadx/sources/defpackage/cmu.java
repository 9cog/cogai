package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: cmu  reason: default package */
/* loaded from: classes.dex */
final class cmu implements maa {
    final /* synthetic */ Locale a;

    public cmu(Locale locale) {
        this.a = locale;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cmw.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$2", "onFailure", 486, "PersistentLanguageManagerImpl.java")).v("deleteLanguageResources(): failed to delete resources for %s", this.a);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl$2", "onSuccess", 477, "PersistentLanguageManagerImpl.java")).v("deleteLanguageResources: delete resources for %s completed successfully or skipped.", this.a);
    }
}
