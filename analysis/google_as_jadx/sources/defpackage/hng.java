package defpackage;

import android.os.Handler;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: hng  reason: default package */
/* loaded from: classes.dex */
public class hng extends Handler {
    public hng() {
        Looper.getMainLooper();
    }

    public hng(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }

    public hng(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Looper.getMainLooper();
    }
}
