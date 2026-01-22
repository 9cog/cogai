package defpackage;

import android.animation.ValueAnimator;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: yz  reason: default package */
/* loaded from: classes.dex */
public final class yz {
    private static final ThreadLocal j = new ThreadLocal();
    public yx g;
    public final abs h;
    public final qa a = new qa();
    final ArrayList b = new ArrayList();
    public final pac i = new pac(this, null);
    public final Runnable c = new Runnable() { // from class: yv
        /* JADX WARN: Type inference failed for: r2v0, types: [android.animation.ValueAnimator$DurationScaleChangeListener, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            pac pacVar = yz.this.i;
            ((yz) pacVar.a).d = SystemClock.uptimeMillis();
            yz yzVar = (yz) pacVar.a;
            long j2 = yzVar.d;
            long uptimeMillis = SystemClock.uptimeMillis();
            for (int i = 0; i < yzVar.b.size(); i++) {
                zi ziVar = (zi) yzVar.b.get(i);
                if (ziVar != null) {
                    Long l = (Long) yzVar.a.get(ziVar);
                    if (l != null) {
                        if (l.longValue() < uptimeMillis) {
                            yzVar.a.remove(ziVar);
                        }
                    }
                    ziVar.b(j2);
                }
            }
            if (yzVar.e) {
                int size = yzVar.b.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else if (yzVar.b.get(size) == null) {
                        yzVar.b.remove(size);
                    }
                }
                if (yzVar.b.size() == 0) {
                    yx yxVar = yzVar.g;
                    ValueAnimator.unregisterDurationScaleChangeListener(yxVar.a);
                    yxVar.a = null;
                }
                yzVar.e = false;
            }
            if (((yz) pacVar.a).b.size() > 0) {
                yz yzVar2 = (yz) pacVar.a;
                yzVar2.h.e(yzVar2.c);
            }
        }
    };
    long d = 0;
    public boolean e = false;
    public float f = 1.0f;

    public yz(abs absVar) {
        this.h = absVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static yz a() {
        ThreadLocal threadLocal = j;
        if (threadLocal.get() == null) {
            threadLocal.set(new yz(new abs((byte[]) null)));
        }
        return (yz) threadLocal.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        if (Thread.currentThread() == ((Looper) this.h.a).getThread()) {
            return true;
        }
        return false;
    }
}
