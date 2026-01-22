package j$.time.format;

import j$.time.LocalDate;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
/* loaded from: classes2.dex */
public final class v {
    private static final C0039a h = new Object();
    private static final HashMap i;
    private v a;
    private final v b;
    private final ArrayList c;
    private final boolean d;
    private int e;
    private char f;
    private int g;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.a, java.lang.Object] */
    static {
        HashMap hashMap = new HashMap();
        i = hashMap;
        hashMap.put('G', j$.time.temporal.a.ERA);
        hashMap.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        hashMap.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.o oVar = j$.time.temporal.h.a;
        hashMap.put('Q', oVar);
        hashMap.put('q', oVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        hashMap.put('M', aVar);
        hashMap.put('L', aVar);
        hashMap.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        hashMap.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        hashMap.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        hashMap.put('E', aVar2);
        hashMap.put('c', aVar2);
        hashMap.put('e', aVar2);
        hashMap.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        hashMap.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        hashMap.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        hashMap.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        hashMap.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        hashMap.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        hashMap.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        hashMap.put('S', aVar3);
        hashMap.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        hashMap.put('n', aVar3);
        hashMap.put('N', j$.time.temporal.a.NANO_OF_DAY);
        hashMap.put('g', j$.time.temporal.j.a);
    }

    public v() {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = null;
        this.d = false;
    }

    private int d(InterfaceC0044f interfaceC0044f) {
        Objects.requireNonNull(interfaceC0044f, "pp");
        v vVar = this.a;
        int i2 = vVar.e;
        if (i2 > 0) {
            if (interfaceC0044f != null) {
                interfaceC0044f = new l(interfaceC0044f, i2, vVar.f);
            }
            vVar.e = 0;
            vVar.f = (char) 0;
        }
        vVar.c.add(interfaceC0044f);
        v vVar2 = this.a;
        vVar2.g = -1;
        return vVar2.c.size() - 1;
    }

    private void m(j jVar) {
        j e;
        v vVar = this.a;
        int i2 = vVar.g;
        if (i2 >= 0) {
            j jVar2 = (j) vVar.c.get(i2);
            int i3 = jVar.b;
            int i4 = jVar.c;
            if (i3 == i4 && j.a(jVar) == G.NOT_NEGATIVE) {
                e = jVar2.f(i4);
                d(jVar.e());
                this.a.g = i2;
            } else {
                e = jVar2.e();
                this.a.g = d(jVar);
            }
            this.a.c.set(i2, e);
            return;
        }
        vVar.g = d(jVar);
    }

    private DateTimeFormatter z(Locale locale, F f, j$.time.chrono.t tVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.a.b != null) {
            r();
        }
        return new DateTimeFormatter(new C0043e(this.c, false), locale, D.a, f, tVar, null);
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d(dateTimeFormatter.g());
    }

    public final void b(j$.time.temporal.a aVar, int i2, int i3, boolean z) {
        if (i2 == i3 && !z) {
            m(new C0045g(aVar, i2, i3, z));
        } else {
            d(new C0045g(aVar, i2, i3, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.f, java.lang.Object] */
    public final void c() {
        d(new Object());
    }

    public final void e(char c) {
        d(new C0042d(c));
    }

    public final void f(String str) {
        Objects.requireNonNull(str, "literal");
        if (!str.isEmpty()) {
            if (str.length() == 1) {
                d(new C0042d(str.charAt(0)));
            } else {
                d(new C0047i(1, str));
            }
        }
    }

    public final void g(H h2) {
        Objects.requireNonNull(h2, "style");
        if (h2 != H.FULL && h2 != H.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        d(new C0047i(0, h2));
    }

    public final void h(String str, String str2) {
        d(new k(str, str2));
    }

    public final void i() {
        d(k.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0474 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(String str) {
        int i2;
        boolean z;
        int i3;
        int i4;
        Objects.requireNonNull(str, "pattern");
        int i5 = 0;
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
                int i6 = i5 + 1;
                while (i6 < str.length() && str.charAt(i6) == charAt) {
                    i6++;
                }
                int i7 = i6 - i5;
                if (charAt == 'p') {
                    if (i6 >= str.length() || (((charAt = str.charAt(i6)) < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z'))) {
                        i3 = i6;
                        i4 = i7;
                        i7 = 0;
                    } else {
                        i3 = i6 + 1;
                        while (i3 < str.length() && str.charAt(i3) == charAt) {
                            i3++;
                        }
                        i4 = i3 - i6;
                    }
                    if (i7 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: ".concat(str));
                    }
                    if (i7 >= 1) {
                        v vVar = this.a;
                        vVar.e = i7;
                        vVar.f = ' ';
                        vVar.g = -1;
                        i7 = i4;
                        i2 = i3;
                    } else {
                        throw new IllegalArgumentException("The pad width must be at least one but was " + i7);
                    }
                } else {
                    i2 = i6;
                }
                j$.time.temporal.o oVar = (j$.time.temporal.o) i.get(Character.valueOf(charAt));
                if (oVar != null) {
                    if (charAt != 'A') {
                        if (charAt != 'Q') {
                            if (charAt == 'S') {
                                b(j$.time.temporal.a.NANO_OF_SECOND, i7, i7, false);
                            } else if (charAt != 'a') {
                                if (charAt != 'k') {
                                    if (charAt != 'q') {
                                        if (charAt != 's') {
                                            if (charAt == 'u' || charAt == 'y') {
                                                if (i7 == 2) {
                                                    LocalDate localDate = p.h;
                                                    Objects.requireNonNull(oVar, "field");
                                                    Objects.requireNonNull(localDate, "baseDate");
                                                    m(new p(oVar, localDate));
                                                } else if (i7 < 4) {
                                                    p(oVar, i7, 19, G.NORMAL);
                                                } else {
                                                    p(oVar, i7, 19, G.EXCEEDS_PAD);
                                                }
                                            } else if (charAt == 'g') {
                                                p(oVar, i7, 19, G.NORMAL);
                                            } else if (charAt != 'h' && charAt != 'm') {
                                                if (charAt != 'n') {
                                                    switch (charAt) {
                                                        case 'D':
                                                            if (i7 == 1) {
                                                                n(oVar);
                                                                break;
                                                            } else if (i7 != 2 && i7 != 3) {
                                                                throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                                                            } else {
                                                                p(oVar, i7, 3, G.NOT_NEGATIVE);
                                                                break;
                                                            }
                                                        case 'E':
                                                            break;
                                                        case 'F':
                                                            if (i7 != 1) {
                                                                throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                                                            }
                                                            n(oVar);
                                                            break;
                                                        case 'G':
                                                            if (i7 != 1 && i7 != 2 && i7 != 3) {
                                                                if (i7 == 4) {
                                                                    l(oVar, H.FULL);
                                                                    break;
                                                                } else if (i7 != 5) {
                                                                    throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                                                                } else {
                                                                    l(oVar, H.NARROW);
                                                                    break;
                                                                }
                                                            } else {
                                                                l(oVar, H.SHORT);
                                                                break;
                                                            }
                                                        case 'H':
                                                            break;
                                                        default:
                                                            switch (charAt) {
                                                                case 'K':
                                                                    break;
                                                                case 'L':
                                                                    break;
                                                                case 'M':
                                                                    break;
                                                                case 'N':
                                                                    break;
                                                                default:
                                                                    switch (charAt) {
                                                                        case 'c':
                                                                            if (i7 == 1) {
                                                                                m(new s(charAt, i7, i7, i7, 0));
                                                                                break;
                                                                            } else if (i7 == 2) {
                                                                                throw new IllegalArgumentException("Invalid pattern \"cc\"");
                                                                            }
                                                                            break;
                                                                        case 'd':
                                                                            break;
                                                                        case 'e':
                                                                            break;
                                                                        default:
                                                                            if (i7 == 1) {
                                                                                n(oVar);
                                                                                break;
                                                                            } else {
                                                                                o(oVar, i7);
                                                                                break;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z = true;
                                    if (i7 != 1 || i7 == 2) {
                                        if (charAt != 'e') {
                                            m(new s(charAt, i7, i7, i7, 0));
                                        } else if (charAt == 'E') {
                                            l(oVar, H.SHORT);
                                        } else if (i7 == 1) {
                                            n(oVar);
                                        } else {
                                            o(oVar, 2);
                                        }
                                    } else if (i7 == 3) {
                                        l(oVar, z ? H.SHORT_STANDALONE : H.SHORT);
                                    } else if (i7 == 4) {
                                        l(oVar, z ? H.FULL_STANDALONE : H.FULL);
                                    } else if (i7 != 5) {
                                        throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                                    } else {
                                        l(oVar, z ? H.NARROW_STANDALONE : H.NARROW);
                                    }
                                }
                                if (i7 == 1) {
                                    n(oVar);
                                } else if (i7 != 2) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                                } else {
                                    o(oVar, i7);
                                }
                            } else if (i7 != 1) {
                                throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                            } else {
                                l(oVar, H.SHORT);
                            }
                        }
                        z = false;
                        if (i7 != 1) {
                        }
                        if (charAt != 'e') {
                        }
                    }
                    p(oVar, i7, 19, G.NOT_NEGATIVE);
                } else if (charAt == 'z') {
                    if (i7 > 4) {
                        throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                    } else if (i7 == 4) {
                        d(new u(H.FULL, false));
                    } else {
                        d(new u(H.SHORT, false));
                    }
                } else if (charAt == 'V') {
                    if (i7 == 2) {
                        d(new t(j$.time.temporal.k.l(), "ZoneId()"));
                    } else {
                        throw new IllegalArgumentException("Pattern letter count must be 2: " + charAt);
                    }
                } else if (charAt != 'v') {
                    String str2 = "+0000";
                    if (charAt == 'Z') {
                        if (i7 < 4) {
                            h("+HHMM", "+0000");
                        } else if (i7 == 4) {
                            g(H.FULL);
                        } else if (i7 != 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                        } else {
                            h("+HH:MM:ss", "Z");
                        }
                    } else if (charAt == 'O') {
                        if (i7 == 1) {
                            g(H.SHORT);
                        } else if (i7 == 4) {
                            g(H.FULL);
                        } else {
                            throw new IllegalArgumentException("Pattern letter count must be 1 or 4: " + charAt);
                        }
                    } else if (charAt == 'X') {
                        if (i7 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                        }
                        h(k.d[i7 + (i7 == 1 ? 0 : 1)], "Z");
                    } else if (charAt == 'x') {
                        if (i7 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                        }
                        if (i7 == 1) {
                            str2 = "+00";
                        } else if (i7 % 2 != 0) {
                            str2 = "+00:00";
                        }
                        h(k.d[i7 + (i7 == 1 ? 0 : 1)], str2);
                    } else if (charAt == 'W') {
                        if (i7 > 1) {
                            throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                        }
                        m(new s(charAt, i7, i7, i7, 0));
                    } else if (charAt == 'w') {
                        if (i7 > 2) {
                            throw new IllegalArgumentException("Too many pattern letters: " + charAt);
                        }
                        m(new s(charAt, i7, i7, 2, 0));
                    } else if (charAt != 'Y') {
                        throw new IllegalArgumentException("Unknown pattern letter: " + charAt);
                    } else if (i7 == 2) {
                        m(new s(charAt, i7, i7, 2, 0));
                    } else {
                        m(new s(charAt, i7, i7, 19, 0));
                    }
                } else if (i7 == 1) {
                    d(new u(H.SHORT, true));
                } else if (i7 == 4) {
                    d(new u(H.FULL, true));
                } else {
                    throw new IllegalArgumentException("Wrong number of  pattern letters: " + charAt);
                }
                i5 = (-1) + i2;
            } else if (charAt == '\'') {
                int i8 = i5 + 1;
                int i9 = i8;
                while (i9 < str.length()) {
                    if (str.charAt(i9) == '\'') {
                        int i10 = i9 + 1;
                        if (i10 < str.length() && str.charAt(i10) == '\'') {
                            i9 = i10;
                        }
                        if (i9 >= str.length()) {
                            String substring = str.substring(i8, i9);
                            if (!substring.isEmpty()) {
                                f(substring.replace("''", "'"));
                            } else {
                                e('\'');
                            }
                            i5 = i9;
                        } else {
                            throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                        }
                    }
                    i9++;
                }
                if (i9 >= str.length()) {
                }
            } else if (charAt == '[') {
                s();
            } else if (charAt == ']') {
                if (this.a.b != null) {
                    r();
                } else {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
            } else if (charAt == '{' || charAt == '}' || charAt == '#') {
                throw new IllegalArgumentException("Pattern includes reserved character: '" + charAt + "'");
            } else {
                e(charAt);
            }
            i5++;
        }
    }

    public final void k(j$.time.temporal.a aVar, HashMap hashMap) {
        Objects.requireNonNull(aVar, "field");
        Objects.requireNonNull(hashMap, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(hashMap);
        H h2 = H.FULL;
        d(new r(aVar, h2, new C0040b(new B(Collections.singletonMap(h2, linkedHashMap)))));
    }

    public final void l(j$.time.temporal.o oVar, H h2) {
        Objects.requireNonNull(oVar, "field");
        Objects.requireNonNull(h2, "textStyle");
        d(new r(oVar, h2, C.d()));
    }

    public final void n(j$.time.temporal.o oVar) {
        Objects.requireNonNull(oVar, "field");
        m(new j(oVar, 1, 19, G.NORMAL));
    }

    public final void o(j$.time.temporal.o oVar, int i2) {
        Objects.requireNonNull(oVar, "field");
        if (i2 >= 1 && i2 <= 19) {
            m(new j(oVar, i2, i2, G.NOT_NEGATIVE));
            return;
        }
        throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i2);
    }

    public final void p(j$.time.temporal.o oVar, int i2, int i3, G g) {
        if (i2 == i3 && g == G.NOT_NEGATIVE) {
            o(oVar, i3);
            return;
        }
        Objects.requireNonNull(oVar, "field");
        Objects.requireNonNull(g, "signStyle");
        if (i2 >= 1 && i2 <= 19) {
            if (i3 >= 1 && i3 <= 19) {
                if (i3 >= i2) {
                    m(new j(oVar, i2, i3, g));
                    return;
                }
                throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
            }
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i3);
        }
        throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i2);
    }

    public final void q() {
        d(new t(h, "ZoneRegionId()"));
    }

    public final void r() {
        v vVar = this.a;
        if (vVar.b != null) {
            if (vVar.c.size() > 0) {
                v vVar2 = this.a;
                C0043e c0043e = new C0043e(vVar2.c, vVar2.d);
                this.a = this.a.b;
                d(c0043e);
                return;
            }
            this.a = this.a.b;
            return;
        }
        throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
    }

    public final void s() {
        v vVar = this.a;
        vVar.g = -1;
        this.a = new v(vVar);
    }

    public final void t() {
        d(q.INSENSITIVE);
    }

    public final void u() {
        d(q.SENSITIVE);
    }

    public final void v() {
        d(q.LENIENT);
    }

    public final void w() {
        d(q.STRICT);
    }

    public final DateTimeFormatter x() {
        return z(Locale.getDefault(), F.SMART, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final DateTimeFormatter y(F f, j$.time.chrono.t tVar) {
        return z(Locale.getDefault(), f, tVar);
    }

    private v(v vVar) {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = vVar;
        this.d = true;
    }
}
