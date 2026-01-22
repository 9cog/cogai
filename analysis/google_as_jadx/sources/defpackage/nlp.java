package defpackage;

import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nlp  reason: default package */
/* loaded from: classes.dex */
public abstract class nlp implements IBinder.DeathRecipient, nmd {
    public static final Logger e = Logger.getLogger(nlp.class.getName());
    public static final nfr f = new nfr("internal:remote-uid");
    public static final nfr g = new nfr("internal:server-authority");
    public static final nfr h = new nfr("internal:inbound-parcelable-policy");
    private final nud a;
    private final nho b;
    public final ScheduledExecutorService i;
    protected nfs k;
    protected nkf l;
    public nmm m;
    private long p;
    private final LinkedHashSet d = new LinkedHashSet();
    private int q = 1;
    private final nme c = new nme(this);
    protected final ConcurrentHashMap j = new ConcurrentHashMap();
    private final nlx n = new nlx();
    private final AtomicLong o = new AtomicLong();

    public nlp(nud nudVar, nfs nfsVar, nho nhoVar) {
        this.a = nudVar;
        this.k = nfsVar;
        this.b = nhoVar;
        this.i = (ScheduledExecutorService) nudVar.a();
    }

    private static nkf b(RemoteException remoteException) {
        if (!(remoteException instanceof DeadObjectException) && !(remoteException instanceof TransactionTooLargeException)) {
            return nkf.j.e(remoteException);
        }
        return nkf.k.e(remoteException);
    }

