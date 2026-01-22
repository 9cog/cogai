package a3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import b3.c;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;
import z2.a;
/* loaded from: classes.dex */
public final class g implements a.f, ServiceConnection {

    /* renamed from: l  reason: collision with root package name */
    private static final String f59l = g.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    private final String f60a;

    /* renamed from: b  reason: collision with root package name */
    private final String f61b;

    /* renamed from: c  reason: collision with root package name */
    private final ComponentName f62c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f63d;

    /* renamed from: e  reason: collision with root package name */
    private final c f64e;

    /* renamed from: f  reason: collision with root package name */
    private final Handler f65f;

    /* renamed from: g  reason: collision with root package name */
    private final h f66g;

    /* renamed from: h  reason: collision with root package name */
    private IBinder f67h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f68i;

    /* renamed from: j  reason: collision with root package name */
    private String f69j;

    /* renamed from: k  reason: collision with root package name */
    private String f70k;

    private final void s() {
        if (Thread.currentThread() != this.f65f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    @Override // z2.a.f
    public final Set<Scope> a() {
        return Collections.emptySet();
    }

    @Override // z2.a.f
    public final void b(String str) {
        s();
        this.f69j = str;
        e();
    }

    @Override // z2.a.f
    public final boolean c() {
        s();
        return this.f68i;
    }

    @Override // z2.a.f
    public final String d() {
        String str = this.f60a;
        if (str != null) {
            return str;
        }
        b3.r.k(this.f62c);
        return this.f62c.getPackageName();
    }

    @Override // z2.a.f
    public final void e() {
        s();
        String.valueOf(this.f67h);
        try {
            this.f63d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f68i = false;
        this.f67h = null;
    }

    @Override // z2.a.f
    public final boolean g() {
        s();
        return this.f67h != null;
    }

    @Override // z2.a.f
    public final void h(c.e eVar) {
    }

    @Override // z2.a.f
    public final void i(b3.k kVar, Set<Scope> set) {
    }

    @Override // z2.a.f
    public final boolean j() {
        return false;
    }

    @Override // z2.a.f
    public final int k() {
        return 0;
    }

    @Override // z2.a.f
    public final void l(c.InterfaceC0076c interfaceC0076c) {
        s();
        String.valueOf(this.f67h);
        if (g()) {
            try {
                b("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f62c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f60a).setAction(this.f61b);
            }
            boolean bindService = this.f63d.bindService(intent, this, b3.i.a());
            this.f68i = bindService;
            if (!bindService) {
                this.f67h = null;
                this.f66g.g(new y2.a(16));
            }
            String.valueOf(this.f67h);
        } catch (SecurityException e10) {
            this.f68i = false;
            this.f67h = null;
            throw e10;
        }
    }

    @Override // z2.a.f
    public final y2.c[] m() {
        return new y2.c[0];
    }

    @Override // z2.a.f
    public final String n() {
        return this.f69j;
    }

    @Override // z2.a.f
    public final boolean o() {
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f65f.post(new Runnable() { // from class: a3.t
            @Override // java.lang.Runnable
            public final void run() {
                g.this.q(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f65f.post(new Runnable() { // from class: a3.s
            @Override // java.lang.Runnable
            public final void run() {
                g.this.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        this.f68i = false;
        this.f67h = null;
        this.f64e.j(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(IBinder iBinder) {
        this.f68i = false;
        this.f67h = iBinder;
        String.valueOf(iBinder);
        this.f64e.l(new Bundle());
    }

    public final void r(String str) {
        this.f70k = str;
    }
}
