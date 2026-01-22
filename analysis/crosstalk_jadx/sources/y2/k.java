package y2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"HandlerLeak"})
/* loaded from: classes.dex */
public final class k extends m3.j {

    /* renamed from: b  reason: collision with root package name */
    private final Context f16461b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ d f16462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f16462c = dVar;
        this.f16461b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        d dVar = this.f16462c;
        int g10 = dVar.g(this.f16461b);
        if (dVar.j(g10)) {
            this.f16462c.o(this.f16461b, g10);
        }
    }
}
