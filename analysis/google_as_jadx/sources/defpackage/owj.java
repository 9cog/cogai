package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: owj  reason: default package */
/* loaded from: classes.dex */
public final class owj implements Closeable {
    public static final owv a;
    public final ovw b;
    public final Map c = new LinkedHashMap();
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final oue h;
    public final ouc i;
    public final ouc j;
    public final ouc k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public final owv q;
    public owv r;
    public long s;
    public long t;
    public final owr u;
    public final owb v;
    public final Set w;
    private long x;
    private long y;
    private final Socket z;

    static {
        owv owvVar = new owv();
        owvVar.g(7, 65535);
        owvVar.g(5, 16384);
        a = owvVar;
    }

    public owj(ovu ovuVar) {
        owv owvVar;
        this.b = ovuVar.f;
        String str = ovuVar.c;
        oyl oylVar = null;
        if (str == null) {
            ogo.h("connectionName");
            str = null;
        }
        this.d = str;
        this.f = 3;
        oue oueVar = ovuVar.a;
        this.h = oueVar;
        this.i = oueVar.a();
        this.j = oueVar.a();
        this.k = oueVar.a();
        owv owvVar2 = new owv();
        owvVar2.g(7, 16777216);
        this.q = owvVar2;
        this.r = a;
        this.t = owvVar.c();
        Socket socket = ovuVar.b;
        if (socket == null) {
            ogo.h("socket");
            socket = null;
        }
        this.z = socket;
        oyk oykVar = ovuVar.e;
        if (oykVar == null) {
            ogo.h("sink");
            oykVar = null;
        }
        this.u = new owr(oykVar);
        oyl oylVar2 = ovuVar.d;
        if (oylVar2 == null) {
            ogo.h("source");
        } else {
            oylVar = oylVar2;
        }
        this.v = new owb(this, new owm(oylVar));
        this.w = new LinkedHashSet();
    }

    public static final boolean n(int i) {
        if ((i & 1) == 0) {
            return true;
        }
        return false;
    }

    public final synchronized owq a(int i) {
        return (owq) this.c.get(Integer.valueOf(i));
    }

    public final synchronized owq b(int i) {
        owq owqVar;
        owqVar = (owq) this.c.remove(Integer.valueOf(i));
        notifyAll();
        return owqVar;
    }

    public final void c(ovo ovoVar, ovo ovoVar2, IOException iOException) {
        int i;
        Object[] objArr;
        ogo.e(ovoVar, "connectionCode");
        ogo.e(ovoVar2, "streamCode");
        byte[] bArr = oty.a;
        try {
            f(ovoVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.c.isEmpty()) {
                objArr = this.c.values().toArray(new owq[0]);
                this.c.clear();
            } else {
                objArr = null;
            }
        }
        owq[] owqVarArr = (owq[]) objArr;
        if (owqVarArr != null) {
            for (owq owqVar : owqVarArr) {
                try {
                    owqVar.g(ovoVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.u.close();
        } catch (IOException unused3) {
        }
        try {
            this.z.close();
        } catch (IOException unused4) {
        }
        this.i.b();
        this.j.b();
        this.k.b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(ovo.a, ovo.i, null);
    }

    public final void d(IOException iOException) {
        c(ovo.b, ovo.b, iOException);
    }

    public final void e() {
        this.u.d();
    }

    public final void f(ovo ovoVar) {
        ogo.e(ovoVar, "statusCode");
        synchronized (this.u) {
            ogu oguVar = new ogu();
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                oguVar.a = this.e;
                owr owrVar = this.u;
                int i = oguVar.a;
                byte[] bArr = oty.a;
                owrVar.k(i, ovoVar);
            }
        }
    }

    public final synchronized void g(long j) {
        long j2 = this.x + j;
        this.x = j2;
        long j3 = j2 - this.y;
        if (j3 >= this.q.c() / 2) {
            l(0, j3);
            this.y += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.u.a);
        r6 = r2;
        r8.s += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, boolean z, oyj oyjVar, long j) {
        int min;
        long j2;
        boolean z2;
        if (j != 0) {
            loop0: while (j > 0) {
                synchronized (this) {
                    while (true) {
                        try {
                            long j3 = this.s;
                            long j4 = this.t;
                            if (j3 < j4) {
                                break;
                            } else if (!this.c.containsKey(Integer.valueOf(i))) {
                                break loop0;
                            } else {
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                }
                j -= j2;
                owr owrVar = this.u;
                if (z && j == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                owrVar.c(z2, i, oyjVar, min);
            }
            return;
        }
        this.u.c(z, i, oyjVar, 0);
    }

    public final void i(boolean z, int i, int i2) {
        try {
            this.u.g(z, i, i2);
        } catch (IOException e) {
            d(e);
        }
    }

    public final void j(int i, ovo ovoVar) {
        ogo.e(ovoVar, "statusCode");
        this.u.h(i, ovoVar);
    }

    public final void k(int i, ovo ovoVar) {
        ogo.e(ovoVar, "errorCode");
        this.i.e(new owh(this.d + "[" + i + "] writeSynReset", this, i, ovoVar));
    }

    public final void l(int i, long j) {
        this.i.e(new owi(this.d + "[" + i + "] windowUpdate", this, i, j));
    }

    public final synchronized boolean m(long j) {
        if (this.g) {
            return false;
        }
        if (this.n < this.m) {
            if (j >= this.p) {
                return false;
            }
        }
        return true;
    }
}
