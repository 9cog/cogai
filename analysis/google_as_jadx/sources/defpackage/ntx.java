package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: ntx  reason: default package */
/* loaded from: classes.dex */
public final class ntx implements Closeable {
    public ntu a;
    public int b;
    public ngv c;
    public long e;
    private final nxr g;
    private final nxx h;
    private boolean j;
    private npl k;
    private int n;
    private int p = 1;
    private int i = 5;
    public npl d = new npl();
    private boolean l = false;
    private int m = -1;
    public boolean f = false;
    private volatile boolean o = false;

    public ntx(ntu ntuVar, ngv ngvVar, int i, nxr nxrVar, nxx nxxVar) {
        this.a = ntuVar;
        this.c = ngvVar;
        this.b = i;
        this.g = nxrVar;
        this.h = nxxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
        if (r3 <= 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        r7.a.l(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
        if (r7.p != 2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
        defpackage.nxr.e(r7.g);
        r7.n += r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
        r3 = r7.p;
        r4 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        if (r3 == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
        if (r4 == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
        if (r4 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
        if (r3 == 1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
        r0 = "BODY";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
        r0 = "HEADER";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
        throw new java.lang.AssertionError(defpackage.a.aq(r0, "Invalid state: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
        defpackage.nxr.e(r7.g);
        r7.n = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0094, code lost:
        if (r7.j == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
        r2 = r7.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
        if (r2 == defpackage.ngd.a) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
        r3 = r7.k;
        r4 = defpackage.nva.a;
        r3 = new defpackage.ntw(r2.a(new defpackage.nuy(r3)), r7.b, r7.g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b3, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b9, code lost:
        throw new java.lang.RuntimeException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c7, code lost:
        throw new defpackage.nki(defpackage.nkf.j.f("Can't decode compressed gRPC message as compression not configured"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c8, code lost:
        r2 = r7.g;
        r3 = r7.k.a;
        defpackage.nxr.e(r2);
        r2 = r7.k;
        r3 = defpackage.nva.a;
        r3 = new defpackage.nuy(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00da, code lost:
        r7.k = null;
        r7.a.a(new defpackage.ntv(r3));
        r7.p = 1;
        r7.i = 5;
        r7.e--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f4, code lost:
        r3 = r7.k.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fc, code lost:
        if ((r3 & 254) != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0100, code lost:
        if (1 == (r3 & 1)) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0102, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0104, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0105, code lost:
        r7.j = r3;
        r3 = r7.k;
        r3.a(4);
        r3 = r3.e() | (((r3.e() << 24) | (r3.e() << 16)) | (r3.e() << 8));
        r7.i = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
        if (r3 < 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012c, code lost:
        if (r3 > r7.b) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
        r7.m++;
        defpackage.nxr.e(r7.g);
        r3 = r7.h;
        r3.g.a();
        r3.h = r3.a.a();
        r7.p = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016e, code lost:
        throw new defpackage.nki(defpackage.nkf.g.f(java.lang.String.format(java.util.Locale.US, "gRPC message exceeds maximum size %d: %d", java.lang.Integer.valueOf(r7.b), java.lang.Integer.valueOf(r7.i))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017c, code lost:
        throw new defpackage.nki(defpackage.nkf.j.f("gRPC frame header malformed: reserved bits not zero"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017d, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0198, code lost:
        if (r7.f == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019e, code lost:
        if (c() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a0, code lost:
        close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a5, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        if (this.l) {
            return;
        }
        this.l = true;
        while (true) {
            try {
                if (this.e <= 0) {
                    break;
                }
                try {
                    if (this.k == null) {
                        this.k = new npl();
                    }
                    i = 0;
                    while (true) {
                        try {
                            int i2 = this.i - this.k.a;
                            if (i2 <= 0) {
                                break;
                            }
                            int i3 = this.d.a;
                            if (i3 == 0) {
                                if (i > 0) {
                                    this.a.l(i);
                                    if (this.p == 2) {
                                        nxr.e(this.g);
                                        this.n += i;
                                    }
                                }
                            } else {
                                int min = Math.min(i2, i3);
                                i += min;
                                this.k.h(this.d.g(min));
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (i > 0) {
                                this.a.l(i);
                                if (this.p == 2) {
                                    nxr.e(this.g);
                                    this.n += i;
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 0;
                }
            } finally {
                this.l = false;
            }
        }
    }

    public final boolean b() {
        if (this.d == null) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.d.a == 0) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (b()) {
            return;
        }
        npl nplVar = this.k;
        boolean z = false;
        if (nplVar != null && nplVar.a > 0) {
            z = true;
        }
        try {
            npl nplVar2 = this.d;
            if (nplVar2 != null) {
                nplVar2.close();
            }
            npl nplVar3 = this.k;
            if (nplVar3 != null) {
                nplVar3.close();
            }
            this.d = null;
            this.k = null;
            this.a.e(z);
        } catch (Throwable th) {
            this.d = null;
            this.k = null;
            throw th;
        }
    }
}
