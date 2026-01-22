package defpackage;

import android.os.Parcel;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nmc  reason: default package */
/* loaded from: classes.dex */
public abstract class nmc implements nxt {
    private InputStream a;
    protected final nlp b;
    protected final nfs c;
    final int d;
    protected nmp e;
    protected nxr f;
    protected nxu g;
    private int h;
    private int i;
    private ArrayList j;
    private boolean k;
    private int l;
    private int m;
    private nma n = nma.UNINITIALIZED;
    private int o;
    private int p;
    private boolean q;
    private boolean r;

    public nmc(nlp nlpVar, nfs nfsVar, int i) {
        this.b = nlpVar;
        this.c = nfsVar;
        this.d = i;
    }

    private final void f(nkf nkfVar, nkf nkfVar2, boolean z) {
        boolean z2;
        if (!p()) {
            if (this.n != nma.UNINITIALIZED) {
                z2 = true;
            } else {
                z2 = false;
            }
            m(nma.CLOSED);
            if (z2) {
                this.f.c();
            }
            if (!z) {
                nlp nlpVar = this.b;
                int i = this.d;
                try {
                    nmq c = nmq.c();
                    c.a().writeInt(0);
                    nxl.m(c.a(), nxl.k(c.a(), nkfVar) | 8);
                    nlpVar.t(i, c);
                    c.close();
                } catch (nkg e) {
                    nlp.e.logp(Level.FINER, "io.grpc.binder.internal.BinderTransport", "sendOutOfBandClose", "Failed sending oob close transaction", (Throwable) e);
                }
            }
            if (z2) {
                a(nkfVar2);
            }
            o();
        }
    }

    private final void q() {
        nmb nmbVar;
        if (this.i == 0) {
            int i = 0;
            while (i < this.j.size() && (nmbVar = (nmb) this.j.get(i)) != null) {
                i++;
                if (nmbVar.d) {
                    this.i = i;
                    t();
                    return;
                }
            }
        }
    }

    private final boolean r() {
        if (this.a == null && this.i <= 0) {
            return false;
        }
        return true;
    }

    private final boolean s() {
        if (this.k && this.h >= this.l) {
            return true;
        }
        return false;
    }

    private final void t() {
        hgz.at(this.f);
        nxr.e(this.f);
        nxr.e(this.f);
        this.o++;
    }

    protected abstract void a(nkf nkfVar);

    protected abstract void b();

    public abstract void c(int i, Parcel parcel);

    public abstract void d(int i, Parcel parcel);

    public boolean e() {
        return false;
    }

