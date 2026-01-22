package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aeh  reason: default package */
/* loaded from: classes.dex */
public final class aeh extends Handler {
    final /* synthetic */ aen a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeh(aen aenVar, Looper looper) {
        super(looper);
        this.a = aenVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        this.a.p();
    }
}
