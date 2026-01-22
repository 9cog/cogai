package defpackage;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
/* compiled from: PG */
/* renamed from: oxp  reason: default package */
/* loaded from: classes.dex */
public final class oxp implements HostnameVerifier {
    public static final oxp a = new oxp();

    private oxp() {
    }

    public static final List a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return odc.a;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && ogo.i(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return odc.a;
        }
    }

    public static final boolean b(String str, X509Certificate x509Certificate) {
        String str2;
        ogo.e(str, "host");
        ogo.e(x509Certificate, "certificate");
        if (oty.s(str)) {
            String J = nxl.J(str);
            List<String> a2 = a(x509Certificate, 7);
            if (a2.isEmpty()) {
                return false;
            }
            for (String str3 : a2) {
                if (ogo.i(J, nxl.J(str3))) {
                }
            }
            return false;
        }
        String d = d(str);
        List<String> a3 = a(x509Certificate, 2);
        if (a3.isEmpty()) {
            return false;
        }
        for (String str4 : a3) {
            if (d != null && d.length() != 0 && !ogy.Q(d, ".") && !ogy.z(d, "..") && str4 != null && str4.length() != 0 && !ogy.Q(str4, ".") && !ogy.z(str4, "..")) {
                if (!ogy.z(d, ".")) {
                    str2 = d.concat(".");
                } else {
                    str2 = d;
                }
                if (!ogy.z(str4, ".")) {
                    str4 = str4.concat(".");
                }
                String d2 = d(str4);
                if (!ogy.y(d2, "*")) {
                    if (ogo.i(str2, d2)) {
                    }
                } else if (ogy.Q(d2, "*.") && ogy.E(d2, '*', 1, 4) == -1 && str2.length() >= d2.length() && !ogo.i("*.", d2)) {
                    String substring = d2.substring(1);
                    ogo.d(substring, "substring(...)");
                    if (ogy.z(str2, substring)) {
                        int length = str2.length() - substring.length();
                        if (length > 0 && ogy.G(str2, '.', length - 1, 4) != -1) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
        return true;
    }

    private static final boolean c(String str) {
        long j;
        char c;
        int length = str.length();
        int length2 = str.length();
        ogo.e(str, "<this>");
        if (length2 >= 0) {
            if (length2 <= str.length()) {
                long j2 = 0;
                int i = 0;
                while (i < length2) {
                    int i2 = i + 1;
                    char charAt = str.charAt(i);
                    if (charAt >= 128) {
                        if (charAt < 2048) {
                            j = 2;
                        } else if (charAt >= 55296 && charAt <= 57343) {
                            if (i2 < length2) {
                                c = str.charAt(i2);
                            } else {
                                c = 0;
                            }
                            if (charAt <= 56319 && c >= 56320 && c <= 57343) {
                                j2 += 4;
                                i += 2;
                            }
                        } else {
                            j = 3;
                        }
                        j2 += j;
                        i = i2;
                    }
                    j2++;
                    i = i2;
                }
                if (length != ((int) j2)) {
                    return false;
                }
                return true;
            }
            throw new IllegalArgumentException("endIndex > string.length: " + length2 + " > " + str.length());
        }
        throw new IllegalArgumentException(a.ar(length2, "endIndex < beginIndex: ", " < 0"));
    }

    private static final String d(String str) {
        if (c(str)) {
            Locale locale = Locale.US;
            ogo.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            ogo.d(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        Certificate certificate;
        ogo.e(str, "host");
        ogo.e(sSLSession, "session");
        if (c(str)) {
            try {
                certificate = sSLSession.getPeerCertificates()[0];
                ogo.c(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            } catch (SSLException unused) {
                return false;
            }
        }
        return b(str, (X509Certificate) certificate);
    }
}
