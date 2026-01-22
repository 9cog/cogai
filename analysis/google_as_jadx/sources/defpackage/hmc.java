package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.StrictMode;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: hmc */
/* loaded from: classes.dex */
public final class hmc implements ServiceConnection {
    public final Map a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final hma e;
    public ComponentName f;
    final /* synthetic */ hmb g;

    public hmc(hmb hmbVar, hma hmaVar) {
        this.g = hmbVar;
        this.e = hmaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005c A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:40:0x0026, B:48:0x0052, B:49:0x0058, B:51:0x005c, B:52:0x0075, B:53:0x0078, B:54:0x007f, B:43:0x0031, B:44:0x003a, B:47:0x004a), top: B:70:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0075 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #3 {all -> 0x008a, blocks: (B:40:0x0026, B:48:0x0052, B:49:0x0058, B:51:0x005c, B:52:0x0075, B:53:0x0078, B:54:0x007f, B:43:0x0031, B:44:0x003a, B:47:0x004a), top: B:70:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ his c(hmc hmcVar) {
        boolean z;
        his hisVar;
        try {
            hma hmaVar = hmcVar.e;
            Intent intent = new Intent(hmaVar.b).setPackage(hmaVar.c);
            hmcVar.b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(hnd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            try {
                Context context = hmcVar.g.d;
                ComponentName component = intent.getComponent();
                if (component != null) {
                    String packageName = component.getPackageName();
                    "com.google.android.gms".equals(packageName);
                    try {
                        z = false;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if ((hne.b(context).f(packageName, 0).flags & 2097152) != 0) {
                        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                        hmcVar.c = z;
                        if (!z) {
                            hmcVar.g.e.sendMessageDelayed(hmcVar.g.e.obtainMessage(1, hmcVar.e), hmcVar.g.f);
                            hisVar = his.a;
                        } else {
                            hmcVar.b = 2;
                            try {
                                hmz.a(hmcVar.g.d, hmcVar);
                            } catch (IllegalArgumentException unused2) {
                            }
                            hisVar = new his(16);
                        }
                        return hisVar;
                    }
                }
                z = context.bindService(intent, hmcVar, 4225);
                hmcVar.c = z;
                if (!z) {
                }
                return hisVar;
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (hmp e) {
            return e.a;
        }
    }

    public final boolean a(ServiceConnection serviceConnection) {
        return this.a.containsKey(serviceConnection);
    }

    public final boolean b() {
        return this.a.isEmpty();
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2) {
        this.a.put(serviceConnection, serviceConnection2);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.c) {
            this.g.e.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.c) {
            this.g.e.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            for (ServiceConnection serviceConnection : this.a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.b = 2;
        }
    }
}
