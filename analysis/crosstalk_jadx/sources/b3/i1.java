package b3;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class i1 implements ServiceConnection, m1 {

    /* renamed from: a  reason: collision with root package name */
    private final Map f5628a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private int f5629b = 2;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5630c;

    /* renamed from: d  reason: collision with root package name */
    private IBinder f5631d;

    /* renamed from: e  reason: collision with root package name */
    private final g1 f5632e;

    /* renamed from: f  reason: collision with root package name */
    private ComponentName f5633f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ l1 f5634g;

    public i1(l1 l1Var, g1 g1Var) {
        this.f5634g = l1Var;
        this.f5632e = g1Var;
    }

    public final int a() {
        return this.f5629b;
    }

    public final ComponentName b() {
        return this.f5633f;
    }

    public final IBinder c() {
        return this.f5631d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f5628a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        g3.b bVar;
        Context context;
        Context context2;
        g3.b bVar2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j10;
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f5629b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (h3.g.j()) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            l1 l1Var = this.f5634g;
            bVar = l1Var.f5648j;
            context = l1Var.f5645g;
            g1 g1Var = this.f5632e;
            context2 = l1Var.f5645g;
            boolean c10 = bVar.c(context, str, g1Var.b(context2), this, 4225, executor);
            this.f5630c = c10;
            if (c10) {
                handler = this.f5634g.f5646h;
                Message obtainMessage = handler.obtainMessage(1, this.f5632e);
                handler2 = this.f5634g.f5646h;
                j10 = this.f5634g.f5650l;
                handler2.sendMessageDelayed(obtainMessage, j10);
            } else {
                this.f5629b = 2;
                try {
                    l1 l1Var2 = this.f5634g;
                    bVar2 = l1Var2.f5648j;
                    context3 = l1Var2.f5645g;
                    bVar2.b(context3, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f5628a.remove(serviceConnection);
    }

    public final void g(String str) {
        Handler handler;
        g3.b bVar;
        Context context;
        g1 g1Var = this.f5632e;
        handler = this.f5634g.f5646h;
        handler.removeMessages(1, g1Var);
        l1 l1Var = this.f5634g;
        bVar = l1Var.f5648j;
        context = l1Var.f5645g;
        bVar.b(context, this);
        this.f5630c = false;
        this.f5629b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f5628a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f5628a.isEmpty();
    }

    public final boolean j() {
        return this.f5630c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f5634g.f5644f;
        synchronized (hashMap) {
            handler = this.f5634g.f5646h;
            handler.removeMessages(1, this.f5632e);
            this.f5631d = iBinder;
            this.f5633f = componentName;
            for (ServiceConnection serviceConnection : this.f5628a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f5629b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f5634g.f5644f;
        synchronized (hashMap) {
            handler = this.f5634g.f5646h;
            handler.removeMessages(1, this.f5632e);
            this.f5631d = null;
            this.f5633f = componentName;
            for (ServiceConnection serviceConnection : this.f5628a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f5629b = 2;
        }
    }
}
