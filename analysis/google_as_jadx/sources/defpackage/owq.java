package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
/* compiled from: PG */
/* renamed from: owq  reason: default package */
/* loaded from: classes.dex */
public final class owq {
    public final int a;
    public final owj b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final owo g;
    public final own h;
    public final owp i;
    public final owp j;
    public IOException k;
    private final ArrayDeque l;
    private boolean m;
    private ovo n;

    public owq(int i, owj owjVar, boolean z, boolean z2, oth othVar) {
        this.a = i;
        this.b = owjVar;
        this.f = owjVar.r.c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.l = arrayDeque;
        this.g = new owo(this, owjVar.q.c(), z2);
        this.h = new own(this, z);
        this.i = new owp(this);
        this.j = new owp(this);
        if (othVar != null) {
            if (!l()) {
                arrayDeque.add(othVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        } else if (l()) {
        } else {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private final boolean n(ovo ovoVar, IOException iOException) {
        byte[] bArr = oty.a;
        synchronized (this) {
            if (this.n != null) {
                return false;
            }
            this.n = ovoVar;
            this.k = iOException;
            notifyAll();
            if (this.g.b) {
                if (this.h.a) {
                    return false;
                }
            }
            this.b.b(this.a);
            return true;
        }
    }

    public final synchronized oth a() {
        Object removeFirst;
        this.i.e();
        while (this.l.isEmpty() && this.n == null) {
            k();
        }
        this.i.b();
        if (!this.l.isEmpty()) {
            removeFirst = this.l.removeFirst();
            ogo.d(removeFirst, "removeFirst(...)");
        } else {
            IOException iOException = this.k;
            if (iOException != null) {
                throw iOException;
            }
            ovo ovoVar = this.n;
            ogo.b(ovoVar);
            throw new oww(ovoVar);
        }
        return (oth) removeFirst;
    }

    public final synchronized ovo b() {
        return this.n;
    }

    public final ozg c() {
        synchronized (this) {
            if (!this.m && !l()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public final void d(long j) {
        this.f += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void e() {
        boolean z;
        boolean m;
        byte[] bArr = oty.a;
        synchronized (this) {
            owo owoVar = this.g;
            z = false;
            if (!owoVar.b && owoVar.e) {
                own ownVar = this.h;
                if (ownVar.a || ownVar.b) {
                    z = true;
                }
            }
            m = m();
        }
        if (z) {
            g(ovo.i, null);
        } else if (!m) {
            this.b.b(this.a);
        }
    }

    public final void f() {
        own ownVar = this.h;
        if (!ownVar.b) {
            if (!ownVar.a) {
                ovo ovoVar = this.n;
                if (ovoVar != null) {
                    IOException iOException = this.k;
                    if (iOException != null) {
                        throw iOException;
                    }
                    throw new oww(ovoVar);
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void g(ovo ovoVar, IOException iOException) {
        ogo.e(ovoVar, "rstStatusCode");
        if (!n(ovoVar, iOException)) {
            return;
        }
        this.b.j(this.a, ovoVar);
    }

    public final void h(ovo ovoVar) {
        ogo.e(ovoVar, "errorCode");
        if (!n(ovoVar, null)) {
            return;
        }
        this.b.k(this.a, ovoVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r4 != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(oth othVar, boolean z) {
        boolean m;
        ogo.e(othVar, "headers");
        byte[] bArr = oty.a;
        synchronized (this) {
            if (this.m) {
                if (!z) {
                    z = false;
                }
                this.g.b = true;
                m = m();
                notifyAll();
            }
            this.m = true;
            this.l.add(othVar);
        }
        if (!m) {
            this.b.b(this.a);
        }
    }

    public final synchronized void j(ovo ovoVar) {
        ogo.e(ovoVar, "errorCode");
        if (this.n == null) {
            this.n = ovoVar;
            notifyAll();
        }
    }

    public final void k() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final boolean l() {
        if ((this.a & 1) == 1) {
            return true;
        }
        return false;
    }

    public final synchronized boolean m() {
        if (this.n != null) {
            return false;
        }
        owo owoVar = this.g;
        if (owoVar.b || owoVar.e) {
            own ownVar = this.h;
            if (ownVar.a || ownVar.b) {
                if (this.m) {
                    return false;
                }
            }
        }
        return true;
    }
}
