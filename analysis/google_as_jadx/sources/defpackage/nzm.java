package defpackage;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
/* compiled from: PG */
/* renamed from: nzm  reason: default package */
/* loaded from: classes.dex */
public final class nzm implements HostnameVerifier {
    public static final nzm a = new nzm();
    private static final Pattern b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private nzm() {
    }

    private static List a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    private static final boolean b(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            if (length > 0 && str.lastIndexOf(46, length - 1) != -1) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ec, code lost:
        r1 = r3.d;
        r7 = new java.lang.String(r8, r1, r3.e - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01bb, code lost:
        throw new java.lang.IllegalStateException("Unexpected end of DN: ".concat(java.lang.String.valueOf(r3.a)));
     */
    @Override // javax.net.ssl.HostnameVerifier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean verify(String str, SSLSession sSLSession) {
        String str2;
        char[] cArr;
        char c;
        int i;
        int i2;
        char c2;
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            if (b.matcher(str).matches()) {
                List a2 = a(x509Certificate, 7);
                int size = a2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (!str.equalsIgnoreCase((String) a2.get(i3))) {
                    }
                }
                return false;
            }
            String lowerCase = str.toLowerCase(Locale.US);
            List a3 = a(x509Certificate, 2);
            int size2 = a3.size();
            int i4 = 0;
            boolean z = false;
            while (i4 < size2) {
                if (!b(lowerCase, (String) a3.get(i4))) {
                    i4++;
                    z = true;
                }
            }
            if (!z) {
                nzk nzkVar = new nzk(x509Certificate.getSubjectX500Principal());
                nzkVar.c = 0;
                nzkVar.d = 0;
                nzkVar.e = 0;
                nzkVar.f = 0;
                nzkVar.g = nzkVar.a.toCharArray();
                String c3 = nzkVar.c();
                if (c3 != null) {
                    while (true) {
                        String str3 = "";
                        int i5 = nzkVar.c;
                        int i6 = nzkVar.b;
                        if (i5 == i6) {
                            break;
                        }
                        char c4 = nzkVar.g[i5];
                        if (c4 != '\"') {
                            if (c4 != '#') {
                                if (c4 != '+' && c4 != ',' && c4 != ';') {
                                    try {
                                        nzkVar.d = i5;
                                        nzkVar.e = i5;
                                        while (true) {
                                            int i7 = nzkVar.c;
                                            if (i7 >= nzkVar.b) {
                                                char[] cArr2 = nzkVar.g;
                                                int i8 = nzkVar.d;
                                                str3 = new String(cArr2, i8, nzkVar.e - i8);
                                                break;
                                            }
                                            char[] cArr3 = nzkVar.g;
                                            char c5 = cArr3[i7];
                                            if (c5 != ' ') {
                                                if (c5 == ';') {
                                                    break;
                                                } else if (c5 != '\\') {
                                                    if (c5 == '+' || c5 == ',') {
                                                        break;
                                                    }
                                                    int i9 = nzkVar.e;
                                                    nzkVar.e = i9 + 1;
                                                    cArr3[i9] = c5;
                                                    nzkVar.c = i7 + 1;
                                                } else {
                                                    int i10 = nzkVar.e;
                                                    nzkVar.e = i10 + 1;
                                                    cArr3[i10] = nzkVar.a();
                                                    nzkVar.c++;
                                                }
                                            } else {
                                                int i11 = nzkVar.e;
                                                nzkVar.f = i11;
                                                nzkVar.c = i7 + 1;
                                                nzkVar.e = i11 + 1;
                                                cArr3[i11] = ' ';
                                                while (true) {
                                                    i = nzkVar.c;
                                                    i2 = nzkVar.b;
                                                    if (i >= i2) {
                                                        break;
                                                    }
                                                    char[] cArr4 = nzkVar.g;
                                                    if (cArr4[i] != ' ') {
                                                        break;
                                                    }
                                                    int i12 = nzkVar.e;
                                                    nzkVar.e = i12 + 1;
                                                    cArr4[i12] = ' ';
                                                    nzkVar.c = i + 1;
                                                }
                                                if (i == i2 || (c2 = nzkVar.g[i]) == ',' || c2 == '+' || c2 == ';') {
                                                    break;
                                                }
                                            }
                                        }
                                    } catch (SSLException unused) {
                                        return false;
                                    }
                                }
                            } else if (i5 + 4 < i6) {
                                nzkVar.d = i5;
                                nzkVar.c = i5 + 1;
                                while (true) {
                                    int i13 = nzkVar.c;
                                    if (i13 == nzkVar.b || (c = (cArr = nzkVar.g)[i13]) == '+' || c == ',' || c == ';') {
                                        break;
                                    } else if (c == ' ') {
                                        nzkVar.e = i13;
                                        nzkVar.c = i13 + 1;
                                        while (true) {
                                            int i14 = nzkVar.c;
                                            if (i14 >= nzkVar.b || nzkVar.g[i14] != ' ') {
                                                break;
                                            }
                                            nzkVar.c = i14 + 1;
                                        }
                                    } else {
                                        if (c >= 'A' && c <= 'F') {
                                            cArr[i13] = (char) (c + ' ');
                                        }
                                        nzkVar.c = i13 + 1;
                                    }
                                }
                                int i15 = nzkVar.e;
                                int i16 = nzkVar.d;
                                int i17 = i15 - i16;
                                if (i17 < 5 || (i17 & 1) == 0) {
                                    break;
                                }
                                int i18 = i17 >> 1;
                                byte[] bArr = new byte[i18];
                                int i19 = i16 + 1;
                                int i20 = 0;
                                while (i20 < i18) {
                                    bArr[i20] = (byte) nzkVar.b(i19);
                                    i20++;
                                    i19 += 2;
                                }
                                str3 = new String(nzkVar.g, nzkVar.d, i17);
                            } else {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(nzkVar.a)));
                            }
                        } else {
                            int i21 = i5 + 1;
                            nzkVar.c = i21;
                            nzkVar.d = i21;
                            nzkVar.e = i21;
                            while (true) {
                                int i22 = nzkVar.c;
                                if (i22 != nzkVar.b) {
                                    char[] cArr5 = nzkVar.g;
                                    char c6 = cArr5[i22];
                                    if (c6 == '\"') {
                                        nzkVar.c = i22 + 1;
                                        while (true) {
                                            int i23 = nzkVar.c;
                                            if (i23 >= nzkVar.b || nzkVar.g[i23] != ' ') {
                                                break;
                                            }
                                            nzkVar.c = i23 + 1;
                                        }
                                        char[] cArr6 = nzkVar.g;
                                        int i24 = nzkVar.d;
                                        str3 = new String(cArr6, i24, nzkVar.e - i24);
                                    } else {
                                        if (c6 == '\\') {
                                            cArr5[nzkVar.e] = nzkVar.a();
                                        } else {
                                            cArr5[nzkVar.e] = c6;
                                        }
                                        nzkVar.c++;
                                        nzkVar.e++;
                                    }
                                } else {
                                    throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(nzkVar.a)));
                                }
                            }
                        }
                        if ("cn".equalsIgnoreCase(c3)) {
                            str2 = str3;
                            break;
                        }
                        int i25 = nzkVar.c;
                        if (i25 >= nzkVar.b) {
                            break;
                        }
                        char c7 = nzkVar.g[i25];
                        if (c7 != ',' && c7 != ';' && c7 != '+') {
                            throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(nzkVar.a)));
                        }
                        nzkVar.c = i25 + 1;
                        c3 = nzkVar.c();
                        if (c3 == null) {
                            throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(nzkVar.a)));
                        }
                    }
                }
                str2 = null;
                if (str2 != null) {
                    return b(lowerCase, str2);
                }
            }
            return false;
            return true;
        } catch (SSLException unused2) {
            return false;
        }
    }
}
