package defpackage;

import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ccc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ccc implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((dzk) obj).b();
                    return;
                }
                Throwable th = (Throwable) obj;
                ((lpe) ((lpe) CaptionsForegroundService.a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "internalSetBooleanFuture", 518, "CaptionsForegroundService.java")).s("Failed to set Boolean future.");
                return;
            }
            Throwable th2 = (Throwable) obj;
            ((lpe) ((lpe) CaptionsForegroundService.a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "internalGetBooleanFutureAndUpdateCaptionsProcessPrefs", 500, "CaptionsForegroundService.java")).s("Failed to get Boolean future and update the captions process prefs.");
            return;
        }
        ((lpe) ((lpe) CaptionsForegroundService.a.e()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "internalSetBooleanFuture", 517, "CaptionsForegroundService.java")).s("Set Boolean future to success.");
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
