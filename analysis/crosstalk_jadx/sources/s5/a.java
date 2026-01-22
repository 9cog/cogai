package s5;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import m5.f;
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    private final Reader f15375e;

    /* renamed from: m  reason: collision with root package name */
    private long f15383m;

    /* renamed from: n  reason: collision with root package name */
    private int f15384n;

    /* renamed from: o  reason: collision with root package name */
    private String f15385o;

    /* renamed from: p  reason: collision with root package name */
    private int[] f15386p;

    /* renamed from: r  reason: collision with root package name */
    private String[] f15388r;

    /* renamed from: s  reason: collision with root package name */
    private int[] f15389s;

    /* renamed from: f  reason: collision with root package name */
    private boolean f15376f = false;

    /* renamed from: g  reason: collision with root package name */
    private final char[] f15377g = new char[RecognitionOptions.UPC_E];

    /* renamed from: h  reason: collision with root package name */
    private int f15378h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f15379i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f15380j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f15381k = 0;

    /* renamed from: l  reason: collision with root package name */
    int f15382l = 0;

    /* renamed from: q  reason: collision with root package name */
    private int f15387q = 0 + 1;

    /* renamed from: s5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0209a extends f {
        C0209a() {
        }

        @Override // m5.f
        public void a(a aVar) {
            int i10;
            if (aVar instanceof n5.f) {
                ((n5.f) aVar).h0();
                return;
            }
            int i11 = aVar.f15382l;
            if (i11 == 0) {
                i11 = aVar.h();
            }
            if (i11 == 13) {
                i10 = 9;
            } else if (i11 == 12) {
                i10 = 8;
            } else if (i11 != 14) {
                throw new IllegalStateException("Expected a name but was " + aVar.Q() + aVar.z());
            } else {
                i10 = 10;
            }
            aVar.f15382l = i10;
        }
    }

    static {
        f.f11739a = new C0209a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f15386p = iArr;
        iArr[0] = 6;
        this.f15388r = new String[32];
        this.f15389s = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f15375e = reader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
        if (r1 != '/') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
        r7.f15378h = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
        if (r4 != r2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        r7.f15378h = r4 - 1;
        r2 = n(2);
        r7.f15378h++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        if (r2 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
        c();
        r2 = r7.f15378h;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
        if (r3 == '*') goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
        if (r3 == '/') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
        r7.f15378h = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
        r7.f15378h = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
        if (X("*\/") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        throw b0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
        r7.f15378h = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
        if (r1 != '#') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int J(boolean z9) {
        char[] cArr = this.f15377g;
        while (true) {
            int i10 = this.f15378h;
            while (true) {
                int i11 = this.f15379i;
                while (true) {
                    if (i10 == i11) {
                        this.f15378h = i10;
                        if (!n(1)) {
                            if (z9) {
                                throw new EOFException("End of input" + z());
                            }
                            return -1;
                        }
                        i10 = this.f15378h;
                        i11 = this.f15379i;
                    }
                    int i12 = i10 + 1;
                    char c10 = cArr[i10];
                    if (c10 != '\n') {
                        if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                            break;
                        }
                    } else {
                        this.f15380j++;
                        this.f15381k = i12;
                    }
                    i10 = i12;
                }
                i10 = this.f15378h + 2;
            }
            Y();
        }
    }

    private String N(char c10) {
        char[] cArr = this.f15377g;
        StringBuilder sb = null;
        while (true) {
            int i10 = this.f15378h;
            int i11 = this.f15379i;
            while (true) {
                if (i10 < i11) {
                    int i12 = i10 + 1;
                    char c11 = cArr[i10];
                    if (c11 == c10) {
                        this.f15378h = i12;
                        int i13 = (i12 - i10) - 1;
                        if (sb == null) {
                            return new String(cArr, i10, i13);
                        }
                        sb.append(cArr, i10, i13);
                        return sb.toString();
                    } else if (c11 == '\\') {
                        this.f15378h = i12;
                        int i14 = (i12 - i10) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i14 + 1) * 2, 16));
                        }
                        sb.append(cArr, i10, i14);
                        sb.append(U());
                    } else {
                        if (c11 == '\n') {
                            this.f15380j++;
                            this.f15381k = i12;
                        }
                        i10 = i12;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i10 - i10) * 2, 16));
                    }
                    sb.append(cArr, i10, i10 - i10);
                    this.f15378h = i10;
                    if (!n(1)) {
                        throw b0("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        c();
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String P() {
        String sb;
        int i10 = 0;
        StringBuilder sb2 = null;
        do {
            int i11 = 0;
            while (true) {
                int i12 = this.f15378h;
                if (i12 + i11 < this.f15379i) {
                    char c10 = this.f15377g[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i11 >= this.f15377g.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f15377g, this.f15378h, i11);
                    this.f15378h += i11;
                } else if (n(i11 + 1)) {
                }
            }
            i10 = i11;
            if (sb2 != null) {
                sb = new String(this.f15377g, this.f15378h, i10);
            } else {
                sb2.append(this.f15377g, this.f15378h, i10);
                sb = sb2.toString();
            }
            this.f15378h += i10;
            return sb;
        } while (n(1));
        if (sb2 != null) {
        }
        this.f15378h += i10;
        return sb;
    }

    private int R() {
        int i10;
        String str;
        String str2;
        char c10 = this.f15377g[this.f15378h];
        if (c10 == 't' || c10 == 'T') {
            i10 = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c10 == 'f' || c10 == 'F') {
            i10 = 6;
            str = "false";
            str2 = "FALSE";
        } else if (c10 != 'n' && c10 != 'N') {
            return 0;
        } else {
            i10 = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f15378h + i11 >= this.f15379i && !n(i11 + 1)) {
                return 0;
            }
            char c11 = this.f15377g[this.f15378h + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f15378h + length < this.f15379i || n(length + 1)) && y(this.f15377g[this.f15378h + length])) {
            return 0;
        }
        this.f15378h += length;
        this.f15382l = i10;
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
        if (y(r14) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
        if (r9 != 2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0099, code lost:
        if (r10 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009f, code lost:
        if (r11 != Long.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a1, code lost:
        if (r13 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a7, code lost:
        if (r11 != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
        if (r13 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
        if (r13 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ae, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00af, code lost:
        r18.f15383m = r11;
        r18.f15378h += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b8, code lost:
        r18.f15382l = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ba, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bb, code lost:
        if (r9 == 2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00be, code lost:
        if (r9 == 4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c1, code lost:
        if (r9 != 7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c4, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c6, code lost:
        r18.f15384n = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00cb, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int S() {
        char[] cArr = this.f15377g;
        int i10 = this.f15378h;
        int i11 = this.f15379i;
        int i12 = 0;
        int i13 = 0;
        char c10 = 0;
        boolean z9 = true;
        long j10 = 0;
        boolean z10 = false;
        while (true) {
            if (i10 + i13 == i11) {
                if (i13 == cArr.length) {
                    return i12;
                }
                if (!n(i13 + 1)) {
                    break;
                }
                i10 = this.f15378h;
                i11 = this.f15379i;
            }
            char c11 = cArr[i10 + i13];
            if (c11 != '+') {
                if (c11 == 'E' || c11 == 'e') {
                    i12 = 0;
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (c11 == '-') {
                    i12 = 0;
                    if (c10 == 0) {
                        c10 = 1;
                        z10 = true;
                    } else if (c10 != 5) {
                        return 0;
                    }
                } else if (c11 == '.') {
                    i12 = 0;
                    if (c10 != 2) {
                        return 0;
                    }
                    c10 = 3;
                } else if (c11 < '0' || c11 > '9') {
                    break;
                } else if (c10 == 1 || c10 == 0) {
                    j10 = -(c11 - '0');
                    i12 = 0;
                    c10 = 2;
                } else {
                    if (c10 == 2) {
                        if (j10 == 0) {
                            return 0;
                        }
                        long j11 = (10 * j10) - (c11 - '0');
                        int i14 = (j10 > (-922337203685477580L) ? 1 : (j10 == (-922337203685477580L) ? 0 : -1));
                        z9 &= i14 > 0 || (i14 == 0 && j11 < j10);
                        j10 = j11;
                    } else if (c10 == 3) {
                        i12 = 0;
                        c10 = 4;
                    } else if (c10 == 5 || c10 == 6) {
                        i12 = 0;
                        c10 = 7;
                    }
                    i12 = 0;
                }
                i13++;
            } else {
                i12 = 0;
                if (c10 != 5) {
                    return 0;
                }
            }
            c10 = 6;
            i13++;
        }
    }

    private void T(int i10) {
        int i11 = this.f15387q;
        int[] iArr = this.f15386p;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f15386p = Arrays.copyOf(iArr, i12);
            this.f15389s = Arrays.copyOf(this.f15389s, i12);
            this.f15388r = (String[]) Arrays.copyOf(this.f15388r, i12);
        }
        int[] iArr2 = this.f15386p;
        int i13 = this.f15387q;
        this.f15387q = i13 + 1;
        iArr2[i13] = i10;
    }

    private char U() {
        int i10;
        int i11;
        if (this.f15378h != this.f15379i || n(1)) {
            char[] cArr = this.f15377g;
            int i12 = this.f15378h;
            int i13 = i12 + 1;
            this.f15378h = i13;
            char c10 = cArr[i12];
            if (c10 == '\n') {
                this.f15380j++;
                this.f15381k = i13;
            } else if (c10 != '\"' && c10 != '\'' && c10 != '/' && c10 != '\\') {
                if (c10 != 'b') {
                    if (c10 != 'f') {
                        if (c10 != 'n') {
                            if (c10 != 'r') {
                                if (c10 != 't') {
                                    if (c10 == 'u') {
                                        if (i13 + 4 <= this.f15379i || n(4)) {
                                            char c11 = 0;
                                            int i14 = this.f15378h;
                                            int i15 = i14 + 4;
                                            while (i14 < i15) {
                                                char c12 = this.f15377g[i14];
                                                char c13 = (char) (c11 << 4);
                                                if (c12 < '0' || c12 > '9') {
                                                    if (c12 >= 'a' && c12 <= 'f') {
                                                        i10 = c12 - 'a';
                                                    } else if (c12 < 'A' || c12 > 'F') {
                                                        throw new NumberFormatException("\\u" + new String(this.f15377g, this.f15378h, 4));
                                                    } else {
                                                        i10 = c12 - 'A';
                                                    }
                                                    i11 = i10 + 10;
                                                } else {
                                                    i11 = c12 - '0';
                                                }
                                                c11 = (char) (c13 + i11);
                                                i14++;
                                            }
                                            this.f15378h += 4;
                                            return c11;
                                        }
                                        throw b0("Unterminated escape sequence");
                                    }
                                    throw b0("Invalid escape sequence");
                                }
                                return '\t';
                            }
                            return '\r';
                        }
                        return '\n';
                    }
                    return '\f';
                }
                return '\b';
            }
            return c10;
        }
        throw b0("Unterminated escape sequence");
    }

    private void W(char c10) {
        char[] cArr = this.f15377g;
        while (true) {
            int i10 = this.f15378h;
            int i11 = this.f15379i;
            while (true) {
                if (i10 < i11) {
                    int i12 = i10 + 1;
                    char c11 = cArr[i10];
                    if (c11 == c10) {
                        this.f15378h = i12;
                        return;
                    } else if (c11 == '\\') {
                        this.f15378h = i12;
                        U();
                        break;
                    } else {
                        if (c11 == '\n') {
                            this.f15380j++;
                            this.f15381k = i12;
                        }
                        i10 = i12;
                    }
                } else {
                    this.f15378h = i10;
                    if (!n(1)) {
                        throw b0("Unterminated string");
                    }
                }
            }
        }
    }

    private boolean X(String str) {
        int length = str.length();
        while (true) {
            if (this.f15378h + length > this.f15379i && !n(length)) {
                return false;
            }
            char[] cArr = this.f15377g;
            int i10 = this.f15378h;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f15377g[this.f15378h + i11] != str.charAt(i11)) {
                        break;
                    }
                }
                return true;
            }
            this.f15380j++;
            this.f15381k = i10 + 1;
            this.f15378h++;
        }
    }

    private void Y() {
        char c10;
        do {
            if (this.f15378h >= this.f15379i && !n(1)) {
                return;
            }
            char[] cArr = this.f15377g;
            int i10 = this.f15378h;
            int i11 = i10 + 1;
            this.f15378h = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f15380j++;
                this.f15381k = i11;
                return;
            }
        } while (c10 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void Z() {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f15378h;
                if (i11 + i10 < this.f15379i) {
                    char c10 = this.f15377g[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.f15378h = i11 + i10;
                }
            }
            this.f15378h += i10;
            return;
        } while (n(1));
    }

    private IOException b0(String str) {
        throw new d(str + z());
    }

    private void c() {
        if (!this.f15376f) {
            throw b0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void g() {
        J(true);
        int i10 = this.f15378h - 1;
        this.f15378h = i10;
        if (i10 + 5 <= this.f15379i || n(5)) {
            int i11 = this.f15378h;
            char[] cArr = this.f15377g;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f15378h = i11 + 5;
            }
        }
    }

    private boolean n(int i10) {
        int i11;
        int i12;
        char[] cArr = this.f15377g;
        int i13 = this.f15381k;
        int i14 = this.f15378h;
        this.f15381k = i13 - i14;
        int i15 = this.f15379i;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f15379i = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f15379i = 0;
        }
        this.f15378h = 0;
        do {
            Reader reader = this.f15375e;
            int i17 = this.f15379i;
            int read = reader.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.f15379i + read;
            this.f15379i = i11;
            if (this.f15380j == 0 && (i12 = this.f15381k) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f15378h++;
                this.f15381k = i12 + 1;
                i10++;
                continue;
            }
        } while (i11 < i10);
        return true;
    }

    private String r(boolean z9) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f15387q;
            if (i10 >= i11) {
                return sb.toString();
            }
            int i12 = this.f15386p[i10];
            if (i12 == 1 || i12 == 2) {
                int i13 = this.f15389s[i10];
                if (z9 && i13 > 0 && i10 == i11 - 1) {
                    i13--;
                }
                sb.append('[');
                sb.append(i13);
                sb.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb.append('.');
                String str = this.f15388r[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
            i10++;
        }
    }

    private boolean y(char c10) {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    public boolean B() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 5) {
            this.f15382l = 0;
            int[] iArr = this.f15389s;
            int i11 = this.f15387q - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        } else if (i10 == 6) {
            this.f15382l = 0;
            int[] iArr2 = this.f15389s;
            int i12 = this.f15387q - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + Q() + z());
        }
    }

    public double D() {
        String N;
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            this.f15382l = 0;
            int[] iArr = this.f15389s;
            int i11 = this.f15387q - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f15383m;
        }
        if (i10 == 16) {
            this.f15385o = new String(this.f15377g, this.f15378h, this.f15384n);
            this.f15378h += this.f15384n;
        } else {
            if (i10 == 8 || i10 == 9) {
                N = N(i10 == 8 ? '\'' : '\"');
            } else if (i10 == 10) {
                N = P();
            } else if (i10 != 11) {
                throw new IllegalStateException("Expected a double but was " + Q() + z());
            }
            this.f15385o = N;
        }
        this.f15382l = 11;
        double parseDouble = Double.parseDouble(this.f15385o);
        if (!this.f15376f && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new d("JSON forbids NaN and infinities: " + parseDouble + z());
        }
        this.f15385o = null;
        this.f15382l = 0;
        int[] iArr2 = this.f15389s;
        int i12 = this.f15387q - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return parseDouble;
    }

    public int F() {
        String N;
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            long j10 = this.f15383m;
            int i11 = (int) j10;
            if (j10 == i11) {
                this.f15382l = 0;
                int[] iArr = this.f15389s;
                int i12 = this.f15387q - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new NumberFormatException("Expected an int but was " + this.f15383m + z());
        }
        if (i10 == 16) {
            this.f15385o = new String(this.f15377g, this.f15378h, this.f15384n);
            this.f15378h += this.f15384n;
        } else if (i10 != 8 && i10 != 9 && i10 != 10) {
            throw new IllegalStateException("Expected an int but was " + Q() + z());
        } else {
            if (i10 == 10) {
                N = P();
            } else {
                N = N(i10 == 8 ? '\'' : '\"');
            }
            this.f15385o = N;
            try {
                int parseInt = Integer.parseInt(this.f15385o);
                this.f15382l = 0;
                int[] iArr2 = this.f15389s;
                int i13 = this.f15387q - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f15382l = 11;
        double parseDouble = Double.parseDouble(this.f15385o);
        int i14 = (int) parseDouble;
        if (i14 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f15385o + z());
        }
        this.f15385o = null;
        this.f15382l = 0;
        int[] iArr3 = this.f15389s;
        int i15 = this.f15387q - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public long G() {
        String N;
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            this.f15382l = 0;
            int[] iArr = this.f15389s;
            int i11 = this.f15387q - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f15383m;
        }
        if (i10 == 16) {
            this.f15385o = new String(this.f15377g, this.f15378h, this.f15384n);
            this.f15378h += this.f15384n;
        } else if (i10 != 8 && i10 != 9 && i10 != 10) {
            throw new IllegalStateException("Expected a long but was " + Q() + z());
        } else {
            if (i10 == 10) {
                N = P();
            } else {
                N = N(i10 == 8 ? '\'' : '\"');
            }
            this.f15385o = N;
            try {
                long parseLong = Long.parseLong(this.f15385o);
                this.f15382l = 0;
                int[] iArr2 = this.f15389s;
                int i12 = this.f15387q - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f15382l = 11;
        double parseDouble = Double.parseDouble(this.f15385o);
        long j10 = (long) parseDouble;
        if (j10 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f15385o + z());
        }
        this.f15385o = null;
        this.f15382l = 0;
        int[] iArr3 = this.f15389s;
        int i13 = this.f15387q - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return j10;
    }

    public String I() {
        char c10;
        String N;
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 14) {
            N = P();
        } else {
            if (i10 == 12) {
                c10 = '\'';
            } else if (i10 != 13) {
                throw new IllegalStateException("Expected a name but was " + Q() + z());
            } else {
                c10 = '\"';
            }
            N = N(c10);
        }
        this.f15382l = 0;
        this.f15388r[this.f15387q - 1] = N;
        return N;
    }

    public void K() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 7) {
            this.f15382l = 0;
            int[] iArr = this.f15389s;
            int i11 = this.f15387q - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + Q() + z());
    }

    public String O() {
        String str;
        char c10;
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 10) {
            str = P();
        } else {
            if (i10 == 8) {
                c10 = '\'';
            } else if (i10 == 9) {
                c10 = '\"';
            } else if (i10 == 11) {
                str = this.f15385o;
                this.f15385o = null;
            } else if (i10 == 15) {
                str = Long.toString(this.f15383m);
            } else if (i10 != 16) {
                throw new IllegalStateException("Expected a string but was " + Q() + z());
            } else {
                str = new String(this.f15377g, this.f15378h, this.f15384n);
                this.f15378h += this.f15384n;
            }
            str = N(c10);
        }
        this.f15382l = 0;
        int[] iArr = this.f15389s;
        int i11 = this.f15387q - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    public b Q() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        switch (i10) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void V(boolean z9) {
        this.f15376f = z9;
    }

    public void a() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 3) {
            T(1);
            this.f15389s[this.f15387q - 1] = 0;
            this.f15382l = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + Q() + z());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a0() {
        int i10 = 0;
        do {
            int i11 = this.f15382l;
            if (i11 == 0) {
                i11 = h();
            }
            switch (i11) {
                case 1:
                    T(3);
                    i10++;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f15388r[this.f15387q - 1] = null;
                    }
                    this.f15387q--;
                    i10--;
                    break;
                case 3:
                    T(1);
                    i10++;
                    break;
                case 4:
                    this.f15387q--;
                    i10--;
                    break;
                case 8:
                    W('\'');
                    break;
                case 9:
                    W('\"');
                    break;
                case 10:
                    Z();
                    break;
                case 12:
                    W('\'');
                    if (i10 == 0) {
                        this.f15388r[this.f15387q - 1] = "<skipped>";
                        break;
                    }
                    break;
                case 13:
                    W('\"');
                    if (i10 == 0) {
                        this.f15388r[this.f15387q - 1] = "<skipped>";
                        break;
                    }
                    break;
                case 14:
                    Z();
                    if (i10 == 0) {
                        this.f15388r[this.f15387q - 1] = "<skipped>";
                        break;
                    }
                    break;
                case 16:
                    this.f15378h += this.f15384n;
                    break;
                case 17:
                    return;
            }
            this.f15382l = 0;
        } while (i10 > 0);
        int[] iArr = this.f15389s;
        int i12 = this.f15387q - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public void b() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 1) {
            T(3);
            this.f15382l = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + Q() + z());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15382l = 0;
        this.f15386p[0] = 8;
        this.f15387q = 1;
        this.f15375e.close();
    }

    int h() {
        int i10;
        int J;
        int[] iArr = this.f15386p;
        int i11 = this.f15387q;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 != 2) {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5 && (J = J(true)) != 44) {
                    if (J != 59) {
                        if (J == 125) {
                            this.f15382l = 2;
                            return 2;
                        }
                        throw b0("Unterminated object");
                    }
                    c();
                }
                int J2 = J(true);
                if (J2 == 34) {
                    i10 = 13;
                } else if (J2 == 39) {
                    c();
                    i10 = 12;
                } else if (J2 == 125) {
                    if (i12 != 5) {
                        this.f15382l = 2;
                        return 2;
                    }
                    throw b0("Expected name");
                } else {
                    c();
                    this.f15378h--;
                    if (!y((char) J2)) {
                        throw b0("Expected name");
                    }
                    i10 = 14;
                }
            } else if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int J3 = J(true);
                if (J3 != 58) {
                    if (J3 != 61) {
                        throw b0("Expected ':'");
                    }
                    c();
                    if (this.f15378h < this.f15379i || n(1)) {
                        char[] cArr = this.f15377g;
                        int i13 = this.f15378h;
                        if (cArr[i13] == '>') {
                            this.f15378h = i13 + 1;
                        }
                    }
                }
            } else if (i12 == 6) {
                if (this.f15376f) {
                    g();
                }
                this.f15386p[this.f15387q - 1] = 7;
            } else if (i12 == 7) {
                if (J(false) == -1) {
                    i10 = 17;
                } else {
                    c();
                    this.f15378h--;
                }
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
            this.f15382l = i10;
            return i10;
        } else {
            int J4 = J(true);
            if (J4 != 44) {
                if (J4 != 59) {
                    if (J4 == 93) {
                        this.f15382l = 4;
                        return 4;
                    }
                    throw b0("Unterminated array");
                }
                c();
            }
        }
        int J5 = J(true);
        if (J5 != 34) {
            if (J5 == 39) {
                c();
                this.f15382l = 8;
                return 8;
            }
            if (J5 != 44 && J5 != 59) {
                if (J5 == 91) {
                    this.f15382l = 3;
                    return 3;
                } else if (J5 != 93) {
                    if (J5 == 123) {
                        this.f15382l = 1;
                        return 1;
                    }
                    this.f15378h--;
                    int R = R();
                    if (R != 0) {
                        return R;
                    }
                    int S = S();
                    if (S != 0) {
                        return S;
                    }
                    if (!y(this.f15377g[this.f15378h])) {
                        throw b0("Expected value");
                    }
                    c();
                    i10 = 10;
                } else if (i12 == 1) {
                    this.f15382l = 4;
                    return 4;
                }
            }
            if (i12 == 1 || i12 == 2) {
                c();
                this.f15378h--;
                this.f15382l = 7;
                return 7;
            }
            throw b0("Unexpected value");
        }
        i10 = 9;
        this.f15382l = i10;
        return i10;
    }

    public void i() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + Q() + z());
        }
        int i11 = this.f15387q - 1;
        this.f15387q = i11;
        int[] iArr = this.f15389s;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f15382l = 0;
    }

    public void l() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + Q() + z());
        }
        int i11 = this.f15387q - 1;
        this.f15387q = i11;
        this.f15388r[i11] = null;
        int[] iArr = this.f15389s;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f15382l = 0;
    }

    public String p() {
        return r(false);
    }

    public String t() {
        return r(true);
    }

    public String toString() {
        return getClass().getSimpleName() + z();
    }

    public boolean u() {
        int i10 = this.f15382l;
        if (i10 == 0) {
            i10 = h();
        }
        return (i10 == 2 || i10 == 4 || i10 == 17) ? false : true;
    }

    public final boolean v() {
        return this.f15376f;
    }

    String z() {
        return " at line " + (this.f15380j + 1) + " column " + ((this.f15378h - this.f15381k) + 1) + " path " + p();
    }
}
