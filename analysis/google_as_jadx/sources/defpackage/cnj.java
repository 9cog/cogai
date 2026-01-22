package defpackage;

import android.os.RemoteException;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cnj  reason: default package */
/* loaded from: classes.dex */
final class cnj implements maa {
    final /* synthetic */ Optional a;

    public cnj(Optional optional) {
        this.a = optional;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cnq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$5", "onFailure", (char) 594, "RemoteLanguageManagerImpl.java")).s("notifyLanguagePickerResult(): Remote error while invoking notifyLanguagePickerResult remote language manager.");
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        try {
            ((cky) obj).b.i((String) this.a.orElse(""));
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$5", "onSuccess", (char) 586, "RemoteLanguageManagerImpl.java")).s("notifyLanguagePickerResult(): Remote error while invoking notifyLanguagePickerResult remote language manager.");
        }
    }
}
