package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hks  reason: default package */
/* loaded from: classes.dex */
public final class hks implements hjs, hjt {
    public final hjo b;
    public final hki c;
    public final int e;
    public boolean f;
    public final /* synthetic */ hkw h;
    public final icq i;
    private final hle k;
    public final Queue a = new LinkedList();
    private final Set j = new HashSet();
    public final Map d = new HashMap();
    public final List g = new ArrayList();
    private his l = null;

    public hks(hkw hkwVar, hjr hjrVar) {
        this.h = hkwVar;
        Looper looper = hkwVar.k.getLooper();
        hlq a = hjrVar.a().a();
        hjo b = ((hie) hjrVar.h.b).b(hjrVar.a, looper, a, hjrVar.c, this, this);
        ico icoVar = hjrVar.g;
        if (icoVar != null) {
            ((hlo) b).o = icoVar;
        } else {
            String str = hjrVar.b;
            if (str != null) {
                ((hlo) b).i = str;
            }
        }
        this.b = b;
        this.c = hjrVar.d;
        this.i = new icq((char[]) null);
        this.e = hjrVar.e;
        if (b.h()) {
            this.k = new hle(hkwVar.e, hkwVar.k, hjrVar.a().a());
        } else {
            this.k = null;
        }
    }

    private final Status q(his hisVar) {
        return hkw.a(this.c, hisVar);
    }

