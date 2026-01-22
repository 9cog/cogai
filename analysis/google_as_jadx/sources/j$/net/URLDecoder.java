package j$.net;

import j$.util.Objects;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.BitSet;
/* loaded from: classes2.dex */
public class URLDecoder {
    static {
        BitSet bitSet = URLEncoder.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ba, code lost:
        if (r4 >= r0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
        if (r6 == '%') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c6, code lost:
        throw new java.lang.IllegalArgumentException("URLDecoder: Incomplete trailing escape (%) pattern");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
        r1.append(new java.lang.String(r3, 0, r5, r13));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, Charset charset) {
        int i;
        Objects.requireNonNull(charset, "Charset");
        int length = str.length();
        if (length > 500) {
            i = length / 2;
        } else {
            i = length;
        }
        StringBuilder sb = new StringBuilder(i);
        byte[] bArr = null;
        int i2 = 0;
        boolean z = false;
        loop0: while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt != '%') {
                if (charAt != '+') {
                    sb.append(charAt);
                    i2++;
                } else {
                    sb.append(' ');
                    i2++;
                }
            } else {
                if (bArr == null) {
                    try {
                        bArr = new byte[(length - i2) / 3];
                    } catch (NumberFormatException e) {
                        String message = e.getMessage();
                        throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern - " + message);
                    }
                }
                int i3 = 0;
                while (true) {
                    int i4 = i2 + 2;
                    if (i4 >= length || charAt != '%') {
                        break;
                    }
                    int i5 = i2 + 1;
                    if (!b(str.charAt(i5)) || !b(str.charAt(i4))) {
                        break loop0;
                    }
                    int i6 = i2 + 3;
                    int parseInt = Integer.parseInt(str.subSequence(i5, i6).toString(), 16);
                    if (parseInt >= 0) {
                        int i7 = i3 + 1;
                        bArr[i3] = (byte) parseInt;
                        if (i6 < length) {
                            charAt = str.charAt(i6);
                        }
                        i3 = i7;
                        i2 = i6;
                    } else {
                        String substring = str.substring(i2, i6);
                        throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern - negative value : " + substring);
                    }
                }
                String substring2 = str.substring(i2, i2 + 3);
                throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern : " + substring2);
            }
            z = true;
        }
        if (z) {
            return sb.toString();
        }
        return str;
    }

    private static boolean b(char c) {
        return ('0' <= c && c <= '9') || ('a' <= c && c <= 'f') || ('A' <= c && c <= 'F');
    }

    public static String decode(String str, String str2) {
        if (!str2.isEmpty()) {
            try {
                return a(str, Charset.forName(str2));
            } catch (IllegalCharsetNameException | UnsupportedCharsetException unused) {
                throw new UnsupportedEncodingException(str2);
            }
        }
        throw new UnsupportedEncodingException("URLDecoder: empty string enc parameter");
    }
}
