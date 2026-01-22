package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hix  reason: default package */
/* loaded from: classes.dex */
public final class hix extends hng {
    final /* synthetic */ hiy a;
    private final Context b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hix(hiy hiyVar, Context context) {
        super(r1);
        Looper myLooper;
        this.a = hiyVar;
        if (Looper.myLooper() == null) {
            myLooper = Looper.getMainLooper();
        } else {
            myLooper = Looper.myLooper();
        }
        this.b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            int i = message.what;
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int b = this.a.b(this.b);
        AtomicBoolean atomicBoolean = hjk.b;
        if (b != 1 && b != 2 && b != 3 && b != 9) {
            return;
        }
        hiy hiyVar = this.a;
        Context context = this.b;
        hiyVar.a(context, b, hiyVar.e(context, b, "n"));
    }
}
