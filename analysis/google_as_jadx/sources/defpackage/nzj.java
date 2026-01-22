package defpackage;

import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: nzj  reason: default package */
/* loaded from: classes.dex */
public final class nzj {
    public static final nzj a;
    private static final nzh[] f;
    final boolean b = true;
    public final String[] c;
    public final String[] d;
    public final boolean e;

    static {
        nzh[] nzhVarArr = {nzh.TLS_AES_128_GCM_SHA256, nzh.TLS_AES_256_GCM_SHA384, nzh.TLS_CHACHA20_POLY1305_SHA256, nzh.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, nzh.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, nzh.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, nzh.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, nzh.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, nzh.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, nzh.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, nzh.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, nzh.TLS_RSA_WITH_AES_128_GCM_SHA256, nzh.TLS_RSA_WITH_AES_256_GCM_SHA384, nzh.TLS_RSA_WITH_AES_128_CBC_SHA, nzh.TLS_RSA_WITH_AES_256_CBC_SHA, nzh.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        f = nzhVarArr;
        nzi nziVar = new nzi();
        nziVar.a(nzhVarArr);
        nziVar.c(nzu.TLS_1_3, nzu.TLS_1_2);
        nziVar.b();
        nzj nzjVar = new nzj(nziVar);
        a = nzjVar;
        nzi nziVar2 = new nzi(nzjVar);
        nziVar2.c(nzu.TLS_1_3, nzu.TLS_1_2, nzu.TLS_1_1, nzu.TLS_1_0);
        nziVar2.b();
    }

    public nzj(nzi nziVar) {
        this.c = (String[]) nziVar.b;
        this.d = (String[]) nziVar.c;
        this.e = nziVar.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nzj)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        nzj nzjVar = (nzj) obj;
        boolean z = nzjVar.b;
        if (!Arrays.equals(this.c, nzjVar.c) || !Arrays.equals(this.d, nzjVar.d) || this.e != nzjVar.e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.c) + 527) * 31) + Arrays.hashCode(this.d)) * 31) + (!this.e ? 1 : 0);
    }

    public final String toString() {
        List a2;
        nzh a3;
        String list;
        nzu nzuVar;
        String[] strArr = this.c;
        int i = 0;
        if (strArr == null) {
            a2 = null;
        } else {
            nzh[] nzhVarArr = new nzh[strArr.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                nzh nzhVar = nzh.TLS_RSA_WITH_NULL_MD5;
                if (str.startsWith("SSL_")) {
                    a3 = nzh.a("TLS_".concat(String.valueOf(str.substring(4))));
                } else {
                    a3 = nzh.a(str);
                }
                nzhVarArr[i2] = a3;
                i2++;
            }
            a2 = nzv.a(nzhVarArr);
        }
        if (a2 == null) {
            list = "[use default]";
        } else {
            list = a2.toString();
        }
        nzu[] nzuVarArr = new nzu[this.d.length];
        while (true) {
            String[] strArr3 = this.d;
            if (i < strArr3.length) {
                String str2 = strArr3[i];
                nzu nzuVar2 = nzu.TLS_1_3;
                if ("TLSv1.3".equals(str2)) {
                    nzuVar = nzu.TLS_1_3;
                } else if ("TLSv1.2".equals(str2)) {
                    nzuVar = nzu.TLS_1_2;
                } else if ("TLSv1.1".equals(str2)) {
                    nzuVar = nzu.TLS_1_1;
                } else if ("TLSv1".equals(str2)) {
                    nzuVar = nzu.TLS_1_0;
                } else if ("SSLv3".equals(str2)) {
                    nzuVar = nzu.SSL_3_0;
                } else {
                    throw new IllegalArgumentException("Unexpected TLS version: ".concat(String.valueOf(str2)));
                }
                nzuVarArr[i] = nzuVar;
                i++;
            } else {
                return "ConnectionSpec(cipherSuites=" + list + ", tlsVersions=" + String.valueOf(nzv.a(nzuVarArr)) + ", supportsTlsExtensions=" + this.e + ")";
            }
        }
    }
}
