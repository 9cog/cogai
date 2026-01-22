package com.baseflow.geolocator;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import f2.v;
import f7.d;
/* loaded from: classes.dex */
public class b implements d.InterfaceC0126d {

    /* renamed from: e  reason: collision with root package name */
    private f7.d f6240e;

    /* renamed from: f  reason: collision with root package name */
    private Context f6241f;

    /* renamed from: g  reason: collision with root package name */
    private v f6242g;

    private void c() {
        v vVar;
        Context context = this.f6241f;
        if (context == null || (vVar = this.f6242g) == null) {
            return;
        }
        context.unregisterReceiver(vVar);
    }

    @Override // f7.d.InterfaceC0126d
    public void a(Object obj) {
        c();
    }

    @Override // f7.d.InterfaceC0126d
    public void b(Object obj, d.b bVar) {
        if (this.f6241f == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        v vVar = new v(bVar);
        this.f6242g = vVar;
        androidx.core.content.a.k(this.f6241f, vVar, intentFilter, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Context context) {
        this.f6241f = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Context context, f7.c cVar) {
        if (this.f6240e != null) {
            Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            f();
        }
        f7.d dVar = new f7.d(cVar, "flutter.baseflow.com/geolocator_service_updates_android");
        this.f6240e = dVar;
        dVar.d(this);
        this.f6241f = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (this.f6240e == null) {
            return;
        }
        c();
        this.f6240e.d(null);
        this.f6240e = null;
    }
}
