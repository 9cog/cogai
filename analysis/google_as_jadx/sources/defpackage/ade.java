package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* compiled from: PG */
/* renamed from: ade  reason: default package */
/* loaded from: classes.dex */
final class ade extends Handler {
    final /* synthetic */ adg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ade(adg adgVar, Looper looper) {
        super(looper);
        this.a = adgVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
        } else {
            this.a.b();
        }
    }
}
