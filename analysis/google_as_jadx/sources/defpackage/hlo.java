package defpackage;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: hlo  reason: default package */
/* loaded from: classes.dex */
public abstract class hlo {
    private static final hiv[] r = new hiv[0];
    hmf a;
    public final Context b;
    final Handler c;
    protected hlj f;
    public volatile String i;
    public hml n;
    public volatile ico o;
    public final pac p;
    public final pac q;
    private final hmb t;
    private IInterface u;
    private hlk v;
    private final int w;
    private final String x;
    private volatile String s = null;
    public final Object d = new Object();
    public final Object e = new Object();
    public final ArrayList g = new ArrayList();
    public int h = 1;
    public his j = null;
    public boolean k = false;
    public volatile hls l = null;
    protected final AtomicInteger m = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: protected */
    public hlo(Context context, Looper looper, hmb hmbVar, hiz hizVar, int i, pac pacVar, pac pacVar2, String str) {
        a.x(context, "Context must not be null");
        this.b = context;
        a.x(looper, "Looper must not be null");
        a.x(hmbVar, "Supervisor must not be null");
        this.t = hmbVar;
        a.x(hizVar, "API availability must not be null");
        this.c = new hlh(this, looper);
        this.w = i;
        this.q = pacVar;
        this.p = pacVar2;
        this.x = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i, IInterface iInterface) {
        boolean z;
        boolean z2;
        boolean z3;
        his hisVar;
        hmf hmfVar;
        if (i != 4) {
            z = false;
        } else {
            z = true;
        }
        if (iInterface == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z == z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        grx.i(z3);
        synchronized (this.d) {
            this.h = i;
            this.u = iInterface;
            Bundle bundle = null;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        grx.n(iInterface);
                        System.currentTimeMillis();
                    }
                } else {
                    hlk hlkVar = this.v;
                    if (hlkVar != null && (hmfVar = this.a) != null) {
                        Object obj = hmfVar.c;
                        Object obj2 = hmfVar.d;
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) obj) + " on " + ((String) obj2));
                        hmb hmbVar = this.t;
                        hmf hmfVar2 = this.a;
                        Object obj3 = hmfVar2.c;
                        Object obj4 = hmfVar2.d;
                        int i2 = hmfVar2.a;
                        B();
                        boolean z4 = this.a.b;
                        hmbVar.a((String) obj3, hlkVar, false);
                        this.m.incrementAndGet();
                    }
                    hlk hlkVar2 = new hlk(this, this.m.get());
                    this.v = hlkVar2;
                    hmf hmfVar3 = new hmf(s(), false);
                    this.a = hmfVar3;
                    boolean z5 = hmfVar3.b;
                    hmb hmbVar2 = this.t;
                    Object obj5 = hmfVar3.c;
                    Object obj6 = hmfVar3.d;
                    int i3 = hmfVar3.a;
                    B();
                    boolean z6 = this.a.b;
                    A();
                    hma hmaVar = new hma((String) obj5, false);
                    synchronized (hmbVar2.c) {
                        hmc hmcVar = (hmc) hmbVar2.c.get(hmaVar);
                        Executor executor = hmbVar2.g;
                        if (hmcVar == null) {
                            hmcVar = new hmc(hmbVar2, hmaVar);
                            hmcVar.d(hlkVar2, hlkVar2);
                            hisVar = hmc.c(hmcVar);
                            hmbVar2.c.put(hmaVar, hmcVar);
                        } else {
                            hmbVar2.e.removeMessages(0, hmaVar);
                            if (!hmcVar.a(hlkVar2)) {
                                hmcVar.d(hlkVar2, hlkVar2);
                                int i4 = hmcVar.b;
                                if (i4 != 1) {
                                    if (i4 == 2) {
                                        hisVar = hmc.c(hmcVar);
                                    }
                                } else {
                                    hlkVar2.onServiceConnected(hmcVar.f, hmcVar.d);
                                }
                                hisVar = null;
                            } else {
                                throw new IllegalStateException(a.aq(hmaVar.b, "Trying to bind a GmsServiceConnection that was already connected before.  config="));
                            }
                        }
                        if (hmcVar.c) {
                            hisVar = his.a;
                        } else if (hisVar == null) {
                            hisVar = new his(-1);
                        }
                    }
                    if (!hisVar.b()) {
                        hmf hmfVar4 = this.a;
                        Object obj7 = hmfVar4.c;
                        Object obj8 = hmfVar4.d;
                        Log.w("GmsClient", "unable to connect to service: " + ((String) obj7) + " on " + ((String) obj8));
                        int i5 = hisVar.c;
                        if (i5 == -1) {
                            i5 = 16;
                        }
                        if (hisVar.d != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", hisVar.d);
                        }
                        v(i5, bundle, this.m.get());
                    }
                }
            } else {
                hlk hlkVar3 = this.v;
                if (hlkVar3 != null) {
                    hmb hmbVar3 = this.t;
                    hmf hmfVar5 = this.a;
                    Object obj9 = hmfVar5.c;
                    Object obj10 = hmfVar5.d;
                    int i6 = hmfVar5.a;
                    B();
                    boolean z7 = this.a.b;
                    hmbVar3.a((String) obj9, hlkVar3, false);
                    this.v = null;
                }
            }
        }
    }

    protected void A() {
        throw null;
    }

    protected final void B() {
        if (this.x == null) {
            this.b.getClass().getName();
        }
    }

    public final String b() {
        return this.s;
    }

    public final void d(hlj hljVar) {
        this.f = hljVar;
        C(2, null);
    }

    public final void e(String str) {
        this.s = str;
        t();
    }

    public final boolean f() {
        boolean z;
        synchronized (this.d) {
            if (this.h == 4) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean g() {
        boolean z;
        synchronized (this.d) {
            int i = this.h;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public boolean h() {
        return false;
    }

    public final hiv[] i() {
        hls hlsVar = this.l;
        if (hlsVar == null) {
            return null;
        }
        return hlsVar.b;
    }

    public final void j() {
        if (f() && this.a != null) {
            return;
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    public final void l(hmh hmhVar, Set set) {
        String attributionTag;
        Bundle o = o();
        if (this.o == null) {
            attributionTag = this.i;
        } else {
            Object obj = this.o.a;
            if (obj == null) {
                attributionTag = this.i;
            } else {
                AttributionSource attributionSource = (AttributionSource) obj;
                if (attributionSource.getAttributionTag() == null) {
                    attributionTag = this.i;
                } else {
                    attributionTag = attributionSource.getAttributionTag();
                }
            }
        }
        String str = attributionTag;
        int i = this.w;
        int i2 = hiz.b;
        Scope[] scopeArr = hlx.a;
        Bundle bundle = new Bundle();
        hiv[] hivVarArr = hlx.b;
        hlx hlxVar = new hlx(6, i, i2, null, null, scopeArr, bundle, null, hivVarArr, hivVarArr, true, 0, false, str);
        hlxVar.f = this.b.getPackageName();
        hlxVar.i = o;
        if (set != null) {
            hlxVar.h = (Scope[]) set.toArray(new Scope[0]);
        }
        if (h()) {
            Account n = n();
            if (n == null) {
                n = new Account("<<default account>>", "com.google");
            }
            hlxVar.j = n;
            if (hmhVar != null) {
                hlxVar.g = hmhVar.a;
            }
        }
        hlxVar.k = y();
        hlxVar.l = x();
        try {
            try {
                synchronized (this.e) {
                    hml hmlVar = this.n;
                    if (hmlVar != null) {
                        hmk hmkVar = new hmk(this, this.m.get());
                        Parcel obtain = Parcel.obtain();
                        Parcel obtain2 = Parcel.obtain();
                        obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                        obtain.writeStrongBinder(hmkVar);
                        obtain.writeInt(1);
                        hly.a(hlxVar, obtain, 0);
                        hmlVar.a.transact(46, obtain, obtain2, 0);
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                u(8, null, null, this.m.get());
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            Handler handler = this.c;
            handler.sendMessage(handler.obtainMessage(6, this.m.get(), 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public final void m(pac pacVar) {
        ((hks) pacVar.a).h.k.post(new hkr(pacVar, 0));
    }

    public Account n() {
        throw null;
    }

    protected Bundle o() {
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract IInterface p(IBinder iBinder);

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.d) {
            if (this.h != 5) {
                if (f()) {
                    iInterface = this.u;
                    a.x(iInterface, "Client is connected but service is null");
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } else {
                throw new DeadObjectException();
            }
        }
        return iInterface;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String r();

    protected abstract String s();

    public final void t() {
        this.m.incrementAndGet();
        synchronized (this.g) {
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                ((hli) this.g.get(i)).e();
            }
            this.g.clear();
        }
        synchronized (this.e) {
            this.n = null;
        }
        C(1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.c.sendMessage(this.c.obtainMessage(1, i2, -1, new hlm(this, i, iBinder, bundle)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void v(int i, Bundle bundle, int i2) {
        this.c.sendMessage(this.c.obtainMessage(7, i2, -1, new hln(this, i, bundle)));
    }

    public final boolean w(int i, int i2, IInterface iInterface) {
        synchronized (this.d) {
            if (this.h != i) {
                return false;
            }
            C(i2, iInterface);
            return true;
        }
    }

    public hiv[] x() {
        return r;
    }

    public hiv[] y() {
        throw null;
    }

    public final void k() {
    }
}
