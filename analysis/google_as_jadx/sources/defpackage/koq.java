package defpackage;

import android.os.Handler;
import android.os.Message;
/* compiled from: PG */
/* renamed from: koq  reason: default package */
/* loaded from: classes.dex */
final class koq implements Handler.Callback {
    final /* synthetic */ kos a;

    public koq(kos kosVar) {
        this.a = kosVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        kos kosVar = this.a;
        kor korVar = (kor) message.obj;
        synchronized (kosVar.a) {
            if (kosVar.c == korVar || kosVar.d == korVar) {
                kosVar.d(korVar, 2);
            }
        }
        return true;
    }
}
