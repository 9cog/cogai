package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.c;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import z2.a;
import z2.f;
/* loaded from: classes.dex */
public final class r implements f.a, f.b {

    /* renamed from: g */
    private final a.f f6427g;

    /* renamed from: h */
    private final a3.b f6428h;

    /* renamed from: i */
    private final j f6429i;

    /* renamed from: l */
    private final int f6432l;

    /* renamed from: m */
    private final a3.c0 f6433m;

    /* renamed from: n */
    private boolean f6434n;

    /* renamed from: r */
    final /* synthetic */ b f6438r;

    /* renamed from: f */
    private final Queue f6426f = new LinkedList();

    /* renamed from: j */
    private final Set f6430j = new HashSet();

    /* renamed from: k */
    private final Map f6431k = new HashMap();

    /* renamed from: o */
    private final List f6435o = new ArrayList();

    /* renamed from: p */
    private y2.a f6436p = null;

    /* renamed from: q */
    private int f6437q = 0;

    public r(b bVar, z2.e eVar) {
        Handler handler;
        Context context;
        Handler handler2;
        this.f6438r = bVar;
        handler = bVar.f6365n;
        a.f r9 = eVar.r(handler.getLooper(), this);
        this.f6427g = r9;
        this.f6428h = eVar.n();
        this.f6429i = new j();
        this.f6432l = eVar.q();
        if (!r9.o()) {
            this.f6433m = null;
            return;
        }
        context = bVar.f6356e;
        handler2 = bVar.f6365n;
        this.f6433m = eVar.s(context, handler2);
    }

    public static /* bridge */ /* synthetic */ void C(r rVar, s sVar) {
        if (rVar.f6435o.contains(sVar) && !rVar.f6434n) {
            if (rVar.f6427g.g()) {
                rVar.h();
            } else {
                rVar.F();
            }
        }
    }