    private final void e() {
        nmm nmmVar = this.m;
        if (nmmVar != null) {
            try {
                nmmVar.b.unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
            try {
                nmq c = nmq.c();
                c.a().writeInt(0);
                this.m.a(2, c);
                c.close();
            } catch (RemoteException unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean A(int i) {
        if (this.q == i) {
            return true;
        }
        return false;
    }

    protected nmc C(int i) {
        return null;
    }

    @Override // defpackage.nmd
    public final boolean a(int i, Parcel parcel) {
        nmq c;
        boolean z;
        nmp nmpVar;
        nxu nxuVar;
        try {
            if (i < 1001) {
                synchronized (this) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        return false;
                                    }
                                    g(parcel);
                                } else {
                                    int readInt = parcel.readInt();
                                    if (this.q == 3) {
                                        try {
                                            c = nmq.c();
                                            try {
                                                c.a().writeInt(readInt);
                                                this.m.a(5, c);
                                                c.close();
                                            } finally {
                                            }
                                        } catch (RemoteException unused) {
                                        }
                                    }
                                }
                            } else if (this.n.a(parcel.readLong())) {
                                e.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "handleAcknowledgedBytes", "handleAcknowledgedBytes: Transmit Window No-Longer Full. Unblock calls: ".concat(toString()));
                                this.d.addAll(this.j.keySet());
                                Iterator it = this.d.iterator();
                                while (w() && it.hasNext()) {
                                    nmc nmcVar = (nmc) this.j.get(it.next());
                                    it.remove();
                                    if (nmcVar != null) {
                                        synchronized (nmcVar) {
                                            nmpVar = nmcVar.e;
                                            nxuVar = nmcVar.g;
                                        }
                                        if (nxuVar != null) {
                                            nxuVar.e();
                                        }
                                        if (nmpVar != null) {
                                            try {
                                                synchronized (nmpVar) {
                                                    nmpVar.g();
                                                }
                                            } catch (nkg e2) {
                                                synchronized (nmcVar) {
                                                    nmcVar.h(e2.a);
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        } else {
                            u(nkf.k.f("transport shutdown by peer"), true);
                        }
                    } else {
                        h(parcel);
                    }
                }
            } else {
                int dataSize = parcel.dataSize();
                ConcurrentHashMap concurrentHashMap = this.j;
                Integer valueOf = Integer.valueOf(i);
                nmc nmcVar2 = (nmc) concurrentHashMap.get(valueOf);
                if (nmcVar2 == null) {
                    synchronized (this) {
                        if (!x() && (nmcVar2 = C(i)) != null) {
                            nmc nmcVar3 = (nmc) this.j.put(valueOf, nmcVar2);
                            if (nmcVar3 == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hgz.U(z, "impossible appearance of %s", nmcVar3);
                        }
                    }
                }
                if (nmcVar2 != null) {
                    nmcVar2.k(parcel);
                }
                if (this.o.addAndGet(dataSize) - this.p > 16384) {
                    synchronized (this) {
                        nmm nmmVar = this.m;
                        hgz.at(nmmVar);
                        long j = this.o.get();
                        this.p = j;
                        try {
                            c = nmq.c();
                            try {
                                c.a().writeLong(j);
                                nmmVar.a(3, c);
                                c.close();
                            } finally {
                            }
                        } catch (RemoteException e3) {
                            u(b(e3), true);
                        }
                    }
                }
            }
            return true;
        } catch (RuntimeException e4) {
            e.logp(Level.SEVERE, "io.grpc.binder.internal.BinderTransport", "handleTransaction", a.ak(i, "Terminating transport for uncaught Exception in transaction "), (Throwable) e4);
            synchronized (this) {
                u(nkf.j.e(e4), true);
                return false;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final synchronized void binderDied() {
        u(nkf.k.f("Peer process crashed, exited or was killed (binderDied)"), true);
    }

    public final nho c() {
        return this.b;
    }

    public abstract void i(nkf nkfVar);

    public abstract void j();

    public void n() {
        this.a.b(this.i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q(nmc nmcVar) {
        v(nmcVar.d);
    }

    public final ScheduledExecutorService r() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s(nmm nmmVar) {
        try {
            nmq c = nmq.c();
            c.a().writeInt(1);
            c.a().writeStrongBinder(this.c);
            nmmVar.a(1, c);
            c.close();
        } catch (RemoteException e2) {
            u(b(e2), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t(int i, nmq nmqVar) {
        int dataSize = nmqVar.a().dataSize();
        try {
            this.m.a(i, nmqVar);
            if (this.n.b(dataSize)) {
                e.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "sendTransaction", "transmit window now full ".concat(toString()));
            }
        } catch (RemoteException e2) {
            throw new nkg(b(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u(final nkf nkfVar, boolean z) {
        if (!x()) {
            this.l = nkfVar;
            z(4);
            i(nkfVar);
        }
        if (!A(5)) {
            if (z || this.j.isEmpty()) {
                this.c.a = null;
                z(5);
                e();
                final ArrayList arrayList = new ArrayList(this.j.values());
                this.j.clear();
                this.i.execute(new Runnable() { // from class: nlj
                    @Override // java.lang.Runnable
                    public final void run() {
                        nkf nkfVar2 = nkfVar;
                        ArrayList arrayList2 = arrayList;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            nmc nmcVar = (nmc) arrayList2.get(i);
                            synchronized (nmcVar) {
                                nmcVar.h(nkfVar2);
                            }
                        }
                        nlp nlpVar = nlp.this;
                        synchronized (nlpVar) {
                            nlpVar.j();
                        }
                        nlpVar.n();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(int i) {
        if (this.j.remove(Integer.valueOf(i)) != null && this.j.isEmpty()) {
            this.i.execute(new nlk(this, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean w() {
        if (!this.n.a) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean x() {
        if (!A(4) && !A(5)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean y(nmm nmmVar) {
        this.m = nmmVar;
        try {
            nmmVar.b.linkToDeath(this, 0);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(int i) {
        int i2 = this.q;
        int i3 = i - 1;
        boolean z = false;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i2 == 4) {
                        z = true;
                    }
                    hgz.am(z);
                } else {
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        z = true;
                    }
                    hgz.am(z);
                }
            } else {
                if (i2 == 1 || i2 == 2) {
                    z = true;
                }
                hgz.am(z);
            }
        } else {
            if (i2 == 1) {
                z = true;
            }
            hgz.am(z);
        }
        this.q = i;
    }

    protected void g(Parcel parcel) {
    }

    protected void h(Parcel parcel) {
    }
}
