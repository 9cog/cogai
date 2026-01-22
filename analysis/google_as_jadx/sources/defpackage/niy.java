package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: niy  reason: default package */
/* loaded from: classes.dex */
public final class niy {
    public static final Logger a = Logger.getLogger(niy.class.getName());
    public static final nir b = new nip();
    static final ltw c = ltw.d.e();
    public int d;
    private Object[] e;

    public niy() {
    }

    public static byte[] h(InputStream inputStream) {
        try {
            int i = ltz.a;
            return ltz.b(inputStream, new ArrayDeque(20), 0);
        } catch (IOException e) {
            throw new RuntimeException("failure reading serialized stream", e);
        }
    }

    private final int j() {
        Object[] objArr = this.e;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private final void k(int i) {
        Object[] objArr = new Object[i];
        if (!n()) {
            System.arraycopy(this.e, 0, objArr, 0, a());
        }
        this.e = objArr;
    }

    private final void l(int i, byte[] bArr) {
        this.e[i + i] = bArr;
    }

    private final void m(int i, Object obj) {
        if (this.e instanceof byte[][]) {
            k(j());
        }
        this.e[i + i + 1] = obj;
    }

    private final boolean n() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }

    private final byte[] o(int i) {
        Object c2 = c(i);
        if (c2 instanceof byte[]) {
            return (byte[]) c2;
        }
        return ((mam) c2).d();
    }

    public final int a() {
        int i = this.d;
        return i + i;
    }

    public final Object b(niu niuVar) {
        nit b2;
        int i = this.d;
        do {
            i--;
            if (i < 0) {
                return null;
            }
        } while (!Arrays.equals(niuVar.b, g(i)));
        Object c2 = c(i);
        if (c2 instanceof byte[]) {
            return niuVar.a((byte[]) c2);
        }
        mam mamVar = (mam) c2;
        if (niuVar.c() && (b2 = mam.b(niuVar)) != null) {
            return b2.b(mamVar.c());
        }
        return niuVar.a(mamVar.d());
    }

    public final Object c(int i) {
        return this.e[i + i + 1];
    }

    public final void d(niu niuVar) {
        if (!n()) {
            int i = 0;
            for (int i2 = 0; i2 < this.d; i2++) {
                if (!Arrays.equals(niuVar.b, g(i2))) {
                    l(i, g(i2));
                    m(i, c(i2));
                    i++;
                }
            }
            Arrays.fill(this.e, i + i, a(), (Object) null);
            this.d = i;
        }
    }

    public final void e(niy niyVar) {
        if (niyVar.n()) {
            return;
        }
        int j = j() - a();
        if (n() || j < niyVar.a()) {
            k(a() + niyVar.a());
        }
        System.arraycopy(niyVar.e, 0, this.e, a(), niyVar.a());
        this.d += niyVar.d;
    }

    public final void f(niu niuVar, Object obj) {
        a.x(niuVar, "key");
        a.x(obj, "value");
        if (a() == 0 || a() == j()) {
            int a2 = a();
            k(Math.max(a2 + a2, 8));
        }
        l(this.d, niuVar.b);
        if (niuVar.c()) {
            int i = this.d;
            nit b2 = mam.b(niuVar);
            hgz.at(b2);
            m(i, new mam(b2, obj));
        } else {
            int i2 = this.d;
            this.e[i2 + i2 + 1] = niuVar.b(obj);
        }
        this.d++;
    }

    public final byte[] g(int i) {
        return (byte[]) this.e[i + i];
    }

    public final byte[][] i() {
        byte[][] bArr = new byte[a()];
        Object[] objArr = this.e;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, a());
        } else {
            for (int i = 0; i < this.d; i++) {
                int i2 = i + i;
                bArr[i2] = g(i);
                bArr[i2 + 1] = o(i);
            }
        }
        return bArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.d; i++) {
            if (i != 0) {
                sb.append(',');
            }
            String str = new String(g(i), StandardCharsets.US_ASCII);
            sb.append(str);
            sb.append('=');
            if (str.endsWith("-bin")) {
                sb.append(c.i(o(i)));
            } else {
                sb.append(new String(o(i), StandardCharsets.US_ASCII));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public niy(int i, Object[] objArr) {
        this.d = i;
        this.e = objArr;
    }

    public niy(byte[]... bArr) {
        this(bArr.length >> 1, bArr);
    }
}
