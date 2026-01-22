package b3;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public abstract class c<T extends IInterface> {

    /* renamed from: a  reason: collision with root package name */
    private int f5537a;

    /* renamed from: b  reason: collision with root package name */
    private long f5538b;

    /* renamed from: c  reason: collision with root package name */
    private long f5539c;

    /* renamed from: d  reason: collision with root package name */
    private int f5540d;

    /* renamed from: e  reason: collision with root package name */
    private long f5541e;

    /* renamed from: g  reason: collision with root package name */
    n1 f5543g;

    /* renamed from: h  reason: collision with root package name */
    private final Context f5544h;

    /* renamed from: i  reason: collision with root package name */
    private final Looper f5545i;

    /* renamed from: j  reason: collision with root package name */
    private final i f5546j;

    /* renamed from: k  reason: collision with root package name */
    private final y2.e f5547k;

    /* renamed from: l  reason: collision with root package name */
    final Handler f5548l;

    /* renamed from: o  reason: collision with root package name */
    private n f5551o;

    /* renamed from: p  reason: collision with root package name */
    protected InterfaceC0076c f5552p;

    /* renamed from: q  reason: collision with root package name */
    private IInterface f5553q;

    /* renamed from: s  reason: collision with root package name */
    private z0 f5555s;

    /* renamed from: u  reason: collision with root package name */
    private final a f5557u;

    /* renamed from: v  reason: collision with root package name */
    private final b f5558v;

    /* renamed from: w  reason: collision with root package name */
    private final int f5559w;

    /* renamed from: x  reason: collision with root package name */
    private final String f5560x;

    /* renamed from: y  reason: collision with root package name */
    private volatile String f5561y;
    private static final y2.c[] E = new y2.c[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    /* renamed from: f  reason: collision with root package name */
    private volatile String f5542f = null;

    /* renamed from: m  reason: collision with root package name */
    private final Object f5549m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private final Object f5550n = new Object();

    /* renamed from: r  reason: collision with root package name */
    private final ArrayList f5554r = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    private int f5556t = 1;

    /* renamed from: z  reason: collision with root package name */
    private y2.a f5562z = null;
    private boolean A = false;
    private volatile c1 B = null;
    protected AtomicInteger C = new AtomicInteger(0);

    /* loaded from: classes.dex */
    public interface a {
        void j(int i10);

        void l(Bundle bundle);
    }

    /* loaded from: classes.dex */
    public interface b {
        void g(y2.a aVar);
    }

    /* renamed from: b3.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0076c {
        void b(y2.a aVar);
    }

    /* loaded from: classes.dex */
    protected class d implements InterfaceC0076c {
        public d() {
        }

        @Override // b3.c.InterfaceC0076c
        public final void b(y2.a aVar) {
            if (aVar.f()) {
                c cVar = c.this;
                cVar.i(null, cVar.B());
            } else if (c.this.f5558v != null) {
                c.this.f5558v.g(aVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(Context context, Looper looper, i iVar, y2.e eVar, int i10, a aVar, b bVar, String str) {
        r.l(context, "Context must not be null");
        this.f5544h = context;
        r.l(looper, "Looper must not be null");
        this.f5545i = looper;
        r.l(iVar, "Supervisor must not be null");
        this.f5546j = iVar;
        r.l(eVar, "API availability must not be null");
        this.f5547k = eVar;
        this.f5548l = new w0(this, looper);
        this.f5559w = i10;
        this.f5557u = aVar;
        this.f5558v = bVar;
        this.f5560x = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void a0(c cVar, c1 c1Var) {
        cVar.B = c1Var;
        if (cVar.Q()) {
            f fVar = c1Var.f5568h;
            s.b().c(fVar == null ? null : fVar.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void b0(c cVar, int i10) {
        int i11;
        int i12;
        synchronized (cVar.f5549m) {
            i11 = cVar.f5556t;
        }
        if (i11 == 3) {
            cVar.A = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = cVar.f5548l;
        handler.sendMessage(handler.obtainMessage(i12, cVar.C.get(), 16));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean e0(c cVar, int i10, int i11, IInterface iInterface) {
        synchronized (cVar.f5549m) {
            if (cVar.f5556t != i10) {
                return false;
            }
            cVar.g0(i11, iInterface);
            return true;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        	at java.base/java.util.BitSet.or(BitSet.java:941)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:732)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:811)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    static /* bridge */ /* synthetic */ boolean f0(b3.c r2) {
        /*
            boolean r0 = r2.A
            r1 = 0
            if (r0 == 0) goto L6
            goto L24
        L6:
            java.lang.String r0 = r2.D()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L11
            goto L24
        L11:
            java.lang.String r0 = r2.A()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1c
            goto L24
        L1c:
            java.lang.String r2 = r2.D()     // Catch: java.lang.ClassNotFoundException -> L24
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L24
            r1 = 1
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.c.f0(b3.c):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i10, IInterface iInterface) {
        n1 n1Var;
        r.a((i10 == 4) == (iInterface != 0));
        synchronized (this.f5549m) {
            this.f5556t = i10;
            this.f5553q = iInterface;
            if (i10 == 1) {
                z0 z0Var = this.f5555s;
                if (z0Var != null) {
                    i iVar = this.f5546j;
                    String b10 = this.f5543g.b();
                    r.k(b10);
                    iVar.e(b10, this.f5543g.a(), 4225, z0Var, V(), this.f5543g.c());
                    this.f5555s = null;
                }
            } else if (i10 == 2 || i10 == 3) {
                z0 z0Var2 = this.f5555s;
                if (z0Var2 != null && (n1Var = this.f5543g) != null) {
                    String b11 = n1Var.b();
                    String a10 = n1Var.a();
                    Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + b11 + " on " + a10);
                    i iVar2 = this.f5546j;
                    String b12 = this.f5543g.b();
                    r.k(b12);
                    iVar2.e(b12, this.f5543g.a(), 4225, z0Var2, V(), this.f5543g.c());
                    this.C.incrementAndGet();
                }
                z0 z0Var3 = new z0(this, this.C.get());
                this.f5555s = z0Var3;
                n1 n1Var2 = (this.f5556t != 3 || A() == null) ? new n1(F(), E(), false, 4225, H()) : new n1(x().getPackageName(), A(), true, 4225, false);
                this.f5543g = n1Var2;
                if (n1Var2.c() && k() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f5543g.b())));
                }
                i iVar3 = this.f5546j;
                String b13 = this.f5543g.b();
                r.k(b13);
                if (!iVar3.f(new g1(b13, this.f5543g.a(), 4225, this.f5543g.c()), z0Var3, V(), v())) {
                    String b14 = this.f5543g.b();
                    String a11 = this.f5543g.a();
                    Log.w("GmsClient", "unable to connect to service: " + b14 + " on " + a11);
                    c0(16, null, this.C.get());
                }
            } else if (i10 == 4) {
                r.k(iInterface);
                J(iInterface);
            }
        }
    }

    protected String A() {
        return null;
    }

    protected Set<Scope> B() {
        return Collections.emptySet();
    }

    public final T C() {
        T t9;
        synchronized (this.f5549m) {
            if (this.f5556t == 5) {
                throw new DeadObjectException();
            }
            q();
            t9 = (T) this.f5553q;
            r.l(t9, "Client is connected but service is null");
        }
        return t9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String D();

    protected abstract String E();

    protected String F() {
        return "com.google.android.gms";
    }

    public f G() {
        c1 c1Var = this.B;
        if (c1Var == null) {
            return null;
        }
        return c1Var.f5568h;
    }

    protected boolean H() {
        return k() >= 211700000;
    }

    public boolean I() {
        return this.B != null;
    }

    protected void J(T t9) {
        this.f5539c = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K(y2.a aVar) {
        this.f5540d = aVar.b();
        this.f5541e = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void L(int i10) {
        this.f5537a = i10;
        this.f5538b = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M(int i10, IBinder iBinder, Bundle bundle, int i11) {
        this.f5548l.sendMessage(this.f5548l.obtainMessage(1, i11, -1, new a1(this, i10, iBinder, bundle)));
    }

    public boolean N() {
        return false;
    }

    public void O(String str) {
        this.f5561y = str;
    }

    public void P(int i10) {
        this.f5548l.sendMessage(this.f5548l.obtainMessage(6, this.C.get(), i10));
    }

    public boolean Q() {
        return false;
    }

    protected final String V() {
        String str = this.f5560x;
        return str == null ? this.f5544h.getClass().getName() : str;
    }

    public void b(String str) {
        this.f5542f = str;
        e();
    }

    public boolean c() {
        boolean z9;
        synchronized (this.f5549m) {
            int i10 = this.f5556t;
            z9 = true;
            if (i10 != 2 && i10 != 3) {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c0(int i10, Bundle bundle, int i11) {
        this.f5548l.sendMessage(this.f5548l.obtainMessage(7, i11, -1, new b1(this, i10, null)));
    }

    public String d() {
        n1 n1Var;
        if (!g() || (n1Var = this.f5543g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return n1Var.a();
    }

    public void e() {
        this.C.incrementAndGet();
        synchronized (this.f5554r) {
            int size = this.f5554r.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((x0) this.f5554r.get(i10)).d();
            }
            this.f5554r.clear();
        }
        synchronized (this.f5550n) {
            this.f5551o = null;
        }
        g0(1, null);
    }

    public boolean g() {
        boolean z9;
        synchronized (this.f5549m) {
            z9 = this.f5556t == 4;
        }
        return z9;
    }

    public void h(e eVar) {
        eVar.a();
    }

    public void i(k kVar, Set<Scope> set) {
        Bundle z9 = z();
        String str = this.f5561y;
        int i10 = y2.e.f16450a;
        Scope[] scopeArr = g.f5599s;
        Bundle bundle = new Bundle();
        int i11 = this.f5559w;
        y2.c[] cVarArr = g.f5600t;
        g gVar = new g(6, i11, i10, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        gVar.f5604h = this.f5544h.getPackageName();
        gVar.f5607k = z9;
        if (set != null) {
            gVar.f5606j = (Scope[]) set.toArray(new Scope[0]);
        }
        if (o()) {
            Account t9 = t();
            if (t9 == null) {
                t9 = new Account("<<default account>>", "com.google");
            }
            gVar.f5608l = t9;
            if (kVar != null) {
                gVar.f5605i = kVar.asBinder();
            }
        } else if (N()) {
            gVar.f5608l = t();
        }
        gVar.f5609m = E;
        gVar.f5610n = u();
        if (Q()) {
            gVar.f5613q = true;
        }
        try {
            synchronized (this.f5550n) {
                n nVar = this.f5551o;
                if (nVar != null) {
                    nVar.s1(new y0(this, this.C.get()), gVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            P(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.C.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.C.get());
        }
    }

    public boolean j() {
        return true;
    }

    public int k() {
        return y2.e.f16450a;
    }

    public void l(InterfaceC0076c interfaceC0076c) {
        r.l(interfaceC0076c, "Connection progress callbacks cannot be null.");
        this.f5552p = interfaceC0076c;
        g0(2, null);
    }

    public final y2.c[] m() {
        c1 c1Var = this.B;
        if (c1Var == null) {
            return null;
        }
        return c1Var.f5566f;
    }

    public String n() {
        return this.f5542f;
    }

    public boolean o() {
        return false;
    }

    protected final void q() {
        if (!g()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract T r(IBinder iBinder);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean s() {
        return false;
    }

    public Account t() {
        return null;
    }

    public y2.c[] u() {
        return E;
    }

    protected Executor v() {
        return null;
    }

    public Bundle w() {
        return null;
    }

    public final Context x() {
        return this.f5544h;
    }

    public int y() {
        return this.f5559w;
    }

    protected Bundle z() {
        return new Bundle();
    }
}