    private final void r(his hisVar) {
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            hie hieVar = (hie) it.next();
            if (a.m(hisVar, his.a)) {
                this.b.j();
            }
            throw null;
        }
        this.j.clear();
    }

    private final void s(Status status, Exception exc, boolean z) {
        boolean z2;
        grx.k(this.h.k);
        boolean z3 = false;
        if (status != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (exc == null) {
            z3 = true;
        }
        if (z2 != z3) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                hkh hkhVar = (hkh) it.next();
                if (!z || hkhVar.c == 2) {
                    if (status != null) {
                        hkhVar.d(status);
                    } else {
                        hkhVar.e(exc);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    private final void t(hkh hkhVar) {
        hkhVar.g(this.i, p());
        try {
            hkhVar.f(this);
        } catch (DeadObjectException unused) {
            a(1);
            this.b.e("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final boolean u(hkh hkhVar) {
        hiv hivVar;
        if (!(hkhVar instanceof hkd)) {
            t(hkhVar);
            return true;
        }
        hkd hkdVar = (hkd) hkhVar;
        hiv[] b = hkdVar.b(this);
        if (b != null) {
            hiv[] i = this.b.i();
            if (i == null) {
                i = new hiv[0];
            }
            pt ptVar = new pt(i.length);
            for (hiv hivVar2 : i) {
                ptVar.put(hivVar2.a, Long.valueOf(hivVar2.a()));
            }
            for (int i2 = 0; i2 <= 0; i2++) {
                hivVar = b[i2];
                Long l = (Long) ptVar.get(hivVar.a);
                if (l == null || l.longValue() < hivVar.a()) {
                    break;
                }
            }
        }
        hivVar = null;
        if (hivVar == null) {
            t(hkhVar);
            return true;
        }
        Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + hivVar.a + ", " + hivVar.a() + ").");
        if (this.h.l && hkdVar.a(this)) {
            hkt hktVar = new hkt(this.c, hivVar);
            int indexOf = this.g.indexOf(hktVar);
            if (indexOf >= 0) {
                hkt hktVar2 = (hkt) this.g.get(indexOf);
                this.h.k.removeMessages(15, hktVar2);
                Handler handler = this.h.k;
                handler.sendMessageDelayed(Message.obtain(handler, 15, hktVar2), 5000L);
            } else {
                this.g.add(hktVar);
                Handler handler2 = this.h.k;
                handler2.sendMessageDelayed(Message.obtain(handler2, 15, hktVar), 5000L);
                Handler handler3 = this.h.k;
                handler3.sendMessageDelayed(Message.obtain(handler3, 16, hktVar), 120000L);
                his hisVar = new his(2, null);
                v();
                this.h.d(hisVar, this.e);
            }
            return false;
        }
        hkdVar.e(new hkc(hivVar));
        return true;
    }

    private static final void v() {
        synchronized (hkw.c) {
        }
    }

    @Override // defpackage.hkn
    public final void a(int i) {
        if (Looper.myLooper() == this.h.k.getLooper()) {
            k(i);
            return;
        }
        hkw hkwVar = this.h;
        hkwVar.k.post(new hkq(this, i));
    }

    @Override // defpackage.hkn
    public final void b() {
        if (Looper.myLooper() == this.h.k.getLooper()) {
            h();
            return;
        }
        hkw hkwVar = this.h;
        hkwVar.k.post(new hkr(this, 1));
    }

    public final void c() {
        grx.k(this.h.k);
        this.l = null;
    }

    public final void d() {
        int i;
        grx.k(this.h.k);
        if (!this.b.f() && !this.b.g()) {
            try {
                hkw hkwVar = this.h;
                hmg hmgVar = hkwVar.g;
                Context context = hkwVar.e;
                hjo hjoVar = this.b;
                grx.n(context);
                grx.n(hjoVar);
                hjoVar.k();
                int a = hjoVar.a();
                synchronized (hmgVar.a) {
                    i = ((SparseIntArray) hmgVar.a).get(a, -1);
                }
                if (i == -1) {
                    synchronized (hmgVar.a) {
                        i = 0;
                        int i2 = 0;
                        while (true) {
                            if (i2 < ((SparseIntArray) hmgVar.a).size()) {
                                int keyAt = ((SparseIntArray) hmgVar.a).keyAt(i2);
                                if (keyAt > a && ((SparseIntArray) hmgVar.a).get(keyAt) == 0) {
                                    break;
                                }
                                i2++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (i == -1) {
                            i = ((hiz) hmgVar.b).c(context, a);
                        }
                        ((SparseIntArray) hmgVar.a).put(a, i);
                    }
                }
                if (i != 0) {
                    his hisVar = new his(i, null);
                    Log.w("GoogleApiManager", "The service for " + this.b.getClass().getName() + " is not available: " + hisVar.toString());
                    i(hisVar);
                    return;
                }
                hkw hkwVar2 = this.h;
                hjo hjoVar2 = this.b;
                hkv hkvVar = new hkv(hkwVar2, hjoVar2, this.c);
                if (hjoVar2.h()) {
                    hle hleVar = this.k;
                    grx.n(hleVar);
                    hor horVar = hleVar.e;
                    if (horVar != null) {
                        horVar.t();
                    }
                    hleVar.d.g = Integer.valueOf(System.identityHashCode(hleVar));
                    hie hieVar = hleVar.g;
                    Context context2 = hleVar.a;
                    Handler handler = hleVar.b;
                    hlq hlqVar = hleVar.d;
                    hleVar.e = (hor) hieVar.b(context2, handler.getLooper(), hlqVar, hlqVar.f, hleVar, hleVar);
                    hleVar.f = hkvVar;
                    Set set = hleVar.c;
                    if (set != null && !set.isEmpty()) {
                        hor horVar2 = hleVar.e;
                        horVar2.d(new hll(horVar2));
                    } else {
                        hleVar.b.post(new hlc(hleVar));
                    }
                }
                try {
                    this.b.d(hkvVar);
                } catch (SecurityException e) {
                    j(new his(10), e);
                }
            } catch (IllegalStateException e2) {
                j(new his(10), e2);
            }
        }
    }

    public final void e(hkh hkhVar) {
        grx.k(this.h.k);
        if (this.b.f()) {
            if (u(hkhVar)) {
                m();
                return;
            } else {
                this.a.add(hkhVar);
                return;
            }
        }
        this.a.add(hkhVar);
        his hisVar = this.l;
        if (hisVar != null && hisVar.a()) {
            i(hisVar);
        } else {
            d();
        }
    }

    public final void f(Status status) {
        grx.k(this.h.k);
        s(status, null, false);
    }

    public final void g() {
        ArrayList arrayList = new ArrayList(this.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hkh hkhVar = (hkh) arrayList.get(i);
            if (this.b.f()) {
                if (u(hkhVar)) {
                    this.a.remove(hkhVar);
                }
            } else {
                return;
            }
        }
    }

    public final void h() {
        c();
        r(his.a);
        o();
        Iterator it = this.d.values().iterator();
        if (!it.hasNext()) {
            g();
            m();
            return;
        }
        Object obj = ((icq) it.next()).b;
        throw null;
    }

    @Override // defpackage.hkz
    public final void i(his hisVar) {
        j(hisVar, null);
    }

    public final void j(his hisVar, Exception exc) {
        hor horVar;
        grx.k(this.h.k);
        hle hleVar = this.k;
        if (hleVar != null && (horVar = hleVar.e) != null) {
            horVar.t();
        }
        c();
        this.h.g.a();
        r(hisVar);
        if ((this.b instanceof hmy) && hisVar.c != 24) {
            Handler handler = this.h.k;
            handler.sendMessageDelayed(handler.obtainMessage(19), 300000L);
        }
        int i = hisVar.c;
        if (i != 4) {
            if (i == 25) {
                f(q(hisVar));
                return;
            } else if (this.a.isEmpty()) {
                this.l = hisVar;
                return;
            } else if (exc != null) {
                grx.k(this.h.k);
                s(null, exc, false);
                return;
            } else if (!this.h.l) {
                f(q(hisVar));
                return;
            } else {
                s(q(hisVar), null, true);
                if (!this.a.isEmpty()) {
                    v();
                    if (!this.h.d(hisVar, this.e)) {
                        if (hisVar.c == 18) {
                            this.f = true;
                        }
                        if (this.f) {
                            hkw hkwVar = this.h;
                            hki hkiVar = this.c;
                            Handler handler2 = hkwVar.k;
                            handler2.sendMessageDelayed(Message.obtain(handler2, 9, hkiVar), 5000L);
                            return;
                        }
                        f(q(hisVar));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        f(hkw.b);
    }

    public final void k(int i) {
        c();
        this.f = true;
        String b = this.b.b();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (b != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(b);
        }
        this.i.e(true, new Status(20, sb.toString()));
        hkw hkwVar = this.h;
        hki hkiVar = this.c;
        Handler handler = hkwVar.k;
        handler.sendMessageDelayed(Message.obtain(handler, 9, hkiVar), 5000L);
        hkw hkwVar2 = this.h;
        hki hkiVar2 = this.c;
        Handler handler2 = hkwVar2.k;
        handler2.sendMessageDelayed(Message.obtain(handler2, 11, hkiVar2), 120000L);
        this.h.g.a();
        Iterator it = this.d.values().iterator();
        if (!it.hasNext()) {
            return;
        }
        Object obj = ((icq) it.next()).a;
        throw null;
    }

    public final void l(his hisVar) {
        grx.k(this.h.k);
        hjo hjoVar = this.b;
        String name = hjoVar.getClass().getName();
        String valueOf = String.valueOf(hisVar);
        hjoVar.e("onSignInFailed for " + name + " with " + valueOf);
        i(hisVar);
    }

    public final void m() {
        this.h.k.removeMessages(12, this.c);
        hkw hkwVar = this.h;
        Handler handler = hkwVar.k;
        handler.sendMessageDelayed(handler.obtainMessage(12, this.c), hkwVar.d);
    }

    public final void n() {
        grx.k(this.h.k);
        f(hkw.a);
        this.i.e(false, hkw.a);
        for (hkx hkxVar : (hkx[]) this.d.keySet().toArray(new hkx[0])) {
            e(new hkg(hkxVar, new ico((char[]) null)));
        }
        r(new his(4));
        if (this.b.f()) {
            this.b.m(new pac(this, null));
        }
    }

    public final void o() {
        if (this.f) {
            hkw hkwVar = this.h;
            hkwVar.k.removeMessages(11, this.c);
            hkw hkwVar2 = this.h;
            hkwVar2.k.removeMessages(9, this.c);
            this.f = false;
        }
    }

    public final boolean p() {
        return this.b.h();
    }
}
