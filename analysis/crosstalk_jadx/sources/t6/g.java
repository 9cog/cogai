package t6;

import android.os.Handler;
import android.os.Looper;
import t6.c;
/* loaded from: classes.dex */
public class g implements c.d {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f15581a = m7.a.a(Looper.getMainLooper());

    @Override // t6.c.d
    public void a(Runnable runnable) {
        this.f15581a.post(runnable);
    }
}
