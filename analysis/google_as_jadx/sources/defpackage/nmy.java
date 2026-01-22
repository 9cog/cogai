package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nmy  reason: default package */
/* loaded from: classes.dex */
public final class nmy implements ServiceConnection, nlc {
    private static final Logger a = Logger.getLogger(nmy.class.getName());
    private final Intent b;
    private final int c;
    private final Executor d;
    private Context e;
    private int f;
    private int g;
    private final nln h;

    public nmy(Executor executor, Context context, Intent intent, nln nlnVar) {
        synchronized (this) {
            this.b = intent;
            this.c = 1;
            this.h = nlnVar;
            this.e = context;
            this.d = executor;
            this.f = 1;
            this.g = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009d A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0006, B:6:0x0011, B:16:0x0042, B:22:0x0097, B:24:0x009d, B:25:0x009f, B:29:0x00b1, B:28:0x00a4, B:11:0x0021, B:15:0x003f, B:12:0x0033, B:13:0x0039, B:19:0x0069, B:21:0x0081), top: B:37:0x0001, inners: #2, #4 }] */
    @Override // defpackage.nlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a() {
        nkf f;
        int ordinal;
        boolean bindService;
        if (this.f == 1) {
            this.f = 2;
            Context context = this.e;
            Intent intent = this.b;
            int i = this.c;
            nmx nmxVar = nmx.BIND_SERVICE;
            try {
                hgz.an(true, "BindingChannelCredentials is expected to have null devicePolicyAdmin when targetUserHandle is not set");
                ordinal = nmxVar.ordinal();
            } catch (SecurityException e) {
                f = nkf.f.e(e).f("SecurityException from ".concat(String.valueOf(nmxVar.d)));
            } catch (RuntimeException e2) {
                f = nkf.j.e(e2).f("RuntimeException from ".concat(String.valueOf(nmxVar.d)));
            }
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        bindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser(null, intent, this, i, null);
                    } else {
                        nkf nkfVar = nkf.i;
                        String str = nmxVar.d;
                        String valueOf = String.valueOf(intent);
                        f = nkfVar.f(str + "(" + valueOf + ") returned false");
                        if (!f.h()) {
                            try {
                                this.e.unbindService(this);
                            } catch (RuntimeException e3) {
                                a.logp(Level.FINE, "io.grpc.binder.internal.ServiceBinding", "handleBindServiceFailure", "Could not clean up after bindService() failure.", (Throwable) e3);
                            }
                            this.f = 4;
                            this.d.execute(new nmw(this, f, 1));
                            return;
                        }
                    }
                } else {
                    bindService = context.bindServiceAsUser(intent, this, i, null);
                }
            } else {
                bindService = context.bindService(intent, this, i);
            }
            if (bindService) {
                f = nkf.b;
                if (!f.h()) {
                }
            }
            nkf nkfVar2 = nkf.i;
            String str2 = nmxVar.d;
            String valueOf2 = String.valueOf(intent);
            f = nkfVar2.f(str2 + "(" + valueOf2 + ") returned false");
            if (!f.h()) {
            }
        }
    }

    public final void b(nkf nkfVar) {
        Logger logger = a;
        logger.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound ", nkfVar);
        this.e = null;
        if (this.g != 4) {
            this.g = 4;
            logger.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound - notifying");
            this.h.m(nkfVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(nkf nkfVar) {
        Context context;
        synchronized (this) {
            int i = this.f;
            if (i != 2 && i != 3) {
                context = null;
                this.f = 4;
            }
            context = this.e;
            this.f = 4;
        }
        this.d.execute(new nmw(this, nkfVar, 0));
        if (context != null) {
            context.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        c(nkf.k.f("onBindingDied: ".concat(String.valueOf(String.valueOf(componentName)))));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        c(nkf.i.f("onNullBinding: ".concat(String.valueOf(String.valueOf(componentName)))));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        synchronized (this) {
            if (this.f == 2) {
                this.f = 3;
                z = true;
            } else {
                z = false;
            }
        }
        if (z && this.g == 1) {
            this.g = 3;
            a.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyBound", "notify bound - notifying");
            this.h.k(iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c(nkf.k.f("onServiceDisconnected: ".concat(String.valueOf(String.valueOf(componentName)))));
    }
}
