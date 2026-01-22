package defpackage;

import android.os.Parcel;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.net.Authenticator;
import java.net.IDN;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
/* compiled from: PG */
/* renamed from: nxl  reason: default package */
/* loaded from: classes.dex */
public class nxl {
    public nxl() {
    }

    public static boolean A() {
        return ogo.i("Dalvik", System.getProperty("java.vm.name"));
    }

    public static int B(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException(bfn.d(i, i3, "PROTOCOL_ERROR padding ", " > remaining length "));
    }

    public static ovo C(int i) {
        ovo[] values;
        for (ovo ovoVar : ovo.values()) {
            if (ovoVar.o == i) {
                return ovoVar;
            }
        }
        return null;
    }

    public static ove D(String str) {
        otn otnVar;
        int i;
        String str2;
        if (ogy.Q(str, "HTTP/1.")) {
            i = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        otnVar = otn.b;
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                } else {
                    otnVar = otn.a;
                }
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (ogy.Q(str, "ICY ")) {
            otnVar = otn.a;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                String substring = str.substring(i, i2);
                ogo.d(substring, "substring(...)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() > i2) {
                    if (str.charAt(i2) == ' ') {
                        str2 = str.substring(i + 4);
                        ogo.d(str2, "substring(...)");
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                } else {
                    str2 = "";
                }
                return new ove(otnVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        }
        throw new ProtocolException("Unexpected status line: ".concat(str));
    }

    public static String E(otj otjVar) {
        String b = otjVar.b();
        String c = otjVar.c();
        if (c != null) {
            return a.ap(c, b, "?");
        }
        return b;
    }

    public static boolean F(String str) {
        ogo.e(str, "method");
        if (!ogo.i(str, "GET") && !ogo.i(str, "HEAD")) {
            return true;
        }
        return false;
    }

    public static String G(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        String format = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        ogo.d(format, "format(...)");
        return format;
    }

    public static void H(oua ouaVar, ouc oucVar, String str) {
        Logger logger = oue.b;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        ogo.d(format, "format(...)");
        logger.fine(oucVar.b + " " + format + ": " + ouaVar.a);
    }

    public static ots I(ots otsVar) {
        otu otuVar;
        if (otsVar != null) {
            otuVar = otsVar.g;
        } else {
            otuVar = null;
        }
        if (otuVar != null) {
            otr otrVar = new otr(otsVar);
            otrVar.c = null;
            return otrVar.a();
        }
        return otsVar;
    }

    public static String J(String str) {
        InetAddress T;
        ogo.e(str, "<this>");
        int i = -1;
        int i2 = 0;
        if (ogy.y(str, ":")) {
            if (ogy.Q(str, "[") && ogy.z(str, "]")) {
                T = T(str, 1, str.length() - 1);
            } else {
                T = T(str, 0, str.length());
            }
            if (T == null) {
                return null;
            }
            byte[] address = T.getAddress();
            int length = address.length;
            if (length == 16) {
                ogo.b(address);
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                oyj oyjVar = new oyj();
                while (i2 < address.length) {
                    if (i2 == i) {
                        oyjVar.I(58);
                        i2 += i4;
                        if (i2 == 16) {
                            oyjVar.I(58);
                        }
                    } else {
                        if (i2 > 0) {
                            oyjVar.I(58);
                        }
                        oyjVar.Q((oty.z(address[i2]) << 8) | oty.z(address[i2 + 1]));
                        i2 += 2;
                    }
                }
                return oyjVar.l();
            } else if (length == 4) {
                return T.getHostAddress();
            } else {
                throw new AssertionError(a.am(str, "Invalid IPv6 address: '", "'"));
            }
        }
        try {
            String ascii = IDN.toASCII(str);
            ogo.d(ascii, "toASCII(...)");
            Locale locale = Locale.US;
            ogo.d(locale, "US");
            String lowerCase = ascii.toLowerCase(locale);
            ogo.d(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() != 0) {
                int length2 = lowerCase.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    char charAt = lowerCase.charAt(i7);
                    if (ogo.a(charAt, 31) > 0 && ogo.a(charAt, 127) < 0 && ogy.E(" #%/:?@[\\]", charAt, 0, 6) == -1) {
                    }
                    return null;
                }
                return lowerCase;
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    public static otw K(String str) {
        ogo.e(str, "javaName");
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return otw.c;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return otw.b;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return otw.a;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return otw.d;
            }
        } else if (str.equals("SSLv3")) {
            return otw.e;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(String.valueOf(str)));
    }

    public static int L(String str) {
        ogo.e(str, "scheme");
        if (ogo.i(str, "http")) {
            return 80;
        }
        if (!ogo.i(str, "https")) {
            return -1;
        }
        return 443;
    }

    public static /* synthetic */ String M(String str, int i, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z2 = false;
        boolean z3 = true;
        if (1 == (i3 & 1)) {
            i = 0;
        }
        if ((i3 & 4) == 0) {
            z2 = true;
        }
        boolean z4 = z & z2;
        ogo.e(str, "<this>");
        int i4 = i;
        while (i4 < i2) {
            char charAt = str.charAt(i4);
            if (charAt != '%') {
                if (charAt != '+' || !z4) {
                    i4++;
                }
            } else {
                z3 = z4;
            }
            oyj oyjVar = new oyj();
            oyjVar.N(str, i, i4);
            while (i4 < i2) {
                int codePointAt = str.codePointAt(i4);
                if (codePointAt == 37) {
                    int i5 = i4 + 2;
                    if (i5 < i2) {
                        int f = oty.f(str.charAt(i4 + 1));
                        int f2 = oty.f(str.charAt(i5));
                        if (f != -1 && f2 != -1) {
                            oyjVar.I((f << 4) + f2);
                            i4 = Character.charCount(37) + i5;
                        } else {
                            codePointAt = 37;
                            oyjVar.O(codePointAt);
                            i4 += Character.charCount(codePointAt);
                        }
                    } else {
                        codePointAt = 37;
                    }
                }
                if (codePointAt == 43 && z3) {
                    oyjVar.I(32);
                    i4++;
                }
                oyjVar.O(codePointAt);
                i4 += Character.charCount(codePointAt);
            }
            return oyjVar.l();
        }
        String substring = str.substring(i, i2);
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public static List N(String str) {
        ogo.e(str, "<this>");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int E = ogy.E(str, '&', i, 4);
            if (E == -1) {
                E = str.length();
            }
            int E2 = ogy.E(str, '=', i, 4);
            if (E2 != -1 && E2 <= E) {
                String substring = str.substring(i, E2);
                ogo.d(substring, "substring(...)");
                arrayList.add(substring);
                String substring2 = str.substring(E2 + 1, E);
                ogo.d(substring2, "substring(...)");
                arrayList.add(substring2);
            } else {
                String substring3 = str.substring(i, E);
                ogo.d(substring3, "substring(...)");
                arrayList.add(substring3);
                arrayList.add(null);
            }
            i = E + 1;
        }
        return arrayList;
    }

    public static /* synthetic */ String O(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        int i4;
        int i5;
        boolean z5;
        boolean z6;
        boolean z7;
        char c;
        int i6;
        String str3;
        if ((i3 & 2) != 0) {
            i4 = str.length();
        } else {
            i4 = i2;
        }
        boolean z8 = false;
        boolean z9 = true;
        if (1 == (i3 & 1)) {
            i5 = 0;
        } else {
            i5 = i;
        }
        if ((i3 & 8) != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        boolean z10 = z5 & z;
        if ((i3 & 16) != 0) {
            z6 = false;
        } else {
            z6 = true;
        }
        boolean z11 = z6 & z2;
        if ((i3 & 32) != 0) {
            z7 = false;
        } else {
            z7 = true;
        }
        boolean z12 = z7 & z3;
        if ((i3 & 64) == 0) {
            z8 = true;
        }
        boolean z13 = z8 & z4;
        ogo.e(str, "<this>");
        int i7 = i5;
        while (i7 < i4) {
            int codePointAt = str.codePointAt(i7);
            int i8 = 43;
            int i9 = 127;
            if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z13) && !ogy.x(str2, (char) codePointAt) && (codePointAt != 37 || (z10 && (!z11 || U(str, i7, i4)))))) {
                if (codePointAt == 43 && z12) {
                    z12 = true;
                } else {
                    i7 += Character.charCount(codePointAt);
                }
            }
            oyj oyjVar = new oyj();
            oyjVar.N(str, i5, i7);
            oyj oyjVar2 = null;
            while (i7 < i4) {
                int codePointAt2 = str.codePointAt(i7);
                if (z10) {
                    if (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12) {
                        if (codePointAt2 == 13) {
                            codePointAt2 = 13;
                        }
                    }
                    c = '%';
                    i7 += Character.charCount(codePointAt2);
                    z9 = true;
                    i8 = 43;
                    i9 = 127;
                }
                if (codePointAt2 == i8 && z12) {
                    if (z9 != z10) {
                        str3 = "%2B";
                    } else {
                        str3 = "+";
                    }
                    oyjVar.R(str3);
                    c = '%';
                    i7 += Character.charCount(codePointAt2);
                    z9 = true;
                    i8 = 43;
                    i9 = 127;
                } else {
                    if (codePointAt2 >= 32 && codePointAt2 != i9) {
                        if ((codePointAt2 < 128 || z13) && !ogy.x(str2, (char) codePointAt2)) {
                            if (codePointAt2 == 37) {
                                if (z10 && (!z11 || U(str, i7, i4))) {
                                    i6 = 37;
                                }
                            } else {
                                i6 = codePointAt2;
                            }
                            oyjVar.O(codePointAt2);
                            codePointAt2 = i6;
                            c = '%';
                            i7 += Character.charCount(codePointAt2);
                            z9 = true;
                            i8 = 43;
                            i9 = 127;
                        }
                    }
                    if (oyjVar2 == null) {
                        oyjVar2 = new oyj();
                    }
                    oyjVar2.O(codePointAt2);
                    while (!oyjVar2.z()) {
                        byte d = oyjVar2.d();
                        oyjVar.I(37);
                        oyjVar.I(otj.a[(d & 255) >> 4]);
                        oyjVar.I(otj.a[d & 15]);
                    }
                    c = '%';
                    i7 += Character.charCount(codePointAt2);
                    z9 = true;
                    i8 = 43;
                    i9 = 127;
                }
            }
            return oyjVar.l();
        }
        String substring = str.substring(i5, i4);
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public static void P(String str) {
        if (str.length() > 0) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt < '!' || charAt >= 127) {
                    throw new IllegalArgumentException(oty.k("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static void Q(String str, String str2) {
        String concat;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && (charAt < ' ' || charAt >= 127)) {
                String k = oty.k("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2);
                if (oty.w(str2)) {
                    concat = "";
                } else {
                    concat = ": ".concat(String.valueOf(str));
                }
                throw new IllegalArgumentException(String.valueOf(k).concat(concat));
            }
        }
    }

    public static otg R(SSLSession sSLSession) {
        List list;
        ogo.e(sSLSession, "<this>");
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            if (!ogo.i(cipherSuite, "TLS_NULL_WITH_NULL_NULL") && !ogo.i(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                osu r = osu.t.r(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol != null) {
                    if (!ogo.i("NONE", protocol)) {
                        otw otwVar = otw.a;
                        otw K = K(protocol);
                        try {
                            list = V(sSLSession.getPeerCertificates());
                        } catch (SSLPeerUnverifiedException unused) {
                            list = odc.a;
                        }
                        return new otg(K, r, V(sSLSession.getLocalCertificates()), new ote(list));
                    }
                    throw new IOException("tlsVersion == NONE");
                }
                throw new IllegalStateException("tlsVersion == null");
            }
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List, java.lang.Object] */
    public static par S(String str, njz njzVar, Map map) {
        if (njzVar == null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (par parVar : map.values()) {
                arrayList.add(parVar.b);
            }
            par parVar2 = new par(str);
            parVar2.a.addAll(arrayList);
            njzVar = new njz(parVar2);
        }
        HashMap hashMap = new HashMap(map);
        for (njc njcVar : njzVar.b) {
            par parVar3 = (par) hashMap.remove(njcVar.b);
            if (parVar3 != null) {
                if (parVar3.b != njcVar) {
                    String str2 = njcVar.b;
                    throw new IllegalStateException("Bound method for " + str2 + " not same instance as method in service descriptor");
                }
            } else {
                throw new IllegalStateException("No method bound for descriptor entry ".concat(njcVar.b));
            }
        }
        if (hashMap.size() <= 0) {
            return new par(njzVar, map);
        }
        throw new IllegalStateException("No entry in descriptor matching bound method ".concat(((njc) ((par) hashMap.values().iterator().next()).b).b));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InetAddress T(String str, int i, int i2) {
        int i3;
        byte[] bArr = new byte[16];
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        while (true) {
            if (i >= i2) {
                break;
            } else if (i6 != 16) {
                int i7 = i + 2;
                if (i7 <= i2 && ogy.P(str, "::", i)) {
                    if (i4 == -1) {
                        i6 += 2;
                        if (i7 == i2) {
                            i4 = i6;
                            break;
                        }
                        i4 = i6;
                        i5 = i7;
                        int i8 = 0;
                        i = i5;
                        while (i < i2) {
                        }
                        i3 = i - i5;
                        return i3 == 0 ? null : null;
                    }
                    return null;
                }
                if (i6 != 0) {
                    if (ogy.P(str, ":", i)) {
                        i++;
                    } else if (ogy.P(str, ".", i)) {
                        int i9 = i6 - 2;
                        int i10 = i9;
                        while (i5 < i2) {
                            if (i10 != 16) {
                                if (i10 != i9) {
                                    if (str.charAt(i5) == '.') {
                                        i5++;
                                    } else {
                                        return null;
                                    }
                                }
                                int i11 = 0;
                                int i12 = i5;
                                while (i12 < i2) {
                                    char charAt = str.charAt(i12);
                                    if (ogo.a(charAt, 48) < 0 || ogo.a(charAt, 57) > 0) {
                                        break;
                                    }
                                    if (i11 == 0) {
                                        if (i5 == i12) {
                                            i11 = 0;
                                        } else {
                                            return null;
                                        }
                                    }
                                    i11 = ((i11 * 10) + charAt) - 48;
                                    if (i11 <= 255) {
                                        i12++;
                                    } else {
                                        return null;
                                    }
                                }
                                if (i12 - i5 != 0) {
                                    bArr[i10] = (byte) i11;
                                    i10++;
                                    i5 = i12;
                                } else {
                                    return null;
                                }
                            } else {
                                return null;
                            }
                        }
                        if (i10 == i6 + 2) {
                            i6 += 2;
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                }
                i5 = i;
                int i82 = 0;
                i = i5;
                while (i < i2) {
                    int f = oty.f(str.charAt(i));
                    if (f == -1) {
                        break;
                    }
                    i++;
                    i82 = (i82 << 4) + f;
                }
                i3 = i - i5;
                if (i3 == 0 && i3 <= 4) {
                    int i13 = i6 + 1;
                    bArr[i6] = (byte) (255 & (i82 >>> 8));
                    i6 += 2;
                    bArr[i13] = (byte) (i82 & 255);
                }
            } else {
                return null;
            }
        }
        if (i6 != 16) {
            if (i4 != -1) {
                int i14 = i6 - i4;
                System.arraycopy(bArr, i4, bArr, 16 - i14, i14);
                Arrays.fill(bArr, i4, (16 - i6) + i4, (byte) 0);
            } else {
                return null;
            }
        }
        return InetAddress.getByAddress(bArr);
    }

    private static boolean U(String str, int i, int i2) {
        int i3 = i + 2;
        if (i3 < i2 && str.charAt(i) == '%' && oty.f(str.charAt(i + 1)) != -1 && oty.f(str.charAt(i3)) != -1) {
            return true;
        }
        return false;
    }

    private static List V(Certificate[] certificateArr) {
        if (certificateArr != null) {
            return oty.n(Arrays.copyOf(certificateArr, certificateArr.length));
        }
        return odc.a;
    }

    public static Set g(Map map, String str) {
        nkc nkcVar;
        boolean z;
        List f = nsg.f(map, str);
        if (f == null) {
            return null;
        }
        EnumSet noneOf = EnumSet.noneOf(nkc.class);
        for (Object obj : f) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int intValue = d.intValue();
                boolean z2 = true;
                if (intValue == d.doubleValue()) {
                    z = true;
                } else {
                    z = false;
                }
                hgz.U(z, "Status code %s is not integral", obj);
                nkcVar = nkf.c(intValue).n;
                if (nkcVar.r != d.intValue()) {
                    z2 = false;
                }
                hgz.U(z2, "Status code %s is not valid", obj);
            } else if (obj instanceof String) {
                try {
                    nkc nkcVar2 = nkc.OK;
                    nkcVar = (nkc) Enum.valueOf(nkc.class, (String) obj);
                } catch (IllegalArgumentException e) {
                    throw new laj(bfn.e(obj, "Status code ", " is not valid"), e);
                }
            } else {
                throw new laj("Can not convert status code " + String.valueOf(obj) + " to Status.Code, because its type is " + String.valueOf(obj.getClass()));
            }
            noneOf.add(nkcVar);
        }
        return DesugarCollections.unmodifiableSet(noneOf);
    }

    public static /* synthetic */ String h(int i) {
        if (i != 1) {
            return "OUTBOUND";
        }
        return "INBOUND";
    }

    public static PasswordAuthentication i(String str, InetAddress inetAddress, int i) {
        URL url;
        try {
            url = new URL("https", str, i, "");
        } catch (MalformedURLException unused) {
            nuw.a.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl$1", "requestPasswordAuthentication", "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", str});
            url = null;
        }
        return Authenticator.requestPasswordAuthentication(str, inetAddress, i, "https", "", null, url, Authenticator.RequestorType.PROXY);
    }

    public static nsk j() {
        if (nvb.a == null) {
            return new nvb();
        }
        return new nof();
    }

    public static int k(Parcel parcel, nkf nkfVar) {
        int i = nkfVar.n.r;
        String str = nkfVar.o;
        if (str != null && str.length() > 1000) {
            str = str.substring(0, 1000);
        }
        int i2 = i << 16;
        if (str != null) {
            int i3 = i2 | 32;
            parcel.writeString(str);
            return i3;
        }
        return i2;
    }

    public static nkf l(int i, Parcel parcel) {
        int i2 = i >> 16;
        int i3 = i & 32;
        nkf c = nkf.c(i2 & 255);
        if (i3 != 0) {
            return c.f(parcel.readString());
        }
        return c;
    }

    public static void m(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(0);
        parcel.writeInt(i);
        parcel.setDataPosition(dataPosition);
    }

    public static boolean n(int i, int i2) {
        if ((i & i2) != 0) {
            return true;
        }
        return false;
    }

    public static void p(aaz aazVar, nju njuVar) {
        if (aazVar.a == aay.DESTROYED) {
            ((nxa) njuVar).d();
        } else {
            aazVar.a(new nkw(njuVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ServiceLoader, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ServiceLoader] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List, java.util.ArrayList] */
    public static List q(Class cls, Iterable iterable, ClassLoader classLoader, nkb nkbVar) {
        ?? load;
        if (r(classLoader)) {
            load = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                Object obj = null;
                try {
                    obj = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                } catch (ClassCastException unused) {
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                }
                if (obj != null) {
                    load.add(obj);
                }
            }
        } else {
            load = ServiceLoader.load(cls, classLoader);
            if (!load.iterator().hasNext()) {
                load = ServiceLoader.load(cls);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : load) {
            nkbVar.b(obj2);
            arrayList.add(obj2);
        }
        Collections.sort(arrayList, Collections.reverseOrder(new nka(nkbVar)));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static boolean r(ClassLoader classLoader) {
        try {
            Class.forName("android.app.Application", false, classLoader);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void s(njc njcVar, njw njwVar, String str, Map map) {
        par parVar = new par(njcVar, njwVar, (byte[]) null);
        njc njcVar2 = (njc) parVar.b;
        hgz.ak(str.equals(njcVar2.c), "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, njcVar2.b);
        String str2 = njcVar2.b;
        hgz.aq(!map.containsKey(str2), "Method by same name already registered: %s", str2);
        map.put(str2, parVar);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.concurrent.Executor, java.lang.Object] */
    public static nxl t(njv njvVar, niy niyVar, njw njwVar) {
        man H;
        nkf nkfVar;
        nwl nwlVar = (nwl) njvVar;
        nls nlsVar = (nls) nwlVar.a.a().a(nlt.a);
        njc njcVar = nwlVar.b;
        boolean z = njcVar.f;
        String str = njcVar.c;
        if (!z || (H = (man) ((ConcurrentHashMap) nlsVar.b).get(str)) == null) {
            Object obj = nlsVar.d;
            int i = nlsVar.a;
            par parVar = (par) ((pac) obj).a;
            nkz nkzVar = (nkz) ((lgy) parVar.b).getOrDefault(str, parVar.a);
            if (nkzVar instanceof nkp) {
                H = ((nkp) nkzVar).b();
            } else {
                try {
                    H = mgb.I(nkzVar.a(i));
                } catch (Exception e) {
                    H = mgb.H(e);
                }
            }
            if (z) {
                ((ConcurrentHashMap) nlsVar.b).putIfAbsent(str, H);
                mgb.Q(H, new nlr(nlsVar, str, H), lzj.a);
            }
        }
        if (!H.isDone()) {
            ?? r0 = nlsVar.c;
            nmv nmvVar = new nmv();
            mgb.Q(H, new nlq(njvVar, nmvVar, niyVar, njwVar), r0);
            return nmvVar;
        }
        try {
            nkfVar = (nkf) mgb.P(H);
        } catch (CancellationException | ExecutionException e2) {
            nkf e3 = nkf.j.e(e2);
            String message = e2.getMessage();
            if (message != null) {
                nkfVar = e3.f(message);
            } else {
                nkfVar = e3;
            }
        }
        if (nkfVar.h()) {
            return njwVar.a(njvVar, niyVar);
        }
        njvVar.a(nkfVar, new niy());
        return new nxl(null, null);
    }

    public static String u(int i) {
        if (i == 0) {
            return "0";
        }
        char c = ozm.a[(i >> 28) & 15];
        char[] cArr = ozm.a;
        int i2 = 0;
        char[] cArr2 = {c, cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        if (i2 >= 0) {
            if (i2 <= 8) {
                return new String(cArr2, i2, 8 - i2);
            }
            throw new IllegalArgumentException(a.ar(i2, "startIndex: ", " > endIndex: 8"));
        }
        throw new IndexOutOfBoundsException(a.ar(i2, "startIndex: ", ", endIndex: 8, size: 8"));
    }

    public static void v(long j, long j2, long j3) {
        if ((j2 | j3) >= 0 && j2 <= j && j - j2 >= j3) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
    }

    public static boolean w(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        ogo.e(bArr, "a");
        ogo.e(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
        r7 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String x(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        int z;
        int z2;
        int length = bArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = (i3 + length) / 2;
            while (i4 >= 0 && bArr[i4] != 10) {
                i4--;
            }
            int i5 = i4 + 1;
            int i6 = 1;
            while (true) {
                i2 = i5 + i6;
                if (bArr[i2] == 10) {
                    break;
                }
                i6++;
            }
            int i7 = i2 - i5;
            int i8 = i;
            boolean z3 = false;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (z3) {
                    z = 46;
                } else {
                    z = oty.z(bArr2[i8][i9]);
                }
                z2 = z - oty.z(bArr[i5 + i10]);
                if (z2 != 0) {
                    break;
                }
                i10++;
                i9++;
                if (i10 == i7) {
                    break;
                } else if (bArr2[i8].length == i9) {
                    if (i8 == bArr2.length - 1) {
                        break;
                    }
                    i8++;
                    z3 = true;
                    i9 = -1;
                } else {
                    z3 = false;
                }
            }
            if (z2 >= 0) {
                if (z2 <= 0) {
                    int i11 = i7 - i10;
                    int length2 = bArr2[i8].length - i9;
                    int length3 = bArr2.length;
                    for (int i12 = i8 + 1; i12 < length3; i12++) {
                        length2 += bArr2[i12].length;
                    }
                    if (length2 >= i11) {
                        if (length2 <= i11) {
                            Charset charset = StandardCharsets.UTF_8;
                            ogo.d(charset, "UTF_8");
                            return new String(bArr, i5, i7, charset);
                        }
                    }
                }
                i3 = i2 + 1;
            }
            length = i4;
        }
        return null;
    }

    public static boolean y() {
        oxc oxcVar = oxc.b;
        if (A()) {
            return true;
        }
        return false;
    }

    public static List z(List list) {
        ogo.e(list, "protocols");
        ArrayList<otn> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((otn) obj) != otn.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (otn otnVar : arrayList) {
            arrayList2.add(otnVar.g);
        }
        return arrayList2;
    }

    public final synchronized void o() {
    }

    public nxl(char[] cArr, byte[] bArr) {
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void f() {
    }

    public void W(long j) {
    }

    public void e(Object obj) {
    }
}