    public static /* bridge */ /* synthetic */ void D(r rVar, s sVar) {
        Handler handler;
        Handler handler2;
        y2.c cVar;
        y2.c[] g10;
        if (rVar.f6435o.remove(sVar)) {
            handler = rVar.f6438r.f6365n;
            handler.removeMessages(15, sVar);
            handler2 = rVar.f6438r.f6365n;
            handler2.removeMessages(16, sVar);
            cVar = sVar.f6440b;
            ArrayList arrayList = new ArrayList(rVar.f6426f.size());
            for (g0 g0Var : rVar.f6426f) {
                if ((g0Var instanceof a3.r) && (g10 = ((a3.r) g0Var).g(rVar)) != null && h3.a.b(g10, cVar)) {
                    arrayList.add(g0Var);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                g0 g0Var2 = (g0) arrayList.get(i10);
                rVar.f6426f.remove(g0Var2);
                g0Var2.b(new z2.n(cVar));
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean P(r rVar, boolean z9) {
        return rVar.r(false);
    }

    private final y2.c c(y2.c[] cVarArr) {
        if (cVarArr != null && cVarArr.length != 0) {
            y2.c[] m10 = this.f6427g.m();
            if (m10 == null) {
                m10 = new y2.c[0];
            }
            l0.a aVar = new l0.a(m10.length);
            for (y2.c cVar : m10) {
                aVar.put(cVar.b(), Long.valueOf(cVar.c()));
            }
            for (y2.c cVar2 : cVarArr) {
                Long l10 = (Long) aVar.get(cVar2.b());
                if (l10 == null || l10.longValue() < cVar2.c()) {
                    return cVar2;
                }
            }
        }
        return null;
    }

    private final void d(y2.a aVar) {
        for (a3.e0 e0Var : this.f6430j) {
            e0Var.b(this.f6428h, aVar, b3.q.a(aVar, y2.a.f16435i) ? this.f6427g.d() : null);
        }
        this.f6430j.clear();
    }

    public final void e(Status status) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z9) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f6426f.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            if (!z9 || g0Var.f6399a == 2) {
                if (status != null) {
                    g0Var.a(status);
                } else {
                    g0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void h() {
        ArrayList arrayList = new ArrayList(this.f6426f);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            g0 g0Var = (g0) arrayList.get(i10);
            if (!this.f6427g.g()) {
                return;
            }
            if (p(g0Var)) {
                this.f6426f.remove(g0Var);
            }
        }
    }

    public final void i() {
        E();
        d(y2.a.f16435i);
        o();
        Iterator it = this.f6431k.values().iterator();
        while (it.hasNext()) {
            a3.v vVar = (a3.v) it.next();
            if (c(vVar.f96a.c()) == null) {
                try {
                    vVar.f96a.d(this.f6427g, new w3.m<>());
                } catch (DeadObjectException unused) {
                    j(3);
                    this.f6427g.b("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                }
            }
            it.remove();
        }
        h();
        m();
    }

    public final void k(int i10) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        b3.j0 j0Var;
        E();
        this.f6434n = true;
        this.f6429i.c(i10, this.f6427g.n());
        a3.b bVar = this.f6428h;
        b bVar2 = this.f6438r;
        handler = bVar2.f6365n;
        handler2 = bVar2.f6365n;
        handler.sendMessageDelayed(Message.obtain(handler2, 9, bVar), 5000L);
        a3.b bVar3 = this.f6428h;
        b bVar4 = this.f6438r;
        handler3 = bVar4.f6365n;
        handler4 = bVar4.f6365n;
        handler3.sendMessageDelayed(Message.obtain(handler4, 11, bVar3), 120000L);
        j0Var = this.f6438r.f6358g;
        j0Var.c();
        for (a3.v vVar : this.f6431k.values()) {
            vVar.f98c.run();
        }
    }

    private final void m() {
        Handler handler;
        Handler handler2;
        Handler handler3;
        long j10;
        a3.b bVar = this.f6428h;
        handler = this.f6438r.f6365n;
        handler.removeMessages(12, bVar);
        a3.b bVar2 = this.f6428h;
        b bVar3 = this.f6438r;
        handler2 = bVar3.f6365n;
        handler3 = bVar3.f6365n;
        Message obtainMessage = handler3.obtainMessage(12, bVar2);
        j10 = this.f6438r.f6352a;
        handler2.sendMessageDelayed(obtainMessage, j10);
    }

    private final void n(g0 g0Var) {
        g0Var.d(this.f6429i, a());
        try {
            g0Var.c(this);
        } catch (DeadObjectException unused) {
            j(1);
            this.f6427g.b("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        Handler handler;
        Handler handler2;
        if (this.f6434n) {
            b bVar = this.f6438r;
            a3.b bVar2 = this.f6428h;
            handler = bVar.f6365n;
            handler.removeMessages(11, bVar2);
            b bVar3 = this.f6438r;
            a3.b bVar4 = this.f6428h;
            handler2 = bVar3.f6365n;
            handler2.removeMessages(9, bVar4);
            this.f6434n = false;
        }
    }

    private final boolean p(g0 g0Var) {
        boolean z9;
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        Handler handler5;
        Handler handler6;
        Handler handler7;
        if (!(g0Var instanceof a3.r)) {
            n(g0Var);
            return true;
        }
        a3.r rVar = (a3.r) g0Var;
        y2.c c10 = c(rVar.g(this));
        if (c10 == null) {
            n(g0Var);
            return true;
        }
        String name = this.f6427g.getClass().getName();
        String b10 = c10.b();
        long c11 = c10.c();
        Log.w("GoogleApiManager", name + " could not execute call because it requires feature (" + b10 + ", " + c11 + ").");
        z9 = this.f6438r.f6366o;
        if (!z9 || !rVar.f(this)) {
            rVar.b(new z2.n(c10));
            return true;
        }
        s sVar = new s(this.f6428h, c10, null);
        int indexOf = this.f6435o.indexOf(sVar);
        if (indexOf >= 0) {
            s sVar2 = (s) this.f6435o.get(indexOf);
            handler5 = this.f6438r.f6365n;
            handler5.removeMessages(15, sVar2);
            b bVar = this.f6438r;
            handler6 = bVar.f6365n;
            handler7 = bVar.f6365n;
            handler6.sendMessageDelayed(Message.obtain(handler7, 15, sVar2), 5000L);
            return false;
        }
        this.f6435o.add(sVar);
        b bVar2 = this.f6438r;
        handler = bVar2.f6365n;
        handler2 = bVar2.f6365n;
        handler.sendMessageDelayed(Message.obtain(handler2, 15, sVar), 5000L);
        b bVar3 = this.f6438r;
        handler3 = bVar3.f6365n;
        handler4 = bVar3.f6365n;
        handler3.sendMessageDelayed(Message.obtain(handler4, 16, sVar), 120000L);
        y2.a aVar = new y2.a(2, null);
        if (q(aVar)) {
            return false;
        }
        this.f6438r.e(aVar, this.f6432l);
        return false;
    }

    private final boolean q(y2.a aVar) {
        Object obj;
        k kVar;
        Set set;
        k kVar2;
        obj = b.f6350r;
        synchronized (obj) {
            b bVar = this.f6438r;
            kVar = bVar.f6362k;
            if (kVar != null) {
                set = bVar.f6363l;
                if (set.contains(this.f6428h)) {
                    kVar2 = this.f6438r.f6362k;
                    kVar2.s(aVar, this.f6432l);
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean r(boolean z9) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if (this.f6427g.g() && this.f6431k.isEmpty()) {
            if (!this.f6429i.e()) {
                this.f6427g.b("Timing out service connection.");
                return true;
            } else if (z9) {
                m();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ a3.b x(r rVar) {
        return rVar.f6428h;
    }

    public static /* bridge */ /* synthetic */ void z(r rVar, Status status) {
        rVar.e(status);
    }

    public final void E() {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        this.f6436p = null;
    }

    public final void F() {
        Handler handler;
        y2.a aVar;
        b3.j0 j0Var;
        Context context;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if (this.f6427g.g() || this.f6427g.c()) {
            return;
        }
        try {
            b bVar = this.f6438r;
            j0Var = bVar.f6358g;
            context = bVar.f6356e;
            int b10 = j0Var.b(context, this.f6427g);
            if (b10 != 0) {
                y2.a aVar2 = new y2.a(b10, null);
                String name = this.f6427g.getClass().getName();
                String obj = aVar2.toString();
                Log.w("GoogleApiManager", "The service for " + name + " is not available: " + obj);
                I(aVar2, null);
                return;
            }
            b bVar2 = this.f6438r;
            a.f fVar = this.f6427g;
            u uVar = new u(bVar2, fVar, this.f6428h);
            if (fVar.o()) {
                ((a3.c0) b3.r.k(this.f6433m)).J1(uVar);
            }
            try {
                this.f6427g.l(uVar);
            } catch (SecurityException e10) {
                e = e10;
                aVar = new y2.a(10);
                I(aVar, e);
            }
        } catch (IllegalStateException e11) {
            e = e11;
            aVar = new y2.a(10);
        }
    }

    public final void G(g0 g0Var) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if (this.f6427g.g()) {
            if (p(g0Var)) {
                m();
                return;
            } else {
                this.f6426f.add(g0Var);
                return;
            }
        }
        this.f6426f.add(g0Var);
        y2.a aVar = this.f6436p;
        if (aVar == null || !aVar.e()) {
            F();
        } else {
            I(this.f6436p, null);
        }
    }

    public final void H() {
        this.f6437q++;
    }

    public final void I(y2.a aVar, Exception exc) {
        Handler handler;
        b3.j0 j0Var;
        boolean z9;
        Status f10;
        Status f11;
        Status f12;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        Status status;
        Handler handler5;
        Handler handler6;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        a3.c0 c0Var = this.f6433m;
        if (c0Var != null) {
            c0Var.K1();
        }
        E();
        j0Var = this.f6438r.f6358g;
        j0Var.c();
        d(aVar);
        if ((this.f6427g instanceof d3.e) && aVar.b() != 24) {
            this.f6438r.f6353b = true;
            b bVar = this.f6438r;
            handler5 = bVar.f6365n;
            handler6 = bVar.f6365n;
            handler5.sendMessageDelayed(handler6.obtainMessage(19), 300000L);
        }
        if (aVar.b() == 4) {
            status = b.f6349q;
            e(status);
        } else if (this.f6426f.isEmpty()) {
            this.f6436p = aVar;
        } else if (exc != null) {
            handler4 = this.f6438r.f6365n;
            b3.r.d(handler4);
            f(null, exc, false);
        } else {
            z9 = this.f6438r.f6366o;
            if (!z9) {
                f10 = b.f(this.f6428h, aVar);
                e(f10);
                return;
            }
            f11 = b.f(this.f6428h, aVar);
            f(f11, null, true);
            if (this.f6426f.isEmpty() || q(aVar) || this.f6438r.e(aVar, this.f6432l)) {
                return;
            }
            if (aVar.b() == 18) {
                this.f6434n = true;
            }
            if (!this.f6434n) {
                f12 = b.f(this.f6428h, aVar);
                e(f12);
                return;
            }
            b bVar2 = this.f6438r;
            a3.b bVar3 = this.f6428h;
            handler2 = bVar2.f6365n;
            handler3 = bVar2.f6365n;
            handler2.sendMessageDelayed(Message.obtain(handler3, 9, bVar3), 5000L);
        }
    }

    public final void J(y2.a aVar) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        a.f fVar = this.f6427g;
        String name = fVar.getClass().getName();
        String valueOf = String.valueOf(aVar);
        fVar.b("onSignInFailed for " + name + " with " + valueOf);
        I(aVar, null);
    }

    public final void K(a3.e0 e0Var) {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        this.f6430j.add(e0Var);
    }

    public final void L() {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if (this.f6434n) {
            F();
        }
    }

    public final void M() {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        e(b.f6348p);
        this.f6429i.d();
        for (c.a aVar : (c.a[]) this.f6431k.keySet().toArray(new c.a[0])) {
            G(new f0(aVar, new w3.m()));
        }
        d(new y2.a(4));
        if (this.f6427g.g()) {
            this.f6427g.h(new q(this));
        }
    }

    public final void N() {
        Handler handler;
        y2.d dVar;
        Context context;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        if (this.f6434n) {
            o();
            b bVar = this.f6438r;
            dVar = bVar.f6357f;
            context = bVar.f6356e;
            e(dVar.g(context) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f6427g.b("Timing out connection while resuming.");
        }
    }

    public final boolean Q() {
        return this.f6427g.g();
    }

    public final boolean a() {
        return this.f6427g.o();
    }

    @ResultIgnorabilityUnspecified
    public final boolean b() {
        return r(true);
    }

    @Override // a3.h
    public final void g(y2.a aVar) {
        I(aVar, null);
    }

    @Override // a3.c
    public final void j(int i10) {
        Handler handler;
        Handler handler2;
        b bVar = this.f6438r;
        Looper myLooper = Looper.myLooper();
        handler = bVar.f6365n;
        if (myLooper == handler.getLooper()) {
            k(i10);
            return;
        }
        handler2 = this.f6438r.f6365n;
        handler2.post(new o(this, i10));
    }

    @Override // a3.c
    public final void l(Bundle bundle) {
        Handler handler;
        Handler handler2;
        b bVar = this.f6438r;
        Looper myLooper = Looper.myLooper();
        handler = bVar.f6365n;
        if (myLooper == handler.getLooper()) {
            i();
            return;
        }
        handler2 = this.f6438r.f6365n;
        handler2.post(new n(this));
    }

    public final int s() {
        return this.f6432l;
    }

    public final int t() {
        return this.f6437q;
    }

    public final y2.a u() {
        Handler handler;
        handler = this.f6438r.f6365n;
        b3.r.d(handler);
        return this.f6436p;
    }

    public final a.f w() {
        return this.f6427g;
    }

    public final Map y() {
        return this.f6431k;
    }
}
