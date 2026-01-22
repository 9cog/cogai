package defpackage;

import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* renamed from: okl */
/* loaded from: classes.dex */
public final class okl {
    public static final boolean A(String str, boolean z) {
        String a = ors.a(str);
        if (a != null) {
            return Boolean.parseBoolean(a);
        }
        return z;
    }

    public static /* synthetic */ int B(String str, int i, int i2, int i3, int i4) {
        int i5;
        if ((i4 & 4) != 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        int i6 = i2 | (i5 ^ 1);
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return y(str, i, i6, i3);
    }

    private static final void D(oei oeiVar, Throwable th) {
        oeiVar.bN(obr.j(th));
        throw th;
    }

    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(oei oeiVar) {
        String str;
        if (oeiVar instanceof DispatchedContinuation) {
            return ((DispatchedContinuation) oeiVar).toString();
        }
        try {
            str = oeiVar + "@" + b(oeiVar);
        } catch (Throwable th) {
            str = obr.j(th);
        }
        Throwable a = ocd.a(str);
        String str2 = str;
        if (a != null) {
            str2 = oeiVar.getClass().getName() + "@" + b(oeiVar);
        }
        return (String) str2;
    }

    public static final long d(long j) {
        long f;
        int i = oiw.b;
        if (j <= 0) {
            return 0L;
        }
        long i2 = ogy.i(999999L, oiy.a);
        if (oiw.j(j)) {
            if (!oiw.g(i2) && (i2 ^ j) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
        } else if (oiw.j(i2)) {
            j = i2;
        } else if ((((int) j) & 1) == (((int) i2) & 1)) {
            long c = oiw.c(j) + oiw.c(i2);
            if (oiw.i(j)) {
                if (c >= -4611686018426999999L && c < 4611686018427000000L) {
                    int i3 = oix.a;
                    f = c + c;
                } else {
                    f = ogy.f(ogy.h(c));
                }
                j = f;
            } else if (c >= -4611686018426L && c < 4611686018427L) {
                int i4 = oix.a;
                long g = ogy.g(c);
                j = g + g;
            } else {
                j = ogy.f(ogl.m(c, -4611686018427387903L, 4611686018427387903L));
            }
        } else if (oiw.h(j)) {
            j = oiw.l(oiw.c(j), oiw.c(i2));
        } else {
            j = oiw.l(oiw.c(i2), oiw.c(j));
        }
        return oiw.b(j);
    }

    public static final Object e(long j, oei oeiVar) {
        if (j > 0) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
            cancellableContinuationImpl.q();
            if (j < Long.MAX_VALUE) {
                f(cancellableContinuationImpl.b).c(j, cancellableContinuationImpl);
            }
            Object a = cancellableContinuationImpl.a();
            if (a == oeq.a) {
                ogl.F(oeiVar);
            }
            if (a == oeq.a) {
                return a;
            }
        }
        return ocn.a;
    }

    public static final oko f(oeo oeoVar) {
        oko okoVar;
        oel oelVar = oeoVar.get(oek.b);
        if (oelVar instanceof oko) {
            okoVar = (oko) oelVar;
        } else {
            okoVar = null;
        }
        if (okoVar == null) {
            return okm.a;
        }
        return okoVar;
    }

    public static final CancellationException g(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final void h(DispatchedTask dispatchedTask, oei oeiVar, boolean z) {
        Object c;
        omk omkVar;
        Object g = dispatchedTask.g();
        Throwable k = dispatchedTask.k(g);
        if (k != null) {
            c = obr.j(k);
        } else {
            c = dispatchedTask.c(g);
        }
        if (z) {
            ogo.c(oeiVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) oeiVar;
            oei oeiVar2 = dispatchedContinuation.b;
            Object obj = dispatchedContinuation.d;
            oeo e = oeiVar2.e();
            Object b = oru.b(e, obj);
            if (b != oru.a) {
                omkVar = okb.c(oeiVar2, e, b);
            } else {
                omkVar = null;
            }
            try {
                dispatchedContinuation.b.bN(c);
                if (omkVar != null && !omkVar.S()) {
                    return;
                }
                oru.c(e, b);
                return;
            } catch (Throwable th) {
                if (omkVar == null || omkVar.S()) {
                    oru.c(e, b);
                }
                throw th;
            }
        }
        oeiVar.bN(c);
    }

    public static final boolean i(int i) {
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public static final oku j(olm olmVar, boolean z, olq olqVar) {
        if (olmVar instanceof olt) {
            return ((olt) olmVar).G(z, olqVar);
        }
        return olmVar.bQ(olqVar.b(), z, new olp(olqVar));
    }

    public static final void k(oeo oeoVar, CancellationException cancellationException) {
        olm olmVar = (olm) oeoVar.get(olm.c);
        if (olmVar != null) {
            olmVar.s(cancellationException);
        }
    }

    public static final void l(oeo oeoVar) {
        olm olmVar = (olm) oeoVar.get(olm.c);
        if (olmVar != null) {
            m(olmVar);
        }
    }

    public static final void m(olm olmVar) {
        if (olmVar.t()) {
            return;
        }
        throw olmVar.p();
    }

    public static /* synthetic */ oku n(olm olmVar, olq olqVar) {
        return j(olmVar, true, olqVar);
    }

    public static final okd p(Executor executor) {
        if (executor instanceof okr) {
            okr okrVar = (okr) executor;
        }
        return new ole(executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x003a A[LOOP:0: B:37:0x0000->B:66:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0039 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int q(String str, int i, int i2, boolean z) {
        boolean z2;
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt < ' ') {
                if (charAt == '\t') {
                    charAt = '\t';
                }
                z2 = true;
                if (z2 == (!z)) {
                    return i;
                }
                i++;
            }
            if (charAt < 127 && ((charAt < '0' || charAt >= ':') && ((charAt < 'a' || charAt >= '{') && ((charAt < 'A' || charAt >= '[') && charAt != ':')))) {
                z2 = false;
                if (z2 == (!z)) {
                }
            }
            z2 = true;
            if (z2 == (!z)) {
            }
        }
        return i2;
    }

    public static final osu s(String str) {
        osu osuVar = new osu(str);
        osu.b.put(str, osuVar);
        return osuVar;
    }

    public static final String t(Certificate certificate) {
        ogo.e(certificate, "certificate");
        if (certificate instanceof X509Certificate) {
            ogo.e(certificate, "<this>");
            oym oymVar = oym.a;
            byte[] encoded = ((X509Certificate) certificate).getPublicKey().getEncoded();
            ogo.d(encoded, "getEncoded(...)");
            ogo.e(encoded, "<this>");
            ogo.e(encoded, "<this>");
            int length = encoded.length;
            long j = length;
            nxl.v(j, 0L, j);
            oym oymVar2 = new oym(obr.be(encoded, length));
            byte[] bArr = oymVar2.b;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr, 0, oymVar2.b());
            byte[] digest = messageDigest.digest();
            ogo.b(digest);
            return "sha256/".concat(new oym(digest).c());
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public static final int u(String str, String str2, int i) {
        int length = str.length();
        while (i < length) {
            if (ogy.x(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return str.length();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [oei, oey] */
    public static final Object v(oro oroVar, Object obj, ofx ofxVar) {
        ojv ojvVar;
        try {
            if (!(ofxVar instanceof oev)) {
                ojvVar = ogl.G(ofxVar, obj, oroVar);
            } else {
                ogy.c(ofxVar, 2);
                ojvVar = ofxVar.a(obj, oroVar);
            }
        } catch (Throwable th) {
            ojvVar = new ojv(th);
        }
        oeq oeqVar = oeq.a;
        if (ojvVar != oeqVar) {
            Object C = oroVar.C(ojvVar);
            if (C == olu.b) {
                return oeq.a;
            }
            if (C instanceof ojv) {
                Throwable th2 = ((ojv) C).b;
                ?? r1 = oroVar.e;
                if (okk.b && (r1 instanceof oey)) {
                    throw orq.a(th2, r1);
                }
                throw th2;
            }
            return olu.b(C);
        }
        return oeqVar;
    }

    public static final void w(oei oeiVar, oei oeiVar2) {
        try {
            oqx.a(ogl.I(oeiVar), ocn.a);
        } catch (Throwable th) {
            D(oeiVar2, th);
        }
    }

    public static final void x(ofx ofxVar, Object obj, oei oeiVar) {
        try {
            oqx.a(ogl.I(ogl.H(ofxVar, obj, oeiVar)), ocn.a);
        } catch (Throwable th) {
            D(oeiVar, th);
        }
    }

    public static final int y(String str, int i, int i2, int i3) {
        return (int) z(str, i, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long z(String str, long j, long j2, long j3) {
        int i;
        Long valueOf;
        String a = ors.a(str);
        if (a == null) {
            return j;
        }
        int length = a.length();
        if (length != 0) {
            boolean z = false;
            char charAt = a.charAt(0);
            long j4 = -9223372036854775807L;
            if (ogo.a(charAt, 48) < 0) {
                i = 1;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            j4 = Long.MIN_VALUE;
                            z = true;
                        }
                    }
                }
            } else {
                i = 0;
            }
            long j5 = -256204778801521550L;
            boolean z2 = z;
            long j6 = 0;
            long j7 = -256204778801521550L;
            while (i < length) {
                int m = ogo.m(a.charAt(i));
                if (m >= 0) {
                    if (j6 < j7) {
                        if (j7 == j5) {
                            j7 = -922337203685477580L;
                            if (j6 < -922337203685477580L) {
                            }
                        }
                    }
                    long j8 = j6 * 10;
                    long j9 = m;
                    if (j8 >= j4 + j9) {
                        j6 = j8 - j9;
                        i++;
                        j5 = -256204778801521550L;
                    }
                }
            }
            if (z2) {
                valueOf = Long.valueOf(j6);
            } else {
                valueOf = Long.valueOf(-j6);
            }
            if (valueOf == null) {
                long longValue = valueOf.longValue();
                if (j2 <= longValue && longValue <= j3) {
                    return longValue;
                }
                throw new IllegalStateException("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + "'");
            }
            throw new IllegalStateException("System property '" + str + "' has unrecognized value '" + a + "'");
        }
        valueOf = null;
        if (valueOf == null) {
        }
    }

    public final synchronized osu r(String str) {
        osu osuVar;
        String str2;
        ogo.e(str, "javaName");
        osuVar = (osu) osu.b.get(str);
        if (osuVar == null) {
            Map map = osu.b;
            if (ogy.Q(str, "TLS_")) {
                String substring = str.substring(4);
                ogo.d(substring, "substring(...)");
                str2 = "SSL_".concat(String.valueOf(substring));
            } else if (ogy.Q(str, "SSL_")) {
                String substring2 = str.substring(4);
                ogo.d(substring2, "substring(...)");
                str2 = "TLS_".concat(String.valueOf(substring2));
            } else {
                str2 = str;
            }
            osuVar = (osu) map.get(str2);
            if (osuVar == null) {
                osuVar = new osu(str);
            }
            osu.b.put(str, osuVar);
        }
        return osuVar;
    }
}