    @Override // defpackage.nxt
    public final synchronized InputStream g() {
        nlu nluVar;
        InputStream inputStream = this.a;
        if (inputStream != null) {
            this.a = null;
        } else if (this.p > 0 && r()) {
            int i = this.i;
            this.i = 0;
            if (i == 1) {
                nmb nmbVar = (nmb) this.j.remove(0);
                int i2 = nmbVar.c;
                InputStream inputStream2 = nmbVar.a;
                nluVar = new nlu(nmbVar.b);
            } else {
                byte[][] bArr = new byte[i];
                int i3 = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    byte[] bArr2 = ((nmb) this.j.remove(0)).b;
                    bArr[i4] = bArr2;
                    i3 += bArr2.length;
                }
                nluVar = new nlu(bArr, i3);
            }
            this.h += i;
            q();
            inputStream = nluVar;
        } else {
            inputStream = null;
        }
        if (inputStream != null) {
            this.p--;
        } else {
            this.r = false;
            if (s() && !p()) {
                m(nma.ALL_MESSAGES_DELIVERED);
                j();
                return null;
            }
        }
        return inputStream;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h(nkf nkfVar) {
        f(nkfVar, nkfVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(nkf nkfVar) {
        f(nkf.c, nkfVar, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0070, code lost:
        r4.q = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0073, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0008 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void j() {
        int ordinal;
        if (this.q) {
            return;
        }
        this.q = true;
        while (true) {
            int ordinal2 = this.n.ordinal();
            if (ordinal2 != 2) {
                if (ordinal2 != 3) {
                    break;
                } else if (this.g == null) {
                    break;
                } else {
                    if (!this.k) {
                        break;
                    }
                    ordinal = this.n.ordinal();
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new AssertionError();
                        }
                    } else if (!this.r) {
                        if (r()) {
                            this.r = true;
                            this.g.d(this);
                        } else if (this.k) {
                            m(nma.ALL_MESSAGES_DELIVERED);
                        }
                    }
                    if (this.k) {
                        m(nma.SUFFIX_DELIVERED);
                        b();
                    }
                }
            } else if (this.g == null || this.r) {
                break;
            } else if (r()) {
                if (this.p == 0) {
                    break;
                }
                ordinal = this.n.ordinal();
                if (ordinal != 2) {
                }
                if (this.k) {
                }
            } else {
                if (!s()) {
                    break;
                }
                ordinal = this.n.ordinal();
                if (ordinal != 2) {
                }
                if (this.k) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void k(Parcel parcel) {
        boolean z;
        boolean z2;
        if (p()) {
            return;
        }
        try {
            int readInt = parcel.readInt();
            if (nxl.n(readInt, 8)) {
                nkf l = nxl.l(readInt, parcel);
                f(l, l, true);
                return;
            }
            int readInt2 = parcel.readInt();
            boolean n = nxl.n(readInt, 1);
            boolean n2 = nxl.n(readInt, 2);
            boolean n3 = nxl.n(readInt, 4);
            if (n) {
                c(readInt, parcel);
                m(nma.PREFIX_DELIVERED);
            }
            if (n2) {
                if ((readInt & 64) == 0) {
                    int readInt3 = parcel.readInt();
                    byte[] c = nlv.c(readInt3);
                    if (readInt3 > 0) {
                        parcel.readByteArray(c);
                    }
                    int i = readInt & 128;
                    if (i != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (this.j == null) {
                        if (this.o == 0 && i == 0 && readInt2 == this.h) {
                            if (this.a == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            hgz.am(z2);
                            this.a = new nlu(c);
                            t();
                        } else {
                            this.j = new ArrayList(16);
                        }
                    }
                    nmb nmbVar = new nmb(c, readInt3, z);
                    int i2 = readInt2 - this.h;
                    if (i2 < this.j.size()) {
                        this.j.set(i2, nmbVar);
                        q();
                    } else if (i2 > this.j.size()) {
                        do {
                            this.j.add(null);
                        } while (i2 > this.j.size());
                        this.j.add(nmbVar);
                    } else {
                        this.j.add(nmbVar);
                        q();
                    }
                } else {
                    nkv nkvVar = (nkv) this.c.a(nlp.h);
                    throw new nkg(nkf.f.f("Parcelable messages not allowed"));
                }
            }
            if (n3) {
                d(readInt, parcel);
                this.l = readInt2;
                this.k = true;
            }
            int i3 = this.h;
            if (readInt2 == i3) {
                ArrayList arrayList = this.j;
                if (arrayList == null) {
                    this.h = i3 + 1;
                } else if (!n2 && !n3) {
                    arrayList.remove(0);
                    this.h++;
                }
            }
            int dataSize = this.m + parcel.dataSize();
            this.m = dataSize;
            nxr nxrVar = this.f;
            if (nxrVar != null && dataSize != 0) {
                nxr.e(nxrVar);
                nxr.e(this.f);
                this.m = 0;
            }
            j();
        } catch (nkg e) {
            h(e.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l(nmp nmpVar, nxu nxuVar) {
        this.e = nmpVar;
        this.f = nmpVar.f;
        this.g = nxuVar;
        if (!p()) {
            m(nma.INITIALIZED);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void m(nma nmaVar) {
        nma nmaVar2 = this.n;
        int ordinal = nmaVar.ordinal();
        boolean z = false;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            throw new AssertionError();
                        }
                    } else {
                        if (nmaVar2 == nma.ALL_MESSAGES_DELIVERED) {
                            z = true;
                        }
                        hgz.aw(z, nmaVar2, nmaVar);
                    }
                } else {
                    if (nmaVar2 == nma.PREFIX_DELIVERED) {
                        z = true;
                    }
                    hgz.aw(z, nmaVar2, nmaVar);
                }
            } else {
                if (nmaVar2 == nma.INITIALIZED || nmaVar2 == nma.UNINITIALIZED) {
                    z = true;
                }
                hgz.aw(z, nmaVar2, nmaVar);
            }
        } else {
            if (nmaVar2 == nma.UNINITIALIZED) {
                z = true;
            }
            hgz.aw(z, nmaVar2, nmaVar);
        }
        this.n = nmaVar;
    }

    public final void n(int i) {
        this.p += i;
        j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o() {
        this.b.q(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean p() {
        if (this.n == nma.CLOSED) {
            return true;
        }
        return false;
    }

    public final synchronized String toString() {
        StringBuilder sb;
        boolean z;
        String simpleName = getClass().getSimpleName();
        boolean z2 = this.k;
        String valueOf = String.valueOf(this.n);
        boolean r = r();
        nxu nxuVar = this.g;
        sb = new StringBuilder();
        sb.append(simpleName);
        sb.append("[SfxA=");
        sb.append(z2);
        sb.append("/De=");
        sb.append(valueOf);
        sb.append("/Msg=");
        sb.append(r);
        sb.append("/Lis=");
        if (nxuVar != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("]");
        return sb.toString();
    }
}
