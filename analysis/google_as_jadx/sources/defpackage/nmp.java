package defpackage;

import android.os.Parcel;
import j$.util.concurrent.ConcurrentLinkedQueue;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nmp  reason: default package */
/* loaded from: classes.dex */
public abstract class nmp {
    private boolean a;
    private InputStream b;
    private Queue c;
    public final nlp d;
    public final int e;
    public final nxr f;
    private boolean g;
    private int h;
    private int i;
    private int j;
    private int k = 1;

    public nmp(nlp nlpVar, int i, nxr nxrVar) {
        this.d = nlpVar;
        this.e = i;
        this.f = nxrVar;
    }

    private final void c(int i) {
        int i2 = this.k;
        int i3 = i - 1;
        boolean z = false;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (i2 == 3) {
                        z = true;
                    }
                    hgz.am(z);
                }
            } else {
                if (i2 == 2) {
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
        this.k = i;
    }

    protected abstract int a(Parcel parcel);

    protected abstract int b(Parcel parcel);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(InputStream inputStream) {
        e();
        Queue queue = this.c;
        if (queue != null) {
            queue.add(inputStream);
        } else if (this.b == null) {
            this.b = inputStream;
        } else {
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.c = concurrentLinkedQueue;
            concurrentLinkedQueue.add(inputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void e() {
        this.a = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void f() {
        this.g = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        int a;
        int i;
        while (true) {
            int i2 = this.k;
            int i3 = i2 - 1;
            InputStream inputStream = null;
            if (i2 != 0) {
                boolean z = true;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2 || !this.g) {
                            return;
                        }
                    } else if (!i() && !this.g) {
                        return;
                    }
                } else if (!this.a) {
                    return;
                }
                if (h()) {
                    try {
                        try {
                            nmq c = nmq.c();
                            try {
                                int i4 = 0;
                                c.a().writeInt(0);
                                Parcel a2 = c.a();
                                int i5 = this.h;
                                this.h = i5 + 1;
                                a2.writeInt(i5);
                                int i6 = this.k;
                                int i7 = i6 - 1;
                                if (i6 != 0) {
                                    if (i7 != 0) {
                                        if (i7 != 1) {
                                            if (i7 != 2) {
                                                throw new AssertionError();
                                            }
                                            a = i4 | 4 | b(c.a());
                                            c(4);
                                            nxl.m(c.a(), a);
                                            int dataSize = c.a().dataSize();
                                            this.d.t(this.e, c);
                                            this.f.a(dataSize);
                                            nxr.e(this.f);
                                            c.close();
                                        } else {
                                            a = 0;
                                        }
                                    } else {
                                        a = a(c.a()) | 1;
                                        c(2);
                                        if (!i() && !this.g) {
                                            nxl.m(c.a(), a);
                                            int dataSize2 = c.a().dataSize();
                                            this.d.t(this.e, c);
                                            this.f.a(dataSize2);
                                            nxr.e(this.f);
                                            c.close();
                                        }
                                    }
                                    if (this.i == 0) {
                                        inputStream = this.b;
                                    } else {
                                        Queue queue = this.c;
                                        if (queue != null) {
                                            inputStream = (InputStream) queue.peek();
                                        }
                                    }
                                    if (inputStream != null) {
                                        int i8 = a | 2;
                                        Parcel a3 = c.a();
                                        if (inputStream instanceof nmr) {
                                            this.j = ((nmr) inputStream).a(a3);
                                            i = 64;
                                            z = false;
                                        } else {
                                            byte[] b = nlv.b();
                                            int read = inputStream.read(b);
                                            if (read <= 0) {
                                                a3.writeInt(0);
                                            } else {
                                                a3.writeInt(read);
                                                a3.writeByteArray(b, 0, read);
                                                this.j += read;
                                                if (read == b.length) {
                                                    i = 128;
                                                    nlv.a(b);
                                                }
                                            }
                                            z = false;
                                            i = 0;
                                            nlv.a(b);
                                        }
                                        if (!z) {
                                            inputStream.close();
                                            int i9 = this.i;
                                            this.i = i9 + 1;
                                            if (i9 > 0) {
                                                Queue queue2 = this.c;
                                                hgz.at(queue2);
                                                queue2.poll();
                                            }
                                            nxr.e(this.f);
                                            nxr.e(this.f);
                                            this.j = 0;
                                        }
                                        i4 = i8 | i;
                                    } else {
                                        hgz.am(this.g);
                                        i4 = a;
                                    }
                                    if (this.g && !i()) {
                                        c(3);
                                        a = i4 | 4 | b(c.a());
                                        c(4);
                                        nxl.m(c.a(), a);
                                        int dataSize22 = c.a().dataSize();
                                        this.d.t(this.e, c);
                                        this.f.a(dataSize22);
                                        nxr.e(this.f);
                                        c.close();
                                    } else {
                                        a = i4;
                                        nxl.m(c.a(), a);
                                        int dataSize222 = c.a().dataSize();
                                        this.d.t(this.e, c);
                                        this.f.a(dataSize222);
                                        nxr.e(this.f);
                                        c.close();
                                    }
                                } else {
                                    throw null;
                                }
                            } catch (Throwable th) {
                                try {
                                    c.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new nkg(nkf.j.e(e));
                        }
                    } catch (nkg e2) {
                        c(5);
                        throw e2;
                    }
                } else {
                    return;
                }
            } else {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h() {
        return this.d.w();
    }

    protected final boolean i() {
        Queue queue = this.c;
        if (queue != null) {
            if (!queue.isEmpty()) {
                return true;
            }
            return false;
        } else if (this.b != null && this.i == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final synchronized String toString() {
        String simpleName;
        String str;
        int i;
        simpleName = getClass().getSimpleName();
        int i2 = this.k;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            str = "null";
                        } else {
                            str = "CLOSED";
                        }
                    } else {
                        str = "SUFFIX_SENT";
                    }
                } else {
                    str = "ALL_MESSAGES_SENT";
                }
            } else {
                str = "PREFIX_SENT";
            }
        } else {
            str = "INITIAL";
        }
        i = this.i;
        return simpleName + "[S=" + str + "/NDM=" + i + "]";
    }
}
