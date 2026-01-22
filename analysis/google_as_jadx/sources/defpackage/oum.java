package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: oum  reason: default package */
/* loaded from: classes.dex */
public final class oum implements Cloneable {
    public final otm a;
    public final otp b;
    public final our c;
    public final otd d;
    public final oul e;
    public final AtomicBoolean f;
    public oui g;
    public oup h;
    public boolean i;
    public boolean j;
    public boolean k;
    public volatile boolean l;
    public volatile oup m;
    public oyz n;
    public volatile oyz o;
    private Object p;

    public oum(otm otmVar, otp otpVar) {
        this.a = otmVar;
        this.b = otpVar;
        this.c = (our) otmVar.A.a;
        Object obj = otmVar.y.a;
        byte[] bArr = oty.a;
        this.d = (otd) obj;
        oul oulVar = new oul(this);
        oulVar.n(0L, TimeUnit.MILLISECONDS);
        this.e = oulVar;
        this.f = new AtomicBoolean();
        this.k = true;
    }

    private final IOException j(IOException iOException) {
        InterruptedIOException interruptedIOException;
        Socket c;
        byte[] bArr = oty.a;
        oup oupVar = this.h;
        if (oupVar != null) {
            synchronized (oupVar) {
                c = c();
            }
            if (this.h == null) {
                if (c != null) {
                    oty.r(c);
                }
            } else if (c != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.e.f()) {
            interruptedIOException = iOException;
        } else {
            InterruptedIOException interruptedIOException2 = new InterruptedIOException("timeout");
            interruptedIOException = interruptedIOException2;
            if (iOException != null) {
                interruptedIOException2.initCause(iOException);
                interruptedIOException = interruptedIOException2;
            }
        }
        if (iOException != null) {
            ogo.b(interruptedIOException);
            ogo.e(interruptedIOException, "ioe");
        }
        return interruptedIOException;
    }

    public final IOException a(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.k) {
                this.k = false;
                if (!this.i) {
                    if (!this.j) {
                        z = true;
                    }
                }
            }
        }
        if (z) {
            return j(iOException);
        }
        return iOException;
    }

    public final String b() {
        return this.b.a.e();
    }

    public final Socket c() {
        oup oupVar = this.h;
        ogo.b(oupVar);
        byte[] bArr = oty.a;
        List list = oupVar.l;
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (ogo.i(((Reference) it.next()).get(), this)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            list.remove(i);
            this.h = null;
            if (list.isEmpty()) {
                oupVar.m = System.nanoTime();
                our ourVar = this.c;
                ogo.e(oupVar, "connection");
                if (!oupVar.i) {
                    ourVar.b.e(ourVar.c);
                } else {
                    oupVar.l();
                    ourVar.d.remove(oupVar);
                    if (ourVar.d.isEmpty()) {
                        ourVar.b.a();
                    }
                    return oupVar.a();
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return new oum(this.a, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ots d() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        obr.aA(arrayList, this.a.d);
        arrayList.add(new ovd(this.a));
        arrayList.add(new ouv(this.a.i));
        arrayList.add(new otz());
        arrayList.add(ouf.a);
        obr.aA(arrayList, this.a.e);
        arrayList.add(new ouw());
        otp otpVar = this.b;
        otm otmVar = this.a;
        try {
            ots a = new ovb(this, arrayList, 0, null, otpVar, otmVar.v, otmVar.w, otmVar.x).a(this.b);
            if (!this.l) {
                a(null);
                return a;
            }
            oty.q(a);
            throw new IOException("Canceled");
        } catch (IOException e) {
            try {
                IOException a2 = a(e);
                ogo.c(a2, "null cannot be cast to non-null type kotlin.Throwable");
                throw a2;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    a(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (!z) {
            }
            throw th;
        }
    }

    public final void e(oup oupVar) {
        ogo.e(oupVar, "connection");
        byte[] bArr = oty.a;
        if (this.h == null) {
            this.h = oupVar;
            oupVar.l.add(new ouk(this, this.p));
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void f() {
        this.p = oxc.b.h();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ouz, java.lang.Object] */
    public final void g() {
        if (!this.l) {
            this.l = true;
            oyz oyzVar = this.o;
            if (oyzVar != null) {
                oyzVar.g.f();
            }
            oup oupVar = this.m;
            if (oupVar != null) {
                oupVar.b();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ouz, java.lang.Object] */
    public final void h(boolean z) {
        oyz oyzVar;
        synchronized (this) {
            if (!this.k) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (oyzVar = this.o) != null) {
            oyzVar.g.f();
            ((oum) oyzVar.c).i(oyzVar, true, true, null);
        }
        this.n = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0037, code lost:
        if (r2.k != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x001e A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:8:0x000e, B:18:0x001e, B:20:0x0022, B:21:0x0024, B:23:0x0028, B:28:0x0031, B:30:0x0035, B:14:0x0017), top: B:47:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0022 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:8:0x000e, B:18:0x001e, B:20:0x0022, B:21:0x0024, B:23:0x0028, B:28:0x0031, B:30:0x0035, B:14:0x0017), top: B:47:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException i(oyz oyzVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (ogo.i(oyzVar, this.o)) {
            synchronized (this) {
                z3 = true;
                z4 = false;
                if (z) {
                    try {
                        if (!this.i) {
                        }
                        if (z) {
                            this.i = false;
                        }
                        if (z2) {
                            this.j = false;
                        }
                        z5 = this.i;
                        if (z5 && !this.j) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z5 && !this.j) {
                        }
                        z3 = false;
                        z4 = z6;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z2 && this.j) {
                    z2 = true;
                    if (z) {
                    }
                    if (z2) {
                    }
                    z5 = this.i;
                    if (z5) {
                    }
                    z6 = false;
                    if (!z5) {
                    }
                    z3 = false;
                    z4 = z6;
                } else {
                    z3 = false;
                }
            }
            if (z4) {
                this.o = null;
                oup oupVar = this.h;
                if (oupVar != null) {
                    oupVar.c();
                }
            }
            if (z3) {
                return j(iOException);
            }
        }
        return iOException;
    }
}
