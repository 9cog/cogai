package defpackage;

import j$.util.DesugarCollections;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: ova  reason: default package */
/* loaded from: classes.dex */
public final class ova {
    static {
        oym oymVar = oym.a;
        obr.bt("\"\\");
        obr.bt("\t ,=");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0290, code lost:
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0297, code lost:
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x029e, code lost:
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02a5, code lost:
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03b9, code lost:
        if (defpackage.oty.s(r0) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x04a3, code lost:
        if (r9 == null) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x04b3, code lost:
        if (r2 == null) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0518, code lost:
        if (r0 != null) goto L306;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v13 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(osz oszVar, otj otjVar, oth othVar) {
        int i;
        List list;
        List list2;
        List list3;
        int i2;
        otj otjVar2;
        long j;
        osx osxVar;
        boolean z;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        char c;
        List list4;
        List list5;
        int i4;
        int size;
        int size2;
        String q;
        String str5;
        List list6;
        int i5;
        String str6;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long parseLong;
        ogo.e(othVar, "headers");
        if (oszVar != osz.a) {
            Pattern pattern = osx.a;
            ogo.e(othVar, "headers");
            int a = othVar.a();
            boolean z2 = false;
            int i21 = 0;
            ArrayList arrayList = null;
            while (true) {
                i = 2;
                if (i21 >= a) {
                    break;
                }
                if (ogy.A("Set-Cookie", othVar.c(i21))) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                    }
                    arrayList.add(othVar.d(i21));
                }
                i21++;
            }
            if (arrayList != null) {
                list = DesugarCollections.unmodifiableList(arrayList);
                ogo.b(list);
            } else {
                list = odc.a;
            }
            List list7 = list;
            int size3 = list7.size();
            int i22 = 0;
            ArrayList arrayList2 = null;
            loop1: while (i22 < size3) {
                String str7 = (String) list7.get(i22);
                ogo.e(str7, "setCookie");
                long currentTimeMillis = System.currentTimeMillis();
                ogo.e(str7, "setCookie");
                char c2 = ';';
                int C = oty.C(str7, ';', z2 ? 1 : 0, 6);
                char c3 = '=';
                int C2 = oty.C(str7, '=', C, i);
                if (C2 != C) {
                    String m = oty.m(str7, z2 ? 1 : 0, C2);
                    if (m.length() != 0 && oty.c(m) == -1) {
                        String m2 = oty.m(str7, C2 + 1, C);
                        if (oty.c(m2) == -1) {
                            int length = str7.length();
                            int i23 = C + 1;
                            boolean z3 = true;
                            boolean z4 = z2 ? 1 : 0;
                            boolean z5 = z4;
                            boolean z6 = z5;
                            boolean z7 = true;
                            long j2 = -1;
                            long j3 = 253402300799999L;
                            String str8 = null;
                            String str9 = null;
                            ?? r3 = z2;
                            while (true) {
                                long j4 = Long.MAX_VALUE;
                                if (i23 < length) {
                                    int a2 = oty.a(str7, c2, i23, length);
                                    int a3 = oty.a(str7, c3, i23, a2);
                                    String m3 = oty.m(str7, i23, a3);
                                    if (a3 < a2) {
                                        str5 = oty.m(str7, a3 + 1, a2);
                                    } else {
                                        str5 = "";
                                    }
                                    if (ogy.A(m3, "expires")) {
                                        try {
                                            int length2 = str5.length();
                                            int q2 = okl.q(str5, r3, length2, r3);
                                            Matcher matcher = osx.d.matcher(str5);
                                            i7 = -1;
                                            int i24 = -1;
                                            i5 = -1;
                                            int i25 = -1;
                                            i8 = -1;
                                            i9 = -1;
                                            while (q2 < length2) {
                                                list6 = list7;
                                                try {
                                                    int q3 = okl.q(str5, q2 + 1, length2, z3);
                                                    matcher.region(q2, q3);
                                                    try {
                                                        if (i7 == -1) {
                                                            if (matcher.usePattern(osx.d).matches()) {
                                                                String group = matcher.group(1);
                                                                ogo.d(group, "group(...)");
                                                                int parseInt = Integer.parseInt(group);
                                                                try {
                                                                    String group2 = matcher.group(2);
                                                                    ogo.d(group2, "group(...)");
                                                                    int parseInt2 = Integer.parseInt(group2);
                                                                    String group3 = matcher.group(3);
                                                                    ogo.d(group3, "group(...)");
                                                                    i8 = parseInt2;
                                                                    i9 = Integer.parseInt(group3);
                                                                    i7 = parseInt;
                                                                    i15 = i25;
                                                                    str6 = str7;
                                                                    int i26 = i5;
                                                                    i5 = size3;
                                                                    i20 = i26;
                                                                    q2 = okl.q(str5, q3 + 1, length2, false);
                                                                    str7 = str6;
                                                                    list7 = list6;
                                                                    str6 = i15;
                                                                    z3 = true;
                                                                    int i27 = i5;
                                                                    i5 = i20;
                                                                    size3 = i27;
                                                                    i25 = str6;
                                                                } catch (IllegalArgumentException unused) {
                                                                    i5 = size3;
                                                                    str6 = str7;
                                                                    i6 = 2;
                                                                }
                                                            } else {
                                                                i15 = i25;
                                                                i14 = -1;
                                                                i13 = -1;
                                                            }
                                                        } else {
                                                            i13 = i7;
                                                            i14 = -1;
                                                            i15 = i25;
                                                        }
                                                        if (i15 == i14) {
                                                            if (matcher.usePattern(osx.c).matches()) {
                                                                String group4 = matcher.group(1);
                                                                ogo.d(group4, "group(...)");
                                                                i15 = Integer.parseInt(group4);
                                                                str6 = str7;
                                                                i7 = i13;
                                                                int i262 = i5;
                                                                i5 = size3;
                                                                i20 = i262;
                                                                q2 = okl.q(str5, q3 + 1, length2, false);
                                                                str7 = str6;
                                                                list7 = list6;
                                                                str6 = i15;
                                                                z3 = true;
                                                                int i272 = i5;
                                                                i5 = i20;
                                                                size3 = i272;
                                                                i25 = str6;
                                                            } else {
                                                                i17 = i5;
                                                                i15 = -1;
                                                                i5 = size3;
                                                                i16 = -1;
                                                            }
                                                        } else {
                                                            int i28 = size3;
                                                            i16 = i14;
                                                            i17 = i5;
                                                            i5 = i28;
                                                        }
                                                        if (i17 == i16) {
                                                            try {
                                                                if (matcher.usePattern(osx.b).matches()) {
                                                                    String group5 = matcher.group(1);
                                                                    ogo.d(group5, "group(...)");
                                                                    Locale locale = Locale.US;
                                                                    ogo.d(locale, "US");
                                                                    String lowerCase = group5.toLowerCase(locale);
                                                                    ogo.d(lowerCase, "toLowerCase(...)");
                                                                    String pattern2 = osx.b.pattern();
                                                                    ogo.d(pattern2, "pattern(...)");
                                                                    str6 = str7;
                                                                    i17 = ogy.F(pattern2, lowerCase, 0, 6) / 4;
                                                                    i20 = i17;
                                                                    i7 = i13;
                                                                    q2 = okl.q(str5, q3 + 1, length2, false);
                                                                    str7 = str6;
                                                                    list7 = list6;
                                                                    str6 = i15;
                                                                    z3 = true;
                                                                    int i2722 = i5;
                                                                    i5 = i20;
                                                                    size3 = i2722;
                                                                    i25 = str6;
                                                                } else {
                                                                    str6 = str7;
                                                                    i18 = i24;
                                                                    i17 = -1;
                                                                    i19 = -1;
                                                                }
                                                            } catch (IllegalArgumentException unused2) {
                                                                str6 = str7;
                                                                i6 = 2;
                                                                i23 = a2 + 1;
                                                                i = i6;
                                                                size3 = i5;
                                                                str7 = str6;
                                                                list7 = list6;
                                                                r3 = 0;
                                                                c2 = ';';
                                                                c3 = '=';
                                                                z3 = true;
                                                            }
                                                        } else {
                                                            str6 = str7;
                                                            i19 = i16;
                                                            i18 = i24;
                                                        }
                                                        if (i18 == i19) {
                                                            if (matcher.usePattern(osx.a).matches()) {
                                                                String group6 = matcher.group(1);
                                                                ogo.d(group6, "group(...)");
                                                                i18 = Integer.parseInt(group6);
                                                            } else {
                                                                i20 = i17;
                                                                i7 = i13;
                                                                i24 = -1;
                                                                q2 = okl.q(str5, q3 + 1, length2, false);
                                                                str7 = str6;
                                                                list7 = list6;
                                                                str6 = i15;
                                                                z3 = true;
                                                                int i27222 = i5;
                                                                i5 = i20;
                                                                size3 = i27222;
                                                                i25 = str6;
                                                            }
                                                        }
                                                        q2 = okl.q(str5, q3 + 1, length2, false);
                                                        str7 = str6;
                                                        list7 = list6;
                                                        str6 = i15;
                                                        z3 = true;
                                                        int i272222 = i5;
                                                        i5 = i20;
                                                        size3 = i272222;
                                                        i25 = str6;
                                                    } catch (IllegalArgumentException unused3) {
                                                        i6 = 2;
                                                        i23 = a2 + 1;
                                                        i = i6;
                                                        size3 = i5;
                                                        str7 = str6;
                                                        list7 = list6;
                                                        r3 = 0;
                                                        c2 = ';';
                                                        c3 = '=';
                                                        z3 = true;
                                                    }
                                                    i24 = i18;
                                                    i20 = i17;
                                                    i7 = i13;
                                                } catch (IllegalArgumentException unused4) {
                                                    i5 = size3;
                                                    str6 = str7;
                                                    i6 = 2;
                                                    i23 = a2 + 1;
                                                    i = i6;
                                                    size3 = i5;
                                                    str7 = str6;
                                                    list7 = list6;
                                                    r3 = 0;
                                                    c2 = ';';
                                                    c3 = '=';
                                                    z3 = true;
                                                }
                                            }
                                            list6 = list7;
                                            i10 = i5;
                                            i11 = i25;
                                            i5 = size3;
                                            str6 = str7;
                                            i12 = i24;
                                            if (i12 >= 70 && i12 < 100) {
                                                i12 += 1900;
                                            }
                                            if (i12 >= 0 && i12 < 70) {
                                                i12 += 2000;
                                            }
                                        } catch (IllegalArgumentException unused5) {
                                            list6 = list7;
                                        }
                                        if (i12 >= 1601) {
                                            if (i10 != -1) {
                                                if (i11 <= 0 || i11 >= 32) {
                                                    break loop1;
                                                } else if (i7 < 0 || i7 >= 24) {
                                                    break loop1;
                                                } else {
                                                    int i29 = i8;
                                                    if (i29 < 0 || i29 >= 60) {
                                                        break loop1;
                                                    }
                                                    int i30 = i9;
                                                    if (i30 < 0 || i30 >= 60) {
                                                        break loop1;
                                                    }
                                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(oty.d);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, i12);
                                                    i6 = 2;
                                                    try {
                                                        gregorianCalendar.set(2, i10 - 1);
                                                        gregorianCalendar.set(5, i11);
                                                        gregorianCalendar.set(11, i7);
                                                        gregorianCalendar.set(12, i29);
                                                        gregorianCalendar.set(13, i30);
                                                        gregorianCalendar.set(14, 0);
                                                        j3 = gregorianCalendar.getTimeInMillis();
                                                        z6 = true;
                                                    } catch (NumberFormatException | IllegalArgumentException unused6) {
                                                    }
                                                    i23 = a2 + 1;
                                                    i = i6;
                                                    size3 = i5;
                                                    str7 = str6;
                                                    list7 = list6;
                                                    r3 = 0;
                                                    c2 = ';';
                                                    c3 = '=';
                                                    z3 = true;
                                                }
                                            } else {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                    } else {
                                        list6 = list7;
                                        i5 = size3;
                                        str6 = str7;
                                        i6 = 2;
                                        if (ogy.A(m3, "max-age")) {
                                            try {
                                                parseLong = Long.parseLong(str5);
                                            } catch (NumberFormatException e) {
                                                if (new oir("-?\\d+").a(str5)) {
                                                    if (!ogy.Q(str5, "-")) {
                                                        j2 = Long.MAX_VALUE;
                                                    }
                                                } else {
                                                    throw e;
                                                }
                                            }
                                            if (parseLong > 0) {
                                                j2 = parseLong;
                                                z6 = true;
                                                i23 = a2 + 1;
                                                i = i6;
                                                size3 = i5;
                                                str7 = str6;
                                                list7 = list6;
                                                r3 = 0;
                                                c2 = ';';
                                                c3 = '=';
                                                z3 = true;
                                            }
                                            j2 = Long.MIN_VALUE;
                                            z6 = true;
                                            i23 = a2 + 1;
                                            i = i6;
                                            size3 = i5;
                                            str7 = str6;
                                            list7 = list6;
                                            r3 = 0;
                                            c2 = ';';
                                            c3 = '=';
                                            z3 = true;
                                        } else {
                                            if (ogy.A(m3, "domain")) {
                                                if (!ogy.z(str5, ".")) {
                                                    String J = nxl.J(ogy.q(str5, "."));
                                                    if (J != null) {
                                                        str8 = J;
                                                        z7 = false;
                                                    } else {
                                                        throw new IllegalArgumentException();
                                                    }
                                                } else {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                            } else if (ogy.A(m3, "path")) {
                                                str9 = str5;
                                            } else if (ogy.A(m3, "secure")) {
                                                z4 = true;
                                            } else if (ogy.A(m3, "httponly")) {
                                                z5 = true;
                                            }
                                            i23 = a2 + 1;
                                            i = i6;
                                            size3 = i5;
                                            str7 = str6;
                                            list7 = list6;
                                            r3 = 0;
                                            c2 = ';';
                                            c3 = '=';
                                            z3 = true;
                                        }
                                    }
                                } else {
                                    list3 = list7;
                                    i2 = size3;
                                    if (j2 == Long.MIN_VALUE) {
                                        otjVar2 = otjVar;
                                        j = Long.MIN_VALUE;
                                    } else if (j2 != -1) {
                                        if (j2 <= 9223372036854775L) {
                                            j4 = j2 * 1000;
                                        }
                                        long j5 = currentTimeMillis + j4;
                                        if (j5 >= currentTimeMillis && j5 <= 253402300799999L) {
                                            otjVar2 = otjVar;
                                            j = j5;
                                        } else {
                                            otjVar2 = otjVar;
                                            j = 253402300799999L;
                                        }
                                    } else {
                                        otjVar2 = otjVar;
                                        j = j3;
                                    }
                                    String str10 = otjVar2.c;
                                    String str11 = str8;
                                    if (str11 == null) {
                                        str11 = str10;
                                    } else if (!ogo.i(str10, str11)) {
                                        if (ogy.z(str10, str11)) {
                                            if (str10.charAt((str10.length() - str11.length()) - 1) == '.') {
                                            }
                                        }
                                        osxVar = null;
                                        z = false;
                                    }
                                    if (str10.length() != str11.length()) {
                                        oxl oxlVar = oxl.c;
                                        String unicode = IDN.toUnicode(str11);
                                        ogo.b(unicode);
                                        List a4 = oxlVar.a(unicode);
                                        if (!oxlVar.d.get() && oxlVar.d.compareAndSet(false, true)) {
                                            oxlVar.b();
                                        } else {
                                            try {
                                                oxlVar.e.await();
                                            } catch (InterruptedException unused7) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                        if (oxlVar.f != null) {
                                            int size4 = a4.size();
                                            byte[][] bArr = new byte[size4];
                                            for (int i31 = 0; i31 < size4; i31++) {
                                                Charset charset = StandardCharsets.UTF_8;
                                                ogo.d(charset, "UTF_8");
                                                byte[] bytes = ((String) a4.get(i31)).getBytes(charset);
                                                ogo.d(bytes, "getBytes(...)");
                                                bArr[i31] = bytes;
                                            }
                                            int i32 = 0;
                                            while (true) {
                                                if (i32 < size4) {
                                                    byte[] bArr2 = oxlVar.f;
                                                    if (bArr2 == null) {
                                                        ogo.h("publicSuffixListBytes");
                                                        bArr2 = null;
                                                    }
                                                    str2 = nxl.x(bArr2, bArr, i32);
                                                    if (str2 != null) {
                                                        i3 = 1;
                                                        break;
                                                    }
                                                    i32++;
                                                } else {
                                                    i3 = 1;
                                                    str2 = null;
                                                    break;
                                                }
                                            }
                                            if (size4 > i3) {
                                                byte[][] bArr3 = (byte[][]) bArr.clone();
                                                int length3 = bArr3.length - 1;
                                                for (int i33 = 0; i33 < length3; i33++) {
                                                    bArr3[i33] = oxl.a;
                                                    byte[] bArr4 = oxlVar.f;
                                                    if (bArr4 == null) {
                                                        ogo.h("publicSuffixListBytes");
                                                        bArr4 = null;
                                                    }
                                                    str3 = nxl.x(bArr4, bArr3, i33);
                                                    if (str3 != null) {
                                                        break;
                                                    }
                                                }
                                            }
                                            str3 = null;
                                            if (str3 != null) {
                                                int i34 = size4 - 1;
                                                for (int i35 = 0; i35 < i34; i35++) {
                                                    byte[] bArr5 = oxlVar.g;
                                                    if (bArr5 == null) {
                                                        ogo.h("publicSuffixExceptionListBytes");
                                                        bArr5 = null;
                                                    }
                                                    str4 = nxl.x(bArr5, bArr, i35);
                                                    if (str4 != null) {
                                                        break;
                                                    }
                                                }
                                            }
                                            str4 = null;
                                            if (str4 != null) {
                                                list5 = ogy.N("!".concat(str4), new char[]{'.'});
                                            } else if (str2 == null && str3 == null) {
                                                list5 = oxl.b;
                                            } else {
                                                if (str2 != null) {
                                                    c = 0;
                                                    list4 = ogy.N(str2, new char[]{'.'});
                                                } else {
                                                    c = 0;
                                                }
                                                list4 = odc.a;
                                                if (str3 != null) {
                                                    char[] cArr = new char[1];
                                                    cArr[c] = '.';
                                                    list5 = ogy.N(str3, cArr);
                                                }
                                                list5 = odc.a;
                                                if (list4.size() > list5.size()) {
                                                    list5 = list4;
                                                }
                                            }
                                            if (a4.size() == list5.size()) {
                                                i4 = 0;
                                                if (((String) list5.get(0)).charAt(0) != '!') {
                                                    q = null;
                                                }
                                            } else {
                                                i4 = 0;
                                            }
                                            if (((String) list5.get(i4)).charAt(i4) == '!') {
                                                size = a4.size();
                                                size2 = list5.size();
                                            } else {
                                                size = a4.size();
                                                size2 = list5.size() + 1;
                                            }
                                            int i36 = size - size2;
                                            oib ay = obr.ay(oxlVar.a(str11));
                                            if (i36 >= 0) {
                                                if (i36 != 0) {
                                                    ay = new ohv(ay, i36);
                                                }
                                                q = ogo.q(ay, ".");
                                            } else {
                                                throw new IllegalArgumentException(a.ar(i36, "Requested element count ", " is less than zero."));
                                            }
                                        } else {
                                            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
                                        }
                                    }
                                    String str12 = "/";
                                    String str13 = str9;
                                    if (str13 != null && ogy.Q(str13, "/")) {
                                        str = str13;
                                        z = false;
                                    } else {
                                        String b = otjVar.b();
                                        z = false;
                                        int G = ogy.G(b, '/', 0, 6);
                                        if (G != 0) {
                                            str12 = b.substring(0, G);
                                            ogo.d(str12, "substring(...)");
                                        }
                                        str = str12;
                                    }
                                    osxVar = new osx(m, m2, j, str11, str, z4, z5, z6, z7);
                                }
                            }
                        }
                    }
                }
                list3 = list7;
                z = z2 ? 1 : 0;
                i2 = size3;
                osxVar = null;
                if (osxVar != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(osxVar);
                }
                i22++;
                z2 = z;
                size3 = i2;
                list7 = list3;
                i = 2;
            }
            if (arrayList2 != null) {
                list2 = DesugarCollections.unmodifiableList(arrayList2);
                ogo.b(list2);
            } else {
                list2 = odc.a;
            }
            if (!list2.isEmpty()) {
                ogo.e(list2, "cookies");
            }
        }
    }

    public static final boolean b(ots otsVar) {
        if (ogo.i(otsVar.a.b, "HEAD")) {
            return false;
        }
        int i = otsVar.d;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && oty.i(otsVar) == -1 && !ogy.A("chunked", ots.a(otsVar, "Transfer-Encoding"))) {
            return false;
        }
        return true;
    }
}
