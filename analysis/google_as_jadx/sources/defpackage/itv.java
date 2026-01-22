package defpackage;

import android.os.Handler;
import android.os.Message;
/* compiled from: PG */
/* renamed from: itv  reason: default package */
/* loaded from: classes.dex */
final class itv implements Handler.Callback {
    final /* synthetic */ itw a;

    public itv(itw itwVar) {
        this.a = itwVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService$HandlerCallback", "handleMessage", 330, "AbstractForegroundTaskService.java")).v("Unknown message: %s", message);
            return false;
        }
        this.a.k(2);
        return true;
    }
}
