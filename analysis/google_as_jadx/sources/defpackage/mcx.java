package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.Objects;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: mcx  reason: default package */
/* loaded from: classes.dex */
public final class mcx implements Closeable {
    public long e;
    public int f;
    public String g;
    public int[] i;
    private final Reader j;
    private int[] n;
    private String[] o;
    public mcl a = mcl.LEGACY_STRICT;
    public final char[] b = new char[1024];
    public int c = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    public int d = 0;
    public int h = 1;

    static {
        mgb.c = new mgb();
    }

    public mcx(Reader reader) {
        int[] iArr = new int[32];
        this.n = iArr;
        iArr[0] = 6;
        this.o = new String[32];
        this.i = new int[32];
        this.j = (Reader) Objects.requireNonNull(reader, "in == null");
    }

    private final int s(boolean z) {
        int i = this.c;
        int i2 = this.k;
        while (true) {
            if (i == i2) {
                this.c = i;
                if (!w(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input".concat(g()));
                }
                i = this.c;
                i2 = this.k;
            }
            char[] cArr = this.b;
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.l++;
                this.m = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.c = i3;
                    if (i3 == i2) {
                        this.c = i;
                        boolean w = w(2);
                        this.c++;
                        if (!w) {
                            return 47;
                        }
                    }
                    t();
                    int i4 = this.c;
                    char c2 = cArr[i4];
                    if (c2 != '*') {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.c = i4 + 1;
                        v();
                        i = this.c;
                        i2 = this.k;
                    } else {
                        this.c = i4 + 1;
                        while (true) {
                            if (this.c + 2 > this.k && !w(2)) {
                                throw d("Unterminated comment");
                            }
                            char[] cArr2 = this.b;
                            int i5 = this.c;
                            if (cArr2[i5] == '\n') {
                                this.l++;
                                this.m = i5 + 1;
                            } else {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    if (this.b[this.c + i6] == "*/".charAt(i6)) {
                                    }
                                }
                                i = this.c + 2;
                                i2 = this.k;
                                break;
                            }
                            this.c++;
                        }
                    }
                } else if (c == '#') {
                    this.c = i3;
                    t();
                    v();
                    i = this.c;
                    i2 = this.k;
                } else {
                    this.c = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    private final void t() {
        if (this.a == mcl.LENIENT) {
            return;
        }
        throw d("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
    }

    private final void u(int i) {
        int i2 = this.h;
        if (i2 - 1 < 1280) {
            int[] iArr = this.n;
            if (i2 == iArr.length) {
                int i3 = i2 + i2;
                this.n = Arrays.copyOf(iArr, i3);
                this.i = Arrays.copyOf(this.i, i3);
                this.o = (String[]) Arrays.copyOf(this.o, i3);
            }
            int[] iArr2 = this.n;
            int i4 = this.h;
            this.h = i4 + 1;
            iArr2[i4] = i;
            return;
        }
        String g = g();
        throw new mcz("Nesting limit 1280 reached" + g);
    }

    private final void v() {
        char c;
        do {
            if (this.c < this.k || w(1)) {
                char[] cArr = this.b;
                int i = this.c;
                int i2 = i + 1;
                this.c = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.l++;
                    this.m = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    private final boolean w(int i) {
        int i2;
        int i3 = this.m;
        int i4 = this.c;
        this.m = i3 - i4;
        char[] cArr = this.b;
        int i5 = this.k;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.k = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.k = 0;
        }
        this.c = 0;
        do {
            Reader reader = this.j;
            int i7 = this.k;
            int read = reader.read(cArr, i7, 1024 - i7);
            if (read == -1) {
                return false;
            }
            i2 = this.k + read;
            this.k = i2;
            if (this.l == 0 && this.m == 0 && i2 > 0 && cArr[0] == 65279) {
                this.c++;
                this.m = 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    private final boolean x(char c) {
        if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
            if (c != '#') {
                if (c != ',') {
                    if (c != '/' && c != '=') {
                        if (c != '{' && c != '}' && c != ':') {
                            if (c != ';') {
                                switch (c) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            t();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01a8, code lost:
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0219, code lost:
        if (x(r1) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x021c, code lost:
        if (r9 != 2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x021e, code lost:
        if (r15 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0224, code lost:
        if (r11 != Long.MIN_VALUE) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0226, code lost:
        if (r16 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0229, code lost:
        r14 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x022f, code lost:
        if (r11 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0231, code lost:
        if (r14 != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0234, code lost:
        if (r14 == 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0237, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0238, code lost:
        r21.e = r11;
        r21.c += r10;
        r21.d = 15;
        r14 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0246, code lost:
        r1 = 2;
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0248, code lost:
        if (r9 == r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x024b, code lost:
        if (r9 == 4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x024e, code lost:
        if (r9 != 7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0250, code lost:
        r21.f = r10;
        r14 = 16;
        r21.d = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0287 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a() {
        int i;
        int i2;
        int s;
        int i3;
        int s2;
        String str;
        String str2;
        int i4;
        char c;
        long j;
        int i5;
        boolean z;
        int i6;
        int[] iArr = this.n;
        int i7 = this.h - 1;
        int i8 = iArr[i7];
        int i9 = 3;
        int i10 = 1;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else {
            if (i8 == 2) {
                int s3 = s(true);
                if (s3 != 44) {
                    if (s3 != 59) {
                        if (s3 == 93) {
                            i9 = 4;
                            this.d = i9;
                            return i9;
                        }
                        throw d("Unterminated array");
                    }
                    t();
                }
            } else {
                if (i8 != 3) {
                    if (i8 == 5) {
                        i2 = 4;
                        i = 2;
                    } else if (i8 == 4) {
                        iArr[i7] = 5;
                        int s4 = s(true);
                        if (s4 != 58) {
                            if (s4 == 61) {
                                t();
                                if (this.c < this.k || w(1)) {
                                    char[] cArr = this.b;
                                    int i11 = this.c;
                                    if (cArr[i11] == '>') {
                                        this.c = i11 + 1;
                                    }
                                }
                            } else {
                                throw d("Expected ':'");
                            }
                        }
                    } else if (i8 == 6) {
                        if (this.a == mcl.LENIENT) {
                            s(true);
                            int i12 = this.c;
                            this.c = i12 - 1;
                            if (i12 + 4 <= this.k || w(5)) {
                                int i13 = this.c;
                                char[] cArr2 = this.b;
                                if (cArr2[i13] == ')' && cArr2[i13 + 1] == ']' && cArr2[i13 + 2] == '}' && cArr2[i13 + 3] == '\'' && cArr2[i13 + 4] == '\n') {
                                    this.c = i13 + 5;
                                }
                            }
                        }
                        this.n[this.h - 1] = 7;
                    } else if (i8 == 7) {
                        i3 = 0;
                        if (s(false) == -1) {
                            i9 = 17;
                            this.d = i9;
                            return i9;
                        }
                        t();
                        this.c--;
                    } else {
                        i3 = 0;
                        if (i8 == 8) {
                            throw new IllegalStateException("JsonReader is closed");
                        }
                    }
                } else {
                    i = 2;
                    i2 = 4;
                }
                iArr[i7] = i2;
                if (i8 == 5 && (s = s(true)) != 44) {
                    if (s != 59) {
                        if (s != 125) {
                            throw d("Unterminated object");
                        }
                        i9 = i;
                        this.d = i9;
                        return i9;
                    }
                    t();
                }
                int s5 = s(true);
                if (s5 != 34) {
                    if (s5 != 39) {
                        if (s5 != 125) {
                            t();
                            this.c--;
                            if (x((char) s5)) {
                                i9 = 14;
                            } else {
                                throw d("Expected name");
                            }
                        } else {
                            if (i8 == 5) {
                                throw d("Expected name");
                            }
                            i9 = i;
                        }
                    } else {
                        t();
                        this.d = 12;
                        return 12;
                    }
                } else {
                    i9 = 13;
                }
                this.d = i9;
                return i9;
            }
            s2 = s(true);
            if (s2 == 34) {
                if (s2 != 39) {
                    if (s2 != 44 && s2 != 59) {
                        if (s2 != 91) {
                            if (s2 != 93) {
                                if (s2 != 123) {
                                    int i14 = this.c - 1;
                                    this.c = i14;
                                    char c2 = this.b[i14];
                                    if (c2 != 't' && c2 != 'T') {
                                        if (c2 != 'f' && c2 != 'F') {
                                            if (c2 == 'n' || c2 == 'N') {
                                                str = "NULL";
                                                str2 = "null";
                                                i4 = 7;
                                            }
                                            i4 = i3;
                                            if (i4 != 0) {
                                                char[] cArr3 = this.b;
                                                int i15 = this.c;
                                                int i16 = this.k;
                                                long j2 = 0;
                                                int i17 = i3;
                                                int i18 = i17;
                                                int i19 = i18;
                                                long j3 = 0;
                                                boolean z2 = true;
                                                while (true) {
                                                    if (i15 + i18 == i16) {
                                                        if (i18 == 1024) {
                                                            break;
                                                        } else if (!w(i18 + 1)) {
                                                            break;
                                                        } else {
                                                            int i20 = this.c;
                                                            i16 = this.k;
                                                            i15 = i20;
                                                        }
                                                    }
                                                    char c3 = cArr3[i15 + i18];
                                                    if (c3 != '+') {
                                                        if (c3 != 'E' && c3 != 'e') {
                                                            if (c3 != '-') {
                                                                if (c3 != '.') {
                                                                    if (c3 < '0' || c3 > '9') {
                                                                        break;
                                                                    }
                                                                    if (i17 != 1 && i17 != 0) {
                                                                        if (i17 == 2) {
                                                                            if (j3 == j2) {
                                                                                break;
                                                                            }
                                                                            int i21 = (j3 > (-922337203685477580L) ? 1 : (j3 == (-922337203685477580L) ? 0 : -1));
                                                                            long j4 = (10 * j3) - (c3 - '0');
                                                                            if (i21 <= 0 && (i21 != 0 || j4 >= j3)) {
                                                                                z = false;
                                                                            } else {
                                                                                z = true;
                                                                            }
                                                                            z2 &= z;
                                                                            j3 = j4;
                                                                        } else if (i17 == 3) {
                                                                            i17 = 4;
                                                                        } else if (i17 == 5 || i17 == 6) {
                                                                            i17 = 7;
                                                                        }
                                                                    } else {
                                                                        j3 = -(c3 - '0');
                                                                        i17 = 2;
                                                                    }
                                                                    j = 0;
                                                                    i18++;
                                                                    j2 = j;
                                                                } else {
                                                                    j = j2;
                                                                    if (i17 != 2) {
                                                                        break;
                                                                    }
                                                                    i17 = 3;
                                                                    i18++;
                                                                    j2 = j;
                                                                }
                                                            } else {
                                                                j = j2;
                                                                i5 = 6;
                                                                if (i17 == 0) {
                                                                    i17 = 1;
                                                                    i19 = 1;
                                                                    i18++;
                                                                    j2 = j;
                                                                } else {
                                                                    if (i17 != 5) {
                                                                        break;
                                                                    }
                                                                    i17 = i5;
                                                                    i18++;
                                                                    j2 = j;
                                                                }
                                                            }
                                                        } else {
                                                            j = j2;
                                                            if (i17 != 2 && i17 != 4) {
                                                                break;
                                                            }
                                                            i17 = 5;
                                                            i18++;
                                                            j2 = j;
                                                        }
                                                        if (i6 == 0) {
                                                            return i6;
                                                        }
                                                        if (x(this.b[this.c])) {
                                                            t();
                                                            this.d = 10;
                                                            return 10;
                                                        }
                                                        throw d("Expected value");
                                                    }
                                                    j = j2;
                                                    i5 = 6;
                                                    if (i17 != 5) {
                                                        break;
                                                    }
                                                    i17 = i5;
                                                    i18++;
                                                    j2 = j;
                                                }
                                                i6 = 0;
                                                if (i6 == 0) {
                                                }
                                            } else {
                                                return i4;
                                            }
                                        } else {
                                            str = "FALSE";
                                            str2 = "false";
                                            i4 = 6;
                                        }
                                    } else {
                                        str = "TRUE";
                                        str2 = "true";
                                        i4 = 5;
                                    }
                                    mcl mclVar = this.a;
                                    mcl mclVar2 = mcl.STRICT;
                                    int i22 = i3;
                                    while (true) {
                                        int length = str2.length();
                                        if (i22 < length) {
                                            if ((this.c + i22 >= this.k && !w(i22 + 1)) || ((c = this.b[this.c + i22]) != str2.charAt(i22) && (mclVar == mclVar2 || c != str.charAt(i22)))) {
                                                break;
                                            }
                                            i22++;
                                        } else if ((this.c + length >= this.k && !w(length + 1)) || !x(this.b[this.c + length])) {
                                            this.c += length;
                                            this.d = i4;
                                        }
                                    }
                                    i4 = i3;
                                    if (i4 != 0) {
                                    }
                                } else {
                                    i9 = 1;
                                }
                            } else if (i8 == 1) {
                                i9 = 4;
                            }
                        }
                    }
                    if (i8 != 1 && i8 != 2) {
                        throw d("Unexpected value");
                    }
                    t();
                    this.c--;
                    this.d = 7;
                    return 7;
                }
                t();
                this.d = 8;
                return 8;
            }
            i9 = 9;
            this.d = i9;
            return i9;
        }
        i3 = 0;
        s2 = s(true);
        if (s2 == 34) {
        }
        this.d = i9;
        return i9;
    }

    public final int b() {
        char c;
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 15) {
            long j = this.e;
            int i2 = (int) j;
            if (j == i2) {
                this.d = 0;
                int[] iArr = this.i;
                int i3 = this.h - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + j + g());
        }
        if (i == 16) {
            char[] cArr = this.b;
            int i4 = this.c;
            int i5 = this.f;
            this.g = new String(cArr, i4, i5);
            this.c = i4 + i5;
        } else if (i != 8 && i != 9 && i != 10) {
            throw e("an int");
        } else {
            if (i == 10) {
                this.g = k();
            } else {
                if (i == 8) {
                    c = '\'';
                } else {
                    c = '\"';
                }
                this.g = i(c);
            }
            try {
                int parseInt = Integer.parseInt(this.g);
                this.d = 0;
                int[] iArr2 = this.i;
                int i6 = this.h - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.d = 11;
        double parseDouble = Double.parseDouble(this.g);
        int i7 = (int) parseDouble;
        if (i7 == parseDouble) {
            this.g = null;
            this.d = 0;
            int[] iArr3 = this.i;
            int i8 = this.h - 1;
            iArr3[i8] = iArr3[i8] + 1;
            return i7;
        }
        throw new NumberFormatException("Expected an int but was " + this.g + g());
    }

    public final long c() {
        char c;
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 15) {
            this.d = 0;
            int[] iArr = this.i;
            int i2 = this.h - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.e;
        }
        if (i == 16) {
            char[] cArr = this.b;
            int i3 = this.c;
            int i4 = this.f;
            this.g = new String(cArr, i3, i4);
            this.c = i3 + i4;
        } else if (i != 8 && i != 9 && i != 10) {
            throw e("a long");
        } else {
            if (i == 10) {
                this.g = k();
            } else {
                if (i == 8) {
                    c = '\'';
                } else {
                    c = '\"';
                }
                this.g = i(c);
            }
            try {
                long parseLong = Long.parseLong(this.g);
                this.d = 0;
                int[] iArr2 = this.i;
                int i5 = this.h - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.d = 11;
        double parseDouble = Double.parseDouble(this.g);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.g = null;
            this.d = 0;
            int[] iArr3 = this.i;
            int i6 = this.h - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.g + g());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d = 0;
        this.n[0] = 8;
        this.h = 1;
        this.j.close();
    }

    public final mcz d(String str) {
        String g = g();
        throw new mcz(str + g + "\nSee " + mgb.x("malformed-json"));
    }

    public final IllegalStateException e(String str) {
        String str2;
        int r = r();
        String n = a.n(r());
        String g = g();
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(n);
        sb.append(g);
        sb.append("\nSee ");
        if (r == 9) {
            str2 = "adapter-not-null-safe";
        } else {
            str2 = "unexpected-json-structure";
        }
        sb.append(mgb.x(str2));
        return new IllegalStateException(sb.toString());
    }

    public final String f() {
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.h; i++) {
            int i2 = this.n[i];
            switch (i2) {
                case 1:
                case 2:
                    int i3 = this.i[i];
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case Barcode.PRODUCT /* 5 */:
                    sb.append('.');
                    String str = this.o[i];
                    if (str != null) {
                        sb.append(str);
                        break;
                    } else {
                        break;
                    }
                case Barcode.SMS /* 6 */:
                case Barcode.TEXT /* 7 */:
                case 8:
                    break;
                default:
                    throw new AssertionError(a.ak(i2, "Unknown scope value: "));
            }
        }
        return sb.toString();
    }

    final String g() {
        int i = this.c - this.m;
        String f = f();
        return " at line " + (this.l + 1) + " column " + (i + 1) + " path " + f;
    }

    public final String h() {
        String i;
        int i2 = this.d;
        if (i2 == 0) {
            i2 = a();
        }
        if (i2 == 14) {
            i = k();
        } else if (i2 == 12) {
            i = i('\'');
        } else if (i2 == 13) {
            i = i('\"');
        } else {
            throw e("a name");
        }
        this.d = 0;
        this.o[this.h - 1] = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0144, code lost:
        r3 = r1 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0146, code lost:
        if (r0 != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0148, code lost:
        r0 = new java.lang.StringBuilder(java.lang.Math.max(r3 + r3, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0154, code lost:
        r0.append(r4, r2, r3);
        r10.c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00f1, code lost:
        throw d("Malformed Unicode escape \\u".concat(new java.lang.String(r6, r10.c, 4)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(char c) {
        int i;
        StringBuilder sb = null;
        loop0: do {
            int i2 = this.c;
            int i3 = this.k;
            int i4 = i2;
            while (true) {
                char[] cArr = this.b;
                if (i2 >= i3) {
                    break;
                }
                int i5 = i2 + 1;
                char c2 = cArr[i2];
                if (this.a == mcl.STRICT && c2 < ' ') {
                    throw d("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                }
                if (c2 == c) {
                    int i6 = (i5 - i4) - 1;
                    this.c = i5;
                    if (sb == null) {
                        return new String(cArr, i4, i6);
                    }
                    sb.append(cArr, i4, i6);
                    return sb.toString();
                }
                char c3 = '\n';
                if (c2 == '\\') {
                    int i7 = i5 - i4;
                    int i8 = i7 - 1;
                    this.c = i5;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i7 + i7, 16));
                    }
                    sb.append(cArr, i4, i8);
                    if (this.c == this.k && !w(1)) {
                        throw d("Unterminated escape sequence");
                    }
                    char[] cArr2 = this.b;
                    int i9 = this.c;
                    int i10 = i9 + 1;
                    this.c = i10;
                    char c4 = cArr2[i9];
                    if (c4 != '\n') {
                        if (c4 != '\"') {
                            if (c4 != '\'') {
                                if (c4 != '/' && c4 != '\\') {
                                    if (c4 != 'b') {
                                        if (c4 != 'f') {
                                            if (c4 != 'n') {
                                                if (c4 != 'r') {
                                                    if (c4 != 't') {
                                                        if (c4 == 'u') {
                                                            if (i9 + 5 > this.k && !w(4)) {
                                                                throw d("Unterminated escape sequence");
                                                            }
                                                            int i11 = this.c;
                                                            int i12 = i11 + 4;
                                                            int i13 = 0;
                                                            while (i11 < i12) {
                                                                char[] cArr3 = this.b;
                                                                int i14 = i13 << 4;
                                                                char c5 = cArr3[i11];
                                                                if (c5 >= '0' && c5 <= '9') {
                                                                    i = c5 - '0';
                                                                } else if (c5 >= 'a' && c5 <= 'f') {
                                                                    i = c5 - 'W';
                                                                } else if (c5 < 'A' || c5 > 'F') {
                                                                    break loop0;
                                                                } else {
                                                                    i = c5 - '7';
                                                                }
                                                                i13 = i14 + i;
                                                                i11++;
                                                            }
                                                            this.c += 4;
                                                            c3 = (char) i13;
                                                        } else {
                                                            throw d("Invalid escape sequence");
                                                        }
                                                    } else {
                                                        c3 = '\t';
                                                    }
                                                } else {
                                                    c3 = '\r';
                                                }
                                            }
                                        } else {
                                            c3 = '\f';
                                        }
                                    } else {
                                        c3 = '\b';
                                    }
                                    sb.append(c3);
                                    i4 = this.c;
                                    i3 = this.k;
                                    i2 = i4;
                                }
                            }
                        }
                        c3 = c4;
                        sb.append(c3);
                        i4 = this.c;
                        i3 = this.k;
                        i2 = i4;
                    } else if (this.a != mcl.STRICT) {
                        this.l++;
                        this.m = i10;
                    } else {
                        throw d("Cannot escape a newline character in strict mode");
                    }
                    if (this.a == mcl.STRICT) {
                        throw d("Invalid escaped character \"'\" in strict mode");
                    }
                    c3 = c4;
                    sb.append(c3);
                    i4 = this.c;
                    i3 = this.k;
                    i2 = i4;
                } else {
                    if (c2 == '\n') {
                        this.l++;
                        this.m = i5;
                    }
                    i2 = i5;
                }
            }
        } while (w(1));
        throw d("Unterminated string");
    }

    public final String j() {
        String str;
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 10) {
            str = k();
        } else if (i == 8) {
            str = i('\'');
        } else if (i == 9) {
            str = i('\"');
        } else if (i == 11) {
            str = this.g;
            this.g = null;
        } else if (i == 15) {
            str = Long.toString(this.e);
        } else if (i == 16) {
            String str2 = new String(this.b, this.c, this.f);
            this.c += this.f;
            str = str2;
        } else {
            throw e("a string");
        }
        this.d = 0;
        int[] iArr = this.i;
        int i2 = this.h - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
        t();
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k() {
        String sb;
        int i = 0;
        StringBuilder sb2 = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.c + i2;
                if (i3 < this.k) {
                    char c = this.b[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 < 1024) {
                    if (w(i2 + 1)) {
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i2, 16));
                    }
                    sb2.append(this.b, this.c, i2);
                    this.c += i2;
                }
            }
            i = i2;
            if (sb2 != null) {
                sb = new String(this.b, this.c, i);
            } else {
                sb2.append(this.b, this.c, i);
                sb = sb2.toString();
            }
            this.c += i;
            return sb;
        } while (w(1));
        if (sb2 != null) {
        }
        this.c += i;
        return sb;
    }

    public final void l() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 3) {
            u(1);
            this.i[this.h - 1] = 0;
            this.d = 0;
            return;
        }
        throw e("BEGIN_ARRAY");
    }

    public final void m() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 1) {
            u(3);
            this.d = 0;
            return;
        }
        throw e("BEGIN_OBJECT");
    }

    public final void n() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 4) {
            int i2 = this.h;
            this.h = i2 - 1;
            int[] iArr = this.i;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.d = 0;
            return;
        }
        throw e("END_ARRAY");
    }

    public final void o() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 2) {
            int i2 = this.h;
            int i3 = i2 - 1;
            this.h = i3;
            this.o[i3] = null;
            int[] iArr = this.i;
            int i4 = i2 - 2;
            iArr[i4] = iArr[i4] + 1;
            this.d = 0;
            return;
        }
        throw e("END_OBJECT");
    }

    public final boolean p() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i != 2 && i != 4 && i != 17) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        if (i == 5) {
            this.d = 0;
            int[] iArr = this.i;
            int i2 = this.h - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.d = 0;
            int[] iArr2 = this.i;
            int i3 = this.h - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw e("a boolean");
        }
    }

    public final int r() {
        int i = this.d;
        if (i == 0) {
            i = a();
        }
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case Barcode.PRODUCT /* 5 */:
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            case 8:
            case Barcode.WIFI /* 9 */:
            case Barcode.GEO /* 10 */:
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 6;
            case Barcode.DRIVER_LICENSE /* 12 */:
            case Barcode.BOARDING_PASS /* 13 */:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    public final String toString() {
        return String.valueOf(getClass().getSimpleName()).concat(g());
    }
}
