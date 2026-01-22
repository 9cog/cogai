package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: mnh  reason: default package */
/* loaded from: classes.dex */
public abstract class mnh extends mmr {
    private static final Logger a = Logger.getLogger(mnh.class.getName());
    public static final boolean e = mqo.a;
    public nzl f;

    public static int G(int i, mmy mmyVar) {
        return Y(i) + H(mmyVar);
    }

    public static int H(mmy mmyVar) {
        return P(mmyVar.d());
    }

    public static int I(int i, int i2) {
        return Y(i) + L(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int J(int i, mpk mpkVar, mpz mpzVar) {
        int Y = Y(i);
        return Y + Y + ((mmh) mpkVar).getSerializedSize(mpzVar);
    }

    public static int K(int i, int i2) {
        return Y(i) + L(i2);
    }

    public static int L(int i) {
        return ac(i);
    }

    public static int M(int i, long j) {
        return Y(i) + ac(j);
    }

    public static int N(int i, mox moxVar) {
        return Y(i) + O(moxVar);
    }

    public static int O(mox moxVar) {
        int i;
        if (moxVar.b != null) {
            i = moxVar.b.d();
        } else if (moxVar.a != null) {
            i = moxVar.a.getSerializedSize();
        } else {
            i = 0;
        }
        return P(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int P(int i) {
        return aa(i) + i;
    }

    public static int Q(mpk mpkVar) {
        return P(mpkVar.getSerializedSize());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int R(mpk mpkVar, mpz mpzVar) {
        return P(((mmh) mpkVar).getSerializedSize(mpzVar));
    }

    public static int S(int i, int i2) {
        return Y(i) + T(i2);
    }

    public static int T(int i) {
        return aa(ad(i));
    }

    public static int U(int i, long j) {
        return Y(i) + V(j);
    }

    public static int V(long j) {
        return ac(ae(j));
    }

    public static int W(int i, String str) {
        return Y(i) + X(str);
    }

    public static int X(String str) {
        int length;
        try {
            length = mqq.b(str);
        } catch (mqp unused) {
            length = str.getBytes(mop.a).length;
        }
        return P(length);
    }

    public static int Y(int i) {
        return aa(mqt.c(i, 0));
    }

    public static int Z(int i, int i2) {
        return Y(i) + aa(i2);
    }

    public static int aa(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int ab(int i, long j) {
        return Y(i) + ac(j);
    }

    public static int ac(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int ad(int i) {
        return (i >> 31) ^ (i + i);
    }

    public static long ae(long j) {
        return (j >> 63) ^ (j + j);
    }

    public static mnh af(byte[] bArr) {
        return new mnf(bArr, 0, bArr.length);
    }

    public static int ar(int i) {
        return Y(i) + 1;
    }

    public static int as(int i) {
        return Y(i) + 8;
    }

    public static int at(int i) {
        return Y(i) + 4;
    }

    public static int au(int i) {
        return Y(i) + 8;
    }

    public static int av(int i) {
        return Y(i) + 4;
    }

    public static int aw(int i) {
        return Y(i) + 4;
    }

    public static int ax(int i) {
        return Y(i) + 8;
    }

    public abstract void A(int i, int i2);

    public abstract void B(int i, int i2);

    public abstract void C(int i);

    public abstract void D(int i, long j);

    public abstract void E(long j);

    public abstract void F(byte[] bArr, int i);

    @Override // defpackage.mmr
    public abstract void a(byte[] bArr, int i, int i2);

    public final void ag() {
        if (b() == 0) {
            return;
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ah(String str, mqp mqpVar) {
        a.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) mqpVar);
        byte[] bytes = str.getBytes(mop.a);
        try {
            int length = bytes.length;
            C(length);
            a(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new mng(e2);
        }
    }

    public final void ai(int i, double d) {
        q(i, Double.doubleToRawLongBits(d));
    }

    public final void aj(double d) {
        r(Double.doubleToRawLongBits(d));
    }

    public final void ak(int i, float f) {
        o(i, Float.floatToRawIntBits(f));
    }

    public final void al(float f) {
        p(Float.floatToRawIntBits(f));
    }

    @Deprecated
    public final void am(mpk mpkVar) {
        mpkVar.writeTo(this);
    }

    public final void an(int i, int i2) {
        B(i, ad(i2));
    }

    public final void ao(int i) {
        C(ad(i));
    }

    public final void ap(int i, long j) {
        D(i, ae(j));
    }

    public final void aq(long j) {
        E(ae(j));
    }

    public abstract int b();

    public abstract void j(byte b);

    public abstract void l(int i, boolean z);

    public abstract void m(int i, mmy mmyVar);

    public abstract void n(mmy mmyVar);

    public abstract void o(int i, int i2);

    public abstract void p(int i);

    public abstract void q(int i, long j);

    public abstract void r(long j);

    public abstract void s(int i, int i2);

    public abstract void t(int i);

    public abstract void u(int i, mpk mpkVar, mpz mpzVar);

    public abstract void v(mpk mpkVar);

    public abstract void w(int i, mpk mpkVar);

    public abstract void x(int i, mmy mmyVar);

    public abstract void y(int i, String str);

    public abstract void z(String str);
}
