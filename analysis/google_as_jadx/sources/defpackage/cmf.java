package defpackage;

import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cmf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmf implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cmf(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Set, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            lph lphVar = cmw.a;
                            ((ckc) obj).aY((lgy) this.a);
                            return;
                        }
                        lph lphVar2 = cmw.a;
                        ((ckc) obj).a((Optional) this.a);
                        return;
                    }
                    lph lphVar3 = cmw.a;
                    ((ckc) obj).f((Locale) this.a);
                    return;
                }
                ckc ckcVar = (ckc) obj;
                lph lphVar4 = cmw.a;
                try {
                    ckcVar.a.i(((Locale) this.a).toLanguageTag());
                    return;
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3", "onPreferredCaptionsLanguageChanged", (char) 457, "CaptionsDownloadService.java")).s("onPreferredCaptionsLanguageChanged(): Remote error while updating listener.");
                    return;
                }
            }
            ((cmw) this.a).l.set(((gsb) obj).a());
            return;
        }
        Locale locale = (Locale) obj;
        lph lphVar5 = cmw.a;
        if (!this.a.contains(locale)) {
            ((lpe) ((lpe) cmw.a.g()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "checkAvailableForDownloadFuture", 800, "PersistentLanguageManagerImpl.java")).v("Language for Live Caption is not available for download: %s", locale.toLanguageTag());
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
