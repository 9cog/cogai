package m3;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public class j extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final Looper f11683a;

    public j(Looper looper) {
        super(looper);
        this.f11683a = Looper.getMainLooper();
    }

    public j(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f11683a = Looper.getMainLooper();
    }
}
