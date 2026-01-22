package b3;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f5622a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static l1 f5623b = null;

    /* renamed from: c  reason: collision with root package name */
    static HandlerThread f5624c = null;

    /* renamed from: d  reason: collision with root package name */
    private static Executor f5625d = null;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f5626e = false;

    public static int a() {
        return 4225;
    }

    public static i b(Context context) {
        synchronized (f5622a) {
            if (f5623b == null) {
                f5623b = new l1(context.getApplicationContext(), f5626e ? c().getLooper() : context.getMainLooper(), f5625d);
            }
        }
        return f5623b;
    }

    public static HandlerThread c() {
        synchronized (f5622a) {
            HandlerThread handlerThread = f5624c;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f5624c = handlerThread2;
            handlerThread2.start();
            return f5624c;
        }
    }

    protected abstract void d(g1 g1Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z9) {
        d(new g1(str, str2, 4225, z9), serviceConnection, str3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean f(g1 g1Var, ServiceConnection serviceConnection, String str, Executor executor);
}
