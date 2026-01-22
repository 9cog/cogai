package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.EOFException;
/* compiled from: PG */
/* renamed from: bfm  reason: default package */
/* loaded from: classes.dex */
public final class bfm extends bfl {
    private static final oym f;
    private static final oym g;
    private static final oym h;
    private static final oym i;
    private static final oym j;
    private final oyl k;
    private final oyj l;
    private int m = 0;
    private long n;
    private int o;
    private String p;

    static {
        oym oymVar = oym.a;
        f = obr.bt("'\\");
        g = obr.bt("\"\\");
        h = obr.bt("{}[]:, \n\t\r\f/\\;#=");
        i = obr.bt("\n\r");
        j = obr.bt("*/");
    }

    public bfm(oyl oylVar) {
        this.k = oylVar;
        this.l = ((ozc) oylVar).b;
        k(6);
    }

    private final boolean A(int i2) {
        if (i2 != 9 && i2 != 10 && i2 != 12 && i2 != 13 && i2 != 32) {
            if (i2 != 35) {
                if (i2 != 44) {
                    if (i2 != 47 && i2 != 61) {
                        if (i2 != 123 && i2 != 125 && i2 != 58) {
                            if (i2 != 59) {
                                switch (i2) {
                                    case 91:
                                    case 93:
                                        return false;
                                    case 92:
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
            w();
            return false;
        }
        return false;
    }

    private final int B(String str, abs absVar) {
        int length = ((String[]) absVar.a).length;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(((String[]) absVar.a)[i2])) {
                this.m = 0;
                this.d[this.b - 1] = str;
                return i2;
            }
        }
        return -1;
    }

    private final char r() {
        int i2;
        if (this.k.A(1L)) {
            byte d = this.l.d();
            if (d != 10 && d != 34 && d != 39 && d != 47 && d != 92) {
                if (d != 98) {
                    if (d != 102) {
                        if (d == 110) {
                            return '\n';
                        }
                        if (d != 114) {
                            if (d != 116) {
                                if (d == 117) {
                                    if (this.k.A(4L)) {
                                        char c = 0;
                                        for (int i3 = 0; i3 < 4; i3++) {
                                            byte c2 = this.l.c(i3);
                                            char c3 = (char) (c << 4);
                                            if (c2 >= 48 && c2 <= 57) {
                                                i2 = c2 - 48;
                                            } else if (c2 >= 97 && c2 <= 102) {
                                                i2 = c2 - 87;
                                            } else if (c2 < 65 || c2 > 70) {
                                                throw c("\\u".concat(this.l.m(4L)));
                                            } else {
                                                i2 = c2 - 55;
                                            }
                                            c = (char) (c3 + i2);
                                        }
                                        this.l.y(4L);
                                        return c;
                                    }
                                    throw new EOFException("Unterminated escape sequence at path ".concat(d()));
                                }
                                throw c("Invalid escape sequence: \\" + ((char) d));
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return (char) d;
        }
        throw c("Unterminated escape sequence");
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01ba, code lost:
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01bf, code lost:
        if (A(r10) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01c3, code lost:
        if (r1 != 2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01c5, code lost:
        if (r9 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01cb, code lost:
        if (r5 != Long.MIN_VALUE) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01cd, code lost:
        if (r7 == 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01d0, code lost:
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01d5, code lost:
        if (r5 != 0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01d7, code lost:
        if (r3 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01d9, code lost:
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01da, code lost:
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01db, code lost:
        if (r3 == 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01de, code lost:
        r5 = -r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01df, code lost:
        r19.n = r5;
        r19.l.y(r1);
        r19.m = 16;
        r3 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01ed, code lost:
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01ef, code lost:
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01f0, code lost:
        if (r2 == 2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01f3, code lost:
        if (r2 == 4) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01f5, code lost:
        if (r2 != 7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01f7, code lost:
        r19.o = r4;
        r3 = 17;
        r19.m = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0225, code lost:
        r3 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0248 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int s() {
        int i2;
        int t;
        String str;
        String str2;
        int i3;
        byte c;
        int i4;
        int i5;
        int i6;
        boolean z;
        int[] iArr = this.c;
        int i7 = this.b - 1;
        int i8 = iArr[i7];
        int i9 = 4;
        int i10 = 1;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else {
            if (i8 == 2) {
                int t2 = t(true);
                this.l.d();
                if (t2 != 44) {
                    if (t2 != 59) {
                        if (t2 != 93) {
                            throw c("Unterminated array");
                        }
                        this.m = i9;
                        return i9;
                    }
                    w();
                }
            } else {
                if (i8 != 3 && i8 != 5) {
                    if (i8 == 4) {
                        iArr[i7] = 5;
                        int t3 = t(true);
                        this.l.d();
                        if (t3 != 58) {
                            if (t3 == 61) {
                                w();
                                if (this.k.A(1L) && this.l.c(0L) == 62) {
                                    this.l.d();
                                }
                            } else {
                                throw c("Expected ':'");
                            }
                        }
                    } else if (i8 == 6) {
                        iArr[i7] = 7;
                    } else if (i8 == 7) {
                        i2 = 0;
                        if (t(false) == -1) {
                            i9 = 18;
                        } else {
                            w();
                        }
                    } else {
                        i2 = 0;
                        if (i8 == 8) {
                            throw new IllegalStateException("JsonReader is closed");
                        }
                    }
                } else {
                    iArr[i7] = 4;
                    if (i8 == 5) {
                        int t4 = t(true);
                        this.l.d();
                        if (t4 != 44) {
                            if (t4 != 59) {
                                if (t4 == 125) {
                                    i9 = 2;
                                } else {
                                    throw c("Unterminated object");
                                }
                            } else {
                                w();
                            }
                        }
                    }
                    int t5 = t(true);
                    if (t5 != 34) {
                        if (t5 != 39) {
                            if (t5 != 125) {
                                w();
                                if (A((char) t5)) {
                                    i9 = 14;
                                } else {
                                    throw c("Expected name");
                                }
                            } else if (i8 != 5) {
                                this.l.d();
                                this.m = 2;
                                return 2;
                            } else {
                                throw c("Expected name");
                            }
                        } else {
                            this.l.d();
                            w();
                            this.m = 12;
                            return 12;
                        }
                    } else {
                        this.l.d();
                        this.m = 13;
                        return 13;
                    }
                }
                this.m = i9;
                return i9;
            }
            t = t(true);
            if (t == 34) {
                if (t != 39) {
                    if (t != 44 && t != 59) {
                        if (t != 91) {
                            if (t != 93) {
                                if (t != 123) {
                                    byte c2 = this.l.c(0L);
                                    if (c2 != 116 && c2 != 84) {
                                        if (c2 != 102 && c2 != 70) {
                                            if (c2 == 110 || c2 == 78) {
                                                str = "NULL";
                                                str2 = "null";
                                                i3 = 7;
                                            }
                                            i3 = i2;
                                            if (i3 != 0) {
                                                int i11 = i2;
                                                int i12 = i11;
                                                int i13 = i12;
                                                boolean z2 = true;
                                                long j2 = 0;
                                                while (true) {
                                                    int i14 = i12 + 1;
                                                    if (!this.k.A(i14)) {
                                                        int i15 = i11;
                                                        break;
                                                    }
                                                    byte c3 = this.l.c(i12);
                                                    if (c3 != 43) {
                                                        if (c3 != 69 && c3 != 101) {
                                                            if (c3 != 45) {
                                                                if (c3 != 46) {
                                                                    if (c3 < 48 || c3 > 57) {
                                                                        break;
                                                                    }
                                                                    if (i11 != 1 && i11 != 0) {
                                                                        if (i11 == 2) {
                                                                            if (j2 == 0) {
                                                                                i4 = i2;
                                                                                break;
                                                                            }
                                                                            int i16 = (j2 > (-922337203685477580L) ? 1 : (j2 == (-922337203685477580L) ? 0 : -1));
                                                                            int i17 = i11;
                                                                            long j3 = (10 * j2) - (c3 - 48);
                                                                            if (i16 <= 0 && (i16 != 0 || j3 >= j2)) {
                                                                                z = false;
                                                                            } else {
                                                                                z = true;
                                                                            }
                                                                            z2 &= z;
                                                                            j2 = j3;
                                                                            i6 = i17;
                                                                        } else {
                                                                            int i18 = i11;
                                                                            if (i18 == 3) {
                                                                                i6 = 4;
                                                                            } else {
                                                                                if (i18 != 5 && i18 != 6) {
                                                                                    i6 = i18;
                                                                                }
                                                                                i6 = 7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        j2 = -(c3 - 48);
                                                                        i6 = 2;
                                                                    }
                                                                    i11 = i6;
                                                                    i12 = i14;
                                                                    i2 = 0;
                                                                } else if (i11 != 2) {
                                                                    break;
                                                                } else {
                                                                    i6 = 3;
                                                                    i11 = i6;
                                                                    i12 = i14;
                                                                    i2 = 0;
                                                                }
                                                            } else {
                                                                int i19 = i11;
                                                                i5 = 6;
                                                                if (i19 == 0) {
                                                                    i6 = 1;
                                                                    i13 = 1;
                                                                    i11 = i6;
                                                                    i12 = i14;
                                                                    i2 = 0;
                                                                } else {
                                                                    if (i19 != 5) {
                                                                        break;
                                                                    }
                                                                    i6 = i5;
                                                                    i11 = i6;
                                                                    i12 = i14;
                                                                    i2 = 0;
                                                                }
                                                            }
                                                        } else {
                                                            int i20 = i11;
                                                            i6 = 5;
                                                            if (i20 != 2 && i20 != 4) {
                                                                break;
                                                            }
                                                            i11 = i6;
                                                            i12 = i14;
                                                            i2 = 0;
                                                        }
                                                    } else {
                                                        int i21 = i11;
                                                        i5 = 6;
                                                        if (i21 != 5) {
                                                            break;
                                                        }
                                                        i6 = i5;
                                                        i11 = i6;
                                                        i12 = i14;
                                                        i2 = 0;
                                                    }
                                                }
                                                if (i4 != 0) {
                                                    return i4;
                                                }
                                                if (A(this.l.c(0L))) {
                                                    w();
                                                    this.m = 10;
                                                    return 10;
                                                }
                                                throw c("Expected value");
                                            }
                                            return i3;
                                        }
                                        str = "FALSE";
                                        str2 = "false";
                                        i3 = 6;
                                    } else {
                                        str = "TRUE";
                                        str2 = "true";
                                        i3 = 5;
                                    }
                                    int i22 = 1;
                                    while (true) {
                                        int length = str2.length();
                                        if (i22 < length) {
                                            int i23 = i22 + 1;
                                            if (!this.k.A(i23) || ((c = this.l.c(i22)) != str2.charAt(i22) && c != str.charAt(i22))) {
                                                break;
                                            }
                                            i22 = i23;
                                        } else {
                                            long j4 = length;
                                            if (!this.k.A(length + 1) || !A(this.l.c(j4))) {
                                                this.l.y(j4);
                                                this.m = i3;
                                            }
                                        }
                                    }
                                    i3 = i2;
                                    if (i3 != 0) {
                                    }
                                } else {
                                    this.l.d();
                                    this.m = 1;
                                    return 1;
                                }
                            } else if (i8 == 1) {
                                this.l.d();
                                this.m = 4;
                                return 4;
                            }
                        } else {
                            this.l.d();
                            this.m = 3;
                            return 3;
                        }
                    }
                    if (i8 != 1 && i8 != 2) {
                        throw c("Unexpected value");
                    }
                    w();
                    this.m = 7;
                    return 7;
                }
                w();
                this.l.d();
                this.m = 8;
                return 8;
            }
            this.l.d();
            this.m = 9;
            return 9;
        }
        i2 = 0;
        t = t(true);
        if (t == 34) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        if (r3 == 47) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        return 47;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a5 A[EDGE_INSN: B:128:0x01a5->B:81:0x01a5 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int t(boolean z) {
        ozc ozcVar;
        String str;
        long j2;
        long j3;
        boolean z2;
        long j4;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            while (true) {
                int i4 = i3 + 1;
                if (this.k.A(i4)) {
                    byte c = this.l.c(i3);
                    if (c != 10 && c != 32 && c != 13 && c != 9) {
                        this.l.y(i3);
                        if (c == 47) {
                            if (!this.k.A(2L)) {
                                return 47;
                            }
                            w();
                            long j5 = 1;
                            byte c2 = this.l.c(1L);
                            if (c2 != 42) {
                                break;
                            }
                            this.l.d();
                            this.l.d();
                            oyl oylVar = this.k;
                            oym oymVar = j;
                            String str2 = "bytes";
                            ogo.e(oymVar, "bytes");
                            ogo.e(oymVar, "bytes");
                            ozc ozcVar2 = (ozc) oylVar;
                            if (!ozcVar2.c) {
                                long j6 = 0;
                                long j7 = 0;
                                while (true) {
                                    oyj oyjVar = ozcVar2.b;
                                    ogo.e(oymVar, str2);
                                    if (oymVar.b() > 0) {
                                        if (j7 >= j6) {
                                            ozd ozdVar = oyjVar.a;
                                            if (ozdVar != null) {
                                                long j8 = oyjVar.b;
                                                if (j8 - j7 < j7) {
                                                    while (j8 > j7) {
                                                        ozdVar = ozdVar.g;
                                                        ogo.b(ozdVar);
                                                        j8 -= ozdVar.c - ozdVar.b;
                                                    }
                                                    if (ozdVar != null) {
                                                        byte[] bArr = oymVar.b;
                                                        byte b = bArr[i2];
                                                        int b2 = oymVar.b();
                                                        ozcVar = ozcVar2;
                                                        str = str2;
                                                        long j9 = (oyjVar.b - b2) + j5;
                                                        long j10 = j8;
                                                        long j11 = j7;
                                                        while (j10 < j9) {
                                                            byte[] bArr2 = ozdVar.a;
                                                            j2 = j7;
                                                            int min = (int) Math.min(ozdVar.c, (ozdVar.b + j9) - j10);
                                                            int i5 = (int) ((ozdVar.b + j11) - j10);
                                                            while (i5 < min) {
                                                                int i6 = i5 + 1;
                                                                if (bArr2[i5] == b && ozl.b(ozdVar, i6, bArr, b2)) {
                                                                    j3 = (i5 - ozdVar.b) + j10;
                                                                    break;
                                                                }
                                                                i5 = i6;
                                                            }
                                                            j11 = j10 + (ozdVar.c - ozdVar.b);
                                                            ozdVar = ozdVar.f;
                                                            ogo.b(ozdVar);
                                                            j10 = j11;
                                                            j7 = j2;
                                                        }
                                                        j2 = j7;
                                                        j3 = -1;
                                                    }
                                                } else {
                                                    ozcVar = ozcVar2;
                                                    str = str2;
                                                    j2 = j7;
                                                    long j12 = 0;
                                                    while (true) {
                                                        long j13 = (ozdVar.c - ozdVar.b) + j12;
                                                        if (j13 > j2) {
                                                            break;
                                                        }
                                                        ozdVar = ozdVar.f;
                                                        ogo.b(ozdVar);
                                                        j12 = j13;
                                                    }
                                                    if (ozdVar != null) {
                                                        byte[] bArr3 = oymVar.b;
                                                        byte b3 = bArr3[0];
                                                        int b4 = oymVar.b();
                                                        long j14 = (oyjVar.b - b4) + 1;
                                                        long j15 = j2;
                                                        while (j12 < j14) {
                                                            byte[] bArr4 = ozdVar.a;
                                                            byte b5 = b3;
                                                            int min2 = (int) Math.min(ozdVar.c, (ozdVar.b + j14) - j12);
                                                            int i7 = (int) ((ozdVar.b + j15) - j12);
                                                            while (i7 < min2) {
                                                                int i8 = i7 + 1;
                                                                byte b6 = b5;
                                                                if (bArr4[i7] == b6 && ozl.b(ozdVar, i8, bArr3, b4)) {
                                                                    j3 = j12 + (i7 - ozdVar.b);
                                                                    break;
                                                                }
                                                                i7 = i8;
                                                                b5 = b6;
                                                            }
                                                            j15 = j12 + (ozdVar.c - ozdVar.b);
                                                            ozdVar = ozdVar.f;
                                                            ogo.b(ozdVar);
                                                            j12 = j15;
                                                            b3 = b5;
                                                        }
                                                    }
                                                    j3 = -1;
                                                }
                                                if (j3 == -1) {
                                                    break;
                                                }
                                                ozcVar2 = ozcVar;
                                                oyj oyjVar2 = ozcVar2.b;
                                                ozi oziVar = ozcVar2.a;
                                                long j16 = oyjVar2.b;
                                                if (oziVar.b(oyjVar2, 8192L) == -1) {
                                                    j3 = -1;
                                                    break;
                                                }
                                                j5 = 1;
                                                j7 = Math.max(j2, (j16 - oymVar.b()) + 1);
                                                str2 = str;
                                                i2 = 0;
                                                j6 = 0;
                                            }
                                            ozcVar = ozcVar2;
                                            str = str2;
                                            j2 = j7;
                                            j3 = -1;
                                            if (j3 == -1) {
                                            }
                                        } else {
                                            throw new IllegalArgumentException(a.as(j7, "fromIndex < 0: "));
                                        }
                                    } else {
                                        throw new IllegalArgumentException("bytes is empty");
                                    }
                                }
                                oyj oyjVar3 = this.l;
                                if (j3 != -1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    j4 = j3 + j.b();
                                } else {
                                    j4 = oyjVar3.b;
                                }
                                oyjVar3.y(j4);
                                if (!z2) {
                                    throw c("Unterminated comment");
                                }
                            } else {
                                throw new IllegalStateException("closed");
                            }
                        } else if (c == 35) {
                            w();
                            y();
                        } else {
                            return c;
                        }
                        i2 = 0;
                        i3 = 0;
                    } else {
                        i3 = i4;
                        i2 = 0;
                    }
                } else if (!z) {
                    return -1;
                } else {
                    throw new EOFException("End of input");
                }
            }
            this.l.d();
            this.l.d();
            y();
        }
    }

    private final String u(oym oymVar) {
        StringBuilder sb = null;
        while (true) {
            long i2 = this.k.i(oymVar);
            if (i2 != -1) {
                if (this.l.c(i2) == 92) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.l.m(i2));
                    this.l.d();
                    sb.append(r());
                } else if (sb == null) {
                    String m = this.l.m(i2);
                    this.l.d();
                    return m;
                } else {
                    sb.append(this.l.m(i2));
                    this.l.d();
                    return sb.toString();
                }
            } else {
                throw c("Unterminated string");
            }
        }
    }

    private final String v() {
        long i2 = this.k.i(h);
        if (i2 != -1) {
            return this.l.m(i2);
        }
        return this.l.l();
    }

    private final void w() {
        throw c("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    private final void x(oym oymVar) {
        while (true) {
            long i2 = this.k.i(oymVar);
            if (i2 != -1) {
                long j2 = 1 + i2;
                if (this.l.c(i2) == 92) {
                    this.l.y(j2);
                    r();
                } else {
                    this.l.y(j2);
                    return;
                }
            } else {
                throw c("Unterminated string");
            }
        }
    }

    private final void y() {
        long j2;
        long i2 = this.k.i(i);
        int i3 = (i2 > (-1L) ? 1 : (i2 == (-1L) ? 0 : -1));
        oyj oyjVar = this.l;
        if (i3 != 0) {
            j2 = i2 + 1;
        } else {
            j2 = oyjVar.b;
        }
        oyjVar.y(j2);
    }

    private final void z() {
        long i2 = this.k.i(h);
        int i3 = (i2 > (-1L) ? 1 : (i2 == (-1L) ? 0 : -1));
        oyj oyjVar = this.l;
        if (i3 == 0) {
            i2 = oyjVar.b;
        }
        oyjVar.y(i2);
    }

    @Override // defpackage.bfl
    public final double a() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 16) {
            this.m = 0;
            int[] iArr = this.e;
            int i3 = this.b - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.n;
        }
        if (i2 == 17) {
            this.p = this.l.m(this.o);
        } else if (i2 == 9) {
            this.p = u(g);
        } else if (i2 == 8) {
            this.p = u(f);
        } else if (i2 == 10) {
            this.p = v();
        } else if (i2 != 11) {
            throw new bfj(bfn.a(this, "Expected a double but was "));
        }
        this.m = 11;
        try {
            double parseDouble = Double.parseDouble(this.p);
            if (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble)) {
                this.p = null;
                this.m = 0;
                int[] iArr2 = this.e;
                int i4 = this.b - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseDouble;
            }
            throw new bfk("JSON forbids NaN and infinities: " + parseDouble + " at path " + d());
        } catch (NumberFormatException unused) {
            throw new bfj("Expected a double but was " + this.p + " at path " + d());
        }
    }

    @Override // defpackage.bfl
    public final int b() {
        String u;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 16) {
            long j2 = this.n;
            int i3 = (int) j2;
            if (j2 == i3) {
                this.m = 0;
                int[] iArr = this.e;
                int i4 = this.b - 1;
                iArr[i4] = iArr[i4] + 1;
                return i3;
            }
            throw new bfj("Expected an int but was " + j2 + " at path " + d());
        }
        if (i2 == 17) {
            this.p = this.l.m(this.o);
        } else {
            if (i2 != 9) {
                if (i2 == 8) {
                    u = u(f);
                } else if (i2 != 11) {
                    throw new bfj(bfn.a(this, "Expected an int but was "));
                }
            } else {
                u = u(g);
            }
            this.p = u;
            try {
                int parseInt = Integer.parseInt(u);
                this.m = 0;
                int[] iArr2 = this.e;
                int i5 = this.b - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        try {
            double parseDouble = Double.parseDouble(this.p);
            int i6 = (int) parseDouble;
            if (i6 == parseDouble) {
                this.p = null;
                this.m = 0;
                int[] iArr3 = this.e;
                int i7 = this.b - 1;
                iArr3[i7] = iArr3[i7] + 1;
                return i6;
            }
            throw new bfj("Expected an int but was " + this.p + " at path " + d());
        } catch (NumberFormatException unused2) {
            throw new bfj("Expected an int but was " + this.p + " at path " + d());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.m = 0;
        this.c[0] = 8;
        this.b = 1;
        this.l.w();
        this.k.close();
    }

    @Override // defpackage.bfl
    public final String e() {
        String str;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 14) {
            str = v();
        } else if (i2 == 13) {
            str = u(g);
        } else if (i2 == 12) {
            str = u(f);
        } else if (i2 == 15) {
            str = this.p;
        } else {
            throw new bfj(bfn.a(this, "Expected a name but was "));
        }
        this.m = 0;
        this.d[this.b - 1] = str;
        return str;
    }

    @Override // defpackage.bfl
    public final String f() {
        String m;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 10) {
            m = v();
        } else if (i2 == 9) {
            m = u(g);
        } else if (i2 == 8) {
            m = u(f);
        } else if (i2 == 11) {
            m = this.p;
            this.p = null;
        } else if (i2 == 16) {
            m = Long.toString(this.n);
        } else if (i2 == 17) {
            m = this.l.m(this.o);
        } else {
            throw new bfj(bfn.a(this, "Expected a string but was "));
        }
        this.m = 0;
        int[] iArr = this.e;
        int i3 = this.b - 1;
        iArr[i3] = iArr[i3] + 1;
        return m;
    }

    @Override // defpackage.bfl
    public final void g() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 3) {
            k(1);
            this.e[this.b - 1] = 0;
            this.m = 0;
            return;
        }
        throw new bfj(bfn.a(this, "Expected BEGIN_ARRAY but was "));
    }

    @Override // defpackage.bfl
    public final void h() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 1) {
            k(3);
            this.m = 0;
            return;
        }
        throw new bfj(bfn.a(this, "Expected BEGIN_OBJECT but was "));
    }

    @Override // defpackage.bfl
    public final void i() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 4) {
            int i3 = this.b;
            this.b = i3 - 1;
            int[] iArr = this.e;
            int i4 = i3 - 2;
            iArr[i4] = iArr[i4] + 1;
            this.m = 0;
            return;
        }
        throw new bfj(bfn.a(this, "Expected END_ARRAY but was "));
    }

    @Override // defpackage.bfl
    public final void j() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 2) {
            int i3 = this.b;
            int i4 = i3 - 1;
            this.b = i4;
            this.d[i4] = null;
            int[] iArr = this.e;
            int i5 = i3 - 2;
            iArr[i5] = iArr[i5] + 1;
            this.m = 0;
            return;
        }
        throw new bfj(bfn.a(this, "Expected END_OBJECT but was "));
    }

    @Override // defpackage.bfl
    public final void l() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 14) {
            z();
        } else if (i2 == 13) {
            x(g);
        } else if (i2 == 12) {
            x(f);
        } else if (i2 != 15) {
            throw new bfj(bfn.a(this, "Expected a name but was "));
        }
        this.m = 0;
        this.d[this.b - 1] = "null";
    }

    @Override // defpackage.bfl
    public final void m() {
        int i2 = 0;
        do {
            int i3 = this.m;
            if (i3 == 0) {
                i3 = s();
            }
            if (i3 == 3) {
                k(1);
            } else if (i3 == 1) {
                k(3);
            } else {
                if (i3 == 4) {
                    i2--;
                    if (i2 >= 0) {
                        this.b--;
                    } else {
                        throw new bfj(bfn.a(this, "Expected a value but was "));
                    }
                } else if (i3 == 2) {
                    i2--;
                    if (i2 >= 0) {
                        this.b--;
                    } else {
                        throw new bfj(bfn.a(this, "Expected a value but was "));
                    }
                } else if (i3 != 14 && i3 != 10) {
                    if (i3 != 9 && i3 != 13) {
                        if (i3 != 8 && i3 != 12) {
                            if (i3 == 17) {
                                this.l.y(this.o);
                            } else if (i3 == 18) {
                                throw new bfj(bfn.a(this, "Expected a value but was "));
                            }
                        } else {
                            x(f);
                        }
                    } else {
                        x(g);
                    }
                } else {
                    z();
                }
                this.m = 0;
            }
            i2++;
            this.m = 0;
        } while (i2 != 0);
        int[] iArr = this.e;
        int i4 = this.b - 1;
        iArr[i4] = iArr[i4] + 1;
        this.d[i4] = "null";
    }

    @Override // defpackage.bfl
    public final boolean n() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 != 2 && i2 != 4 && i2 != 18) {
            return true;
        }
        return false;
    }

    @Override // defpackage.bfl
    public final boolean o() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        if (i2 == 5) {
            this.m = 0;
            int[] iArr = this.e;
            int i3 = this.b - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        } else if (i2 == 6) {
            this.m = 0;
            int[] iArr2 = this.e;
            int i4 = this.b - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return false;
        } else {
            throw new bfj(bfn.a(this, "Expected a boolean but was "));
        }
    }

    @Override // defpackage.bfl
    public final int p() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = s();
        }
        switch (i2) {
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
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c4 A[SYNTHETIC] */
    @Override // defpackage.bfl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q(abs absVar) {
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        ozd ozdVar;
        int i6;
        int i7;
        int i8 = this.m;
        if (i8 == 0) {
            i8 = s();
        }
        int i9 = -1;
        if (i8 < 12 || i8 > 15) {
            return -1;
        }
        if (i8 == 15) {
            return B(this.p, absVar);
        }
        oyl oylVar = this.k;
        Object obj = absVar.b;
        ozc ozcVar = (ozc) oylVar;
        if (!ozcVar.c) {
            while (true) {
                oyj oyjVar = ozcVar.b;
                byte[] bArr = ozl.a;
                ozd ozdVar2 = oyjVar.a;
                if (ozdVar2 != null) {
                    int[] iArr = ((oyu) obj).b;
                    int i10 = ozdVar2.b;
                    int i11 = ozdVar2.c;
                    byte[] bArr2 = ozdVar2.a;
                    i2 = i9;
                    ozd ozdVar3 = ozdVar2;
                    int i12 = 0;
                    while (true) {
                        int i13 = iArr[i12];
                        int i14 = iArr[i12 + 1];
                        if (i14 != i9) {
                            i2 = i14;
                        }
                        if (ozdVar3 == null) {
                            break;
                        }
                        int i15 = i12 + 2;
                        if (i13 < 0) {
                            int i16 = (-i13) + i15;
                            while (true) {
                                int i17 = i10 + 1;
                                int i18 = i15 + 1;
                                if ((bArr2[i10] & 255) != iArr[i15]) {
                                    break;
                                }
                                boolean z2 = true;
                                if (i18 == i16) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (i17 == i11) {
                                    ogo.b(ozdVar3);
                                    ozdVar = ozdVar3.f;
                                    ogo.b(ozdVar);
                                    i5 = ozdVar.b;
                                    bArr2 = ozdVar.a;
                                    i6 = ozdVar.c;
                                    if (ozdVar == ozdVar2) {
                                        if (!z) {
                                            break;
                                        }
                                        ozdVar = null;
                                    } else {
                                        z2 = z;
                                    }
                                } else {
                                    z2 = z;
                                    int i19 = i11;
                                    i5 = i17;
                                    ozdVar = ozdVar3;
                                    i6 = i19;
                                }
                                if (z2) {
                                    i3 = iArr[i18];
                                    i10 = i5;
                                    i11 = i6;
                                    ozdVar3 = ozdVar;
                                    break;
                                }
                                i15 = i18;
                                i10 = i5;
                                i11 = i6;
                                ozdVar3 = ozdVar;
                            }
                        } else {
                            int i20 = i10 + 1;
                            int i21 = bArr2[i10] & 255;
                            int i22 = i15 + i13;
                            while (i15 != i22) {
                                if (i21 == iArr[i15]) {
                                    i3 = iArr[i15 + i13];
                                    if (i20 == i11) {
                                        ozdVar3 = ozdVar3.f;
                                        ogo.b(ozdVar3);
                                        i10 = ozdVar3.b;
                                        bArr2 = ozdVar3.a;
                                        i11 = ozdVar3.c;
                                        if (ozdVar3 == ozdVar2) {
                                            ozdVar3 = null;
                                        }
                                    } else {
                                        i10 = i20;
                                    }
                                    if (i3 >= 0) {
                                        i2 = i3;
                                        break;
                                    }
                                    i12 = -i3;
                                    i9 = -1;
                                } else {
                                    i15++;
                                }
                            }
                            break;
                        }
                        if (i2 != i4) {
                            if (i2 != -1) {
                                ozcVar.b.y(((oyu) obj).a[i2].b());
                                i7 = -1;
                            }
                        } else if (ozcVar.a.b(ozcVar.b, 8192L) == -1) {
                            break;
                        } else {
                            i9 = -1;
                        }
                    }
                    i4 = -2;
                    if (i2 != i4) {
                    }
                }
                i4 = -2;
                i2 = -2;
                if (i2 != i4) {
                }
            }
            i7 = -1;
            i2 = -1;
            if (i2 != i7) {
                this.m = 0;
                this.d[this.b + i7] = ((String[]) absVar.a)[i2];
                return i2;
            }
            String str = this.d[this.b + i7];
            String e = e();
            int B = B(e, absVar);
            if (B == i7) {
                this.m = 15;
                this.p = e;
                this.d[this.b + i7] = str;
                return i7;
            }
            return B;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        String obj = this.k.toString();
        return "JsonReader(" + obj + ")";
    }
}
