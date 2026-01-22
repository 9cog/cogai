package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.c;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class b implements Handler.Callback {

    /* renamed from: p  reason: collision with root package name */
    public static final Status f6348p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: q  reason: collision with root package name */
    private static final Status f6349q = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: r  reason: collision with root package name */
    private static final Object f6350r = new Object();

    /* renamed from: s  reason: collision with root package name */
    private static b f6351s;

    /* renamed from: c  reason: collision with root package name */
    private b3.u f6354c;

    /* renamed from: d  reason: collision with root package name */
    private b3.w f6355d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f6356e;

    /* renamed from: f  reason: collision with root package name */
    private final y2.d f6357f;

    /* renamed from: g  reason: collision with root package name */
    private final b3.j0 f6358g;

    /* renamed from: n  reason: collision with root package name */
    private final Handler f6365n;

    /* renamed from: o  reason: collision with root package name */
    private volatile boolean f6366o;

    /* renamed from: a  reason: collision with root package name */
    private long f6352a = 10000;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6353b = false;

    /* renamed from: h  reason: collision with root package name */
    private final AtomicInteger f6359h = new AtomicInteger(1);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f6360i = new AtomicInteger(0);

    /* renamed from: j  reason: collision with root package name */
    private final Map f6361j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k  reason: collision with root package name */
    private k f6362k = null;

    /* renamed from: l  reason: collision with root package name */
    private final Set f6363l = new l0.b();

    /* renamed from: m  reason: collision with root package name */
    private final Set f6364m = new l0.b();

    private b(Context context, Looper looper, y2.d dVar) {
        this.f6366o = true;
        this.f6356e = context;
        m3.j jVar = new m3.j(looper, this);
        this.f6365n = jVar;
        this.f6357f = dVar;
        this.f6358g = new b3.j0(dVar);
        if (h3.e.a(context)) {
            this.f6366o = false;
        }
        jVar.sendMessage(jVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(a3.b bVar, y2.a aVar) {
        String b10 = bVar.b();
        String valueOf = String.valueOf(aVar);
        return new Status(aVar, "API: " + b10 + " is not available on this device. Connection failed with: " + valueOf);
    }

    @ResultIgnorabilityUnspecified
    private final r g(z2.e eVar) {
        Map map = this.f6361j;
        a3.b n10 = eVar.n();
        r rVar = (r) map.get(n10);
        if (rVar == null) {
            rVar = new r(this, eVar);
            this.f6361j.put(n10, rVar);
        }
        if (rVar.a()) {
            this.f6364m.add(n10);
        }
        rVar.F();
        return rVar;
    }

    private final b3.w h() {
        if (this.f6355d == null) {
            this.f6355d = b3.v.a(this.f6356e);
        }
        return this.f6355d;
    }

    private final void i() {
        b3.u uVar = this.f6354c;
        if (uVar != null) {
            if (uVar.b() > 0 || d()) {
                h().a(uVar);
            }
            this.f6354c = null;
        }
    }

    private final void j(w3.m mVar, int i10, z2.e eVar) {
        w b10;
        if (i10 == 0 || (b10 = w.b(this, i10, eVar.n())) == null) {
            return;
        }
        w3.l a10 = mVar.a();
        final Handler handler = this.f6365n;
        handler.getClass();
        a10.b(new Executor() { // from class: a3.m
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, b10);
    }

    @ResultIgnorabilityUnspecified
    public static b t(Context context) {
        b bVar;
        synchronized (f6350r) {
            if (f6351s == null) {
                f6351s = new b(context.getApplicationContext(), b3.i.c().getLooper(), y2.d.m());
            }
            bVar = f6351s;
        }
        return bVar;
    }

    public final void B(z2.e eVar, int i10, g gVar, w3.m mVar, a3.j jVar) {
        j(mVar, gVar.d(), eVar);
        this.f6365n.sendMessage(this.f6365n.obtainMessage(4, new a3.u(new e0(i10, gVar, mVar, jVar), this.f6360i.get(), eVar)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C(b3.p pVar, int i10, long j10, int i11) {
        this.f6365n.sendMessage(this.f6365n.obtainMessage(18, new x(pVar, i10, j10, i11)));
    }

    public final void D(y2.a aVar, int i10) {
        if (e(aVar, i10)) {
            return;
        }
        Handler handler = this.f6365n;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, aVar));
    }

    public final void E() {
        Handler handler = this.f6365n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(z2.e eVar) {
        Handler handler = this.f6365n;
        handler.sendMessage(handler.obtainMessage(7, eVar));
    }

    public final void a(k kVar) {
        synchronized (f6350r) {
            if (this.f6362k != kVar) {
                this.f6362k = kVar;
                this.f6363l.clear();
            }
            this.f6363l.addAll(kVar.t());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(k kVar) {
        synchronized (f6350r) {
            if (this.f6362k == kVar) {
                this.f6362k = null;
                this.f6363l.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d() {
        if (this.f6353b) {
            return false;
        }
        b3.t a10 = b3.s.b().a();
        if (a10 == null || a10.d()) {
            int a11 = this.f6358g.a(this.f6356e, 203400000);
            return a11 == -1 || a11 == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ResultIgnorabilityUnspecified
    public final boolean e(y2.a aVar, int i10) {
        return this.f6357f.w(this.f6356e, aVar, i10);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        r rVar;
        w3.m b10;
        Boolean valueOf;
        a3.b bVar;
        a3.b bVar2;
        a3.b bVar3;
        a3.b bVar4;
        int i10 = message.what;
        switch (i10) {
            case 1:
                this.f6352a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f6365n.removeMessages(12);
                for (a3.b bVar5 : this.f6361j.keySet()) {
                    Handler handler = this.f6365n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar5), this.f6352a);
                }
                break;
            case 2:
                a3.e0 e0Var = (a3.e0) message.obj;
                Iterator it = e0Var.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        a3.b bVar6 = (a3.b) it.next();
                        r rVar2 = (r) this.f6361j.get(bVar6);
                        if (rVar2 == null) {
                            e0Var.b(bVar6, new y2.a(13), null);
                            break;
                        } else if (rVar2.Q()) {
                            e0Var.b(bVar6, y2.a.f16435i, rVar2.w().d());
                        } else {
                            y2.a u9 = rVar2.u();
                            if (u9 != null) {
                                e0Var.b(bVar6, u9, null);
                            } else {
                                rVar2.K(e0Var);
                                rVar2.F();
                            }
                        }
                    }
                }
            case 3:
                for (r rVar3 : this.f6361j.values()) {
                    rVar3.E();
                    rVar3.F();
                }
                break;
            case 4:
            case 8:
            case 13:
                a3.u uVar = (a3.u) message.obj;
                r rVar4 = (r) this.f6361j.get(uVar.f95c.n());
                if (rVar4 == null) {
                    rVar4 = g(uVar.f95c);
                }
                if (!rVar4.a() || this.f6360i.get() == uVar.f94b) {
                    rVar4.G(uVar.f93a);
                    break;
                } else {
                    uVar.f93a.a(f6348p);
                    rVar4.M();
                    break;
                }
                break;
            case 5:
                int i11 = message.arg1;
                y2.a aVar = (y2.a) message.obj;
                Iterator it2 = this.f6361j.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        r rVar5 = (r) it2.next();
                        rVar = rVar5.s() == i11 ? rVar5 : null;
                    }
                }
                if (rVar != null) {
                    if (aVar.b() == 13) {
                        String e10 = this.f6357f.e(aVar.b());
                        String c10 = aVar.c();
                        r.z(rVar, new Status(17, "Error resolution was canceled by the user, original error message: " + e10 + ": " + c10));
                        break;
                    } else {
                        r.z(rVar, f(r.x(rVar), aVar));
                        break;
                    }
                } else {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                    break;
                }
            case 6:
                if (this.f6356e.getApplicationContext() instanceof Application) {
                    a.c((Application) this.f6356e.getApplicationContext());
                    a.b().a(new m(this));
                    if (!a.b().e(true)) {
                        this.f6352a = 300000L;
                        break;
                    }
                }
                break;
            case 7:
                g((z2.e) message.obj);
                break;
            case 9:
                if (this.f6361j.containsKey(message.obj)) {
                    ((r) this.f6361j.get(message.obj)).L();
                    break;
                }
                break;
            case 10:
                for (a3.b bVar7 : this.f6364m) {
                    r rVar6 = (r) this.f6361j.remove(bVar7);
                    if (rVar6 != null) {
                        rVar6.M();
                    }
                }
                this.f6364m.clear();
                break;
            case 11:
                if (this.f6361j.containsKey(message.obj)) {
                    ((r) this.f6361j.get(message.obj)).N();
                    break;
                }
                break;
            case 12:
                if (this.f6361j.containsKey(message.obj)) {
                    ((r) this.f6361j.get(message.obj)).b();
                    break;
                }
                break;
            case 14:
                l lVar = (l) message.obj;
                a3.b a10 = lVar.a();
                if (this.f6361j.containsKey(a10)) {
                    boolean P = r.P((r) this.f6361j.get(a10), false);
                    b10 = lVar.b();
                    valueOf = Boolean.valueOf(P);
                } else {
                    b10 = lVar.b();
                    valueOf = Boolean.FALSE;
                }
                b10.c(valueOf);
                break;
            case 15:
                s sVar = (s) message.obj;
                Map map = this.f6361j;
                bVar = sVar.f6439a;
                if (map.containsKey(bVar)) {
                    Map map2 = this.f6361j;
                    bVar2 = sVar.f6439a;
                    r.C((r) map2.get(bVar2), sVar);
                    break;
                }
                break;
            case 16:
                s sVar2 = (s) message.obj;
                Map map3 = this.f6361j;
                bVar3 = sVar2.f6439a;
                if (map3.containsKey(bVar3)) {
                    Map map4 = this.f6361j;
                    bVar4 = sVar2.f6439a;
                    r.D((r) map4.get(bVar4), sVar2);
                    break;
                }
                break;
            case 17:
                i();
                break;
            case 18:
                x xVar = (x) message.obj;
                if (xVar.f6458c == 0) {
                    h().a(new b3.u(xVar.f6457b, Arrays.asList(xVar.f6456a)));
                    break;
                } else {
                    b3.u uVar2 = this.f6354c;
                    if (uVar2 != null) {
                        List c11 = uVar2.c();
                        if (uVar2.b() != xVar.f6457b || (c11 != null && c11.size() >= xVar.f6459d)) {
                            this.f6365n.removeMessages(17);
                            i();
                        } else {
                            this.f6354c.d(xVar.f6456a);
                        }
                    }
                    if (this.f6354c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(xVar.f6456a);
                        this.f6354c = new b3.u(xVar.f6457b, arrayList);
                        Handler handler2 = this.f6365n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), xVar.f6458c);
                        break;
                    }
                }
                break;
            case 19:
                this.f6353b = false;
                break;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
        return true;
    }

    public final int k() {
        return this.f6359h.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r s(a3.b bVar) {
        return (r) this.f6361j.get(bVar);
    }

    public final w3.l v(z2.e eVar, e eVar2, h hVar, Runnable runnable) {
        w3.m mVar = new w3.m();
        j(mVar, eVar2.e(), eVar);
        this.f6365n.sendMessage(this.f6365n.obtainMessage(8, new a3.u(new d0(new a3.v(eVar2, hVar, runnable), mVar), this.f6360i.get(), eVar)));
        return mVar.a();
    }

    public final w3.l w(z2.e eVar, c.a aVar, int i10) {
        w3.m mVar = new w3.m();
        j(mVar, i10, eVar);
        this.f6365n.sendMessage(this.f6365n.obtainMessage(13, new a3.u(new f0(aVar, mVar), this.f6360i.get(), eVar)));
        return mVar.a();
    }
}
