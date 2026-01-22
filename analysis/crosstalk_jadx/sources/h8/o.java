package h8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p7.a0;
import p7.v;
/* loaded from: classes.dex */
public class o extends n {

    /* loaded from: classes.dex */
    public static final class a extends kotlin.jvm.internal.l implements y7.p<CharSequence, Integer, o7.j<? extends Integer, ? extends Integer>> {

        /* renamed from: e */
        final /* synthetic */ List<String> f9638e;

        /* renamed from: f */
        final /* synthetic */ boolean f9639f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list, boolean z9) {
            super(2);
            this.f9638e = list;
            this.f9639f = z9;
        }

        public final o7.j<Integer, Integer> a(CharSequence $receiver, int i10) {
            kotlin.jvm.internal.k.e($receiver, "$this$$receiver");
            o7.j t9 = o.t($receiver, this.f9638e, i10, this.f9639f, false);
            if (t9 != null) {
                return o7.o.a(t9.c(), Integer.valueOf(((String) t9.d()).length()));
            }
            return null;
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ o7.j<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends kotlin.jvm.internal.l implements y7.l<e8.c, String> {

        /* renamed from: e */
        final /* synthetic */ CharSequence f9640e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence) {
            super(1);
            this.f9640e = charSequence;
        }

        @Override // y7.l
        /* renamed from: a */
        public final String invoke(e8.c it) {
            kotlin.jvm.internal.k.e(it, "it");
            return o.Q(this.f9640e, it);
        }
    }

    public static /* synthetic */ int A(CharSequence charSequence, char c10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return w(charSequence, c10, i10, z9);
    }

    public static /* synthetic */ int B(CharSequence charSequence, String str, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return x(charSequence, str, i10, z9);
    }

    public static final int C(CharSequence charSequence, char[] chars, int i10, boolean z9) {
        int a10;
        boolean z10;
        char p10;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            p10 = p7.j.p(chars);
            return ((String) charSequence).indexOf(p10, i10);
        }
        a10 = e8.f.a(i10, 0);
        a0 it = new e8.c(a10, v(charSequence)).iterator();
        while (it.hasNext()) {
            int nextInt = it.nextInt();
            char charAt = charSequence.charAt(nextInt);
            int length = chars.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    z10 = false;
                    continue;
                    break;
                } else if (h8.b.d(chars[i11], charAt, z9)) {
                    z10 = true;
                    continue;
                    break;
                } else {
                    i11++;
                }
            }
            if (z10) {
                return nextInt;
            }
        }
        return -1;
    }

    public static final int D(CharSequence charSequence, char c10, int i10, boolean z9) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? H(charSequence, new char[]{c10}, i10, z9) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int E(CharSequence charSequence, String string, int i10, boolean z9) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(string, "string");
        return (z9 || !(charSequence instanceof String)) ? y(charSequence, string, i10, 0, z9, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    public static /* synthetic */ int F(CharSequence charSequence, char c10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = v(charSequence);
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return D(charSequence, c10, i10, z9);
    }

    public static /* synthetic */ int G(CharSequence charSequence, String str, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = v(charSequence);
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return E(charSequence, str, i10, z9);
    }

    public static final int H(CharSequence charSequence, char[] chars, int i10, boolean z9) {
        int c10;
        char p10;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof String)) {
            p10 = p7.j.p(chars);
            return ((String) charSequence).lastIndexOf(p10, i10);
        }
        for (c10 = e8.f.c(i10, v(charSequence)); -1 < c10; c10--) {
            char charAt = charSequence.charAt(c10);
            int length = chars.length;
            boolean z10 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                } else if (h8.b.d(chars[i11], charAt, z9)) {
                    z10 = true;
                    break;
                } else {
                    i11++;
                }
            }
            if (z10) {
                return c10;
            }
        }
        return -1;
    }

    public static final g8.c<String> I(CharSequence charSequence) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        return P(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> J(CharSequence charSequence) {
        List<String> e10;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        e10 = g8.i.e(I(charSequence));
        return e10;
    }

    private static final g8.c<e8.c> K(CharSequence charSequence, String[] strArr, int i10, boolean z9, int i11) {
        List c10;
        N(i11);
        c10 = p7.i.c(strArr);
        return new c(charSequence, i10, i11, new a(c10, z9));
    }

    static /* synthetic */ g8.c L(CharSequence charSequence, String[] strArr, int i10, boolean z9, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return K(charSequence, strArr, i10, z9, i11);
    }

    public static final boolean M(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z9) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!h8.b.d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z9)) {
                return false;
            }
        }
        return true;
    }

    public static final void N(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final g8.c<String> O(CharSequence charSequence, String[] delimiters, boolean z9, int i10) {
        g8.c<String> d10;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(delimiters, "delimiters");
        d10 = g8.i.d(L(charSequence, delimiters, 0, z9, i10, 2, null), new b(charSequence));
        return d10;
    }

    public static /* synthetic */ g8.c P(CharSequence charSequence, String[] strArr, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return O(charSequence, strArr, z9, i10);
    }

    public static final String Q(CharSequence charSequence, e8.c range) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(range, "range");
        return charSequence.subSequence(range.x().intValue(), range.w().intValue() + 1).toString();
    }

    public static final String R(String str, char c10, String missingDelimiterValue) {
        int A;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(missingDelimiterValue, "missingDelimiterValue");
        A = A(str, c10, 0, false, 6, null);
        if (A == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(A + 1, str.length());
        kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String S(String str, String delimiter, String missingDelimiterValue) {
        int B;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(delimiter, "delimiter");
        kotlin.jvm.internal.k.e(missingDelimiterValue, "missingDelimiterValue");
        B = B(str, delimiter, 0, false, 6, null);
        if (B == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(B + delimiter.length(), str.length());
        kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String T(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return R(str, c10, str2);
    }

    public static /* synthetic */ String U(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return S(str, str2, str3);
    }

    public static String V(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(missingDelimiterValue, "missingDelimiterValue");
        int F = F(str, c10, 0, false, 6, null);
        if (F == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(F + 1, str.length());
        kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String W(String str, char c10, String str2, int i10, Object obj) {
        String V;
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        V = V(str, c10, str2);
        return V;
    }

    public static final String X(String str, char c10, String missingDelimiterValue) {
        int A;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(missingDelimiterValue, "missingDelimiterValue");
        A = A(str, c10, 0, false, 6, null);
        if (A == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(0, A);
        kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String Y(String str, String delimiter, String missingDelimiterValue) {
        int B;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(delimiter, "delimiter");
        kotlin.jvm.internal.k.e(missingDelimiterValue, "missingDelimiterValue");
        B = B(str, delimiter, 0, false, 6, null);
        if (B == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(0, B);
        kotlin.jvm.internal.k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String Z(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return X(str, c10, str2);
    }

    public static /* synthetic */ String a0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Y(str, str2, str3);
    }

    public static CharSequence b0(CharSequence charSequence) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z9 = false;
        while (i10 <= length) {
            boolean c10 = h8.a.c(charSequence.charAt(!z9 ? i10 : length));
            if (z9) {
                if (!c10) {
                    break;
                }
                length--;
            } else if (c10) {
                i10++;
            } else {
                z9 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final boolean r(CharSequence charSequence, CharSequence other, boolean z9) {
        int B;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(other, "other");
        if (other instanceof String) {
            B = B(charSequence, (String) other, 0, z9, 2, null);
            if (B >= 0) {
                return true;
            }
        } else if (z(charSequence, other, 0, charSequence.length(), z9, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean s(CharSequence charSequence, CharSequence charSequence2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return r(charSequence, charSequence2, z9);
    }

    public static final o7.j<Integer, String> t(CharSequence charSequence, Collection<String> collection, int i10, boolean z9, boolean z10) {
        int c10;
        e8.a f10;
        int g10;
        Object obj;
        String str;
        Object obj2;
        int a10;
        Object z11;
        if (!z9 && collection.size() == 1) {
            z11 = v.z(collection);
            String str2 = (String) z11;
            int B = !z10 ? B(charSequence, str2, i10, false, 4, null) : G(charSequence, str2, i10, false, 4, null);
            if (B < 0) {
                return null;
            }
            return o7.o.a(Integer.valueOf(B), str2);
        }
        if (z10) {
            c10 = e8.f.c(i10, v(charSequence));
            f10 = e8.f.f(c10, 0);
        } else {
            a10 = e8.f.a(i10, 0);
            f10 = new e8.c(a10, charSequence.length());
        }
        if (charSequence instanceof String) {
            g10 = f10.g();
            int m10 = f10.m();
            int o10 = f10.o();
            if ((o10 > 0 && g10 <= m10) || (o10 < 0 && m10 <= g10)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        String str3 = (String) obj2;
                        if (n.l(str3, 0, (String) charSequence, g10, str3.length(), z9)) {
                            break;
                        }
                    }
                    str = (String) obj2;
                    if (str == null) {
                        if (g10 == m10) {
                            break;
                        }
                        g10 += o10;
                    } else {
                        break;
                    }
                }
                return o7.o.a(Integer.valueOf(g10), str);
            }
            return null;
        }
        g10 = f10.g();
        int m11 = f10.m();
        int o11 = f10.o();
        if ((o11 > 0 && g10 <= m11) || (o11 < 0 && m11 <= g10)) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    String str4 = (String) obj;
                    if (M(str4, 0, charSequence, g10, str4.length(), z9)) {
                        break;
                    }
                }
                str = (String) obj;
                if (str == null) {
                    if (g10 == m11) {
                        break;
                    }
                    g10 += o11;
                } else {
                    break;
                }
            }
            return o7.o.a(Integer.valueOf(g10), str);
        }
        return null;
    }

    public static final e8.c u(CharSequence charSequence) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        return new e8.c(0, charSequence.length() - 1);
    }

    public static final int v(CharSequence charSequence) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int w(CharSequence charSequence, char c10, int i10, boolean z9) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        return (z9 || !(charSequence instanceof String)) ? C(charSequence, new char[]{c10}, i10, z9) : ((String) charSequence).indexOf(c10, i10);
    }

    public static final int x(CharSequence charSequence, String string, int i10, boolean z9) {
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        kotlin.jvm.internal.k.e(string, "string");
        return (z9 || !(charSequence instanceof String)) ? z(charSequence, string, i10, charSequence.length(), z9, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    private static final int y(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z9, boolean z10) {
        int c10;
        int a10;
        e8.a f10;
        int a11;
        int c11;
        if (z10) {
            c10 = e8.f.c(i10, v(charSequence));
            a10 = e8.f.a(i11, 0);
            f10 = e8.f.f(c10, a10);
        } else {
            a11 = e8.f.a(i10, 0);
            c11 = e8.f.c(i11, charSequence.length());
            f10 = new e8.c(a11, c11);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int g10 = f10.g();
            int m10 = f10.m();
            int o10 = f10.o();
            if ((o10 <= 0 || g10 > m10) && (o10 >= 0 || m10 > g10)) {
                return -1;
            }
            while (!n.l((String) charSequence2, 0, (String) charSequence, g10, charSequence2.length(), z9)) {
                if (g10 == m10) {
                    return -1;
                }
                g10 += o10;
            }
            return g10;
        }
        int g11 = f10.g();
        int m11 = f10.m();
        int o11 = f10.o();
        if ((o11 <= 0 || g11 > m11) && (o11 >= 0 || m11 > g11)) {
            return -1;
        }
        while (!M(charSequence2, 0, charSequence, g11, charSequence2.length(), z9)) {
            if (g11 == m11) {
                return -1;
            }
            g11 += o11;
        }
        return g11;
    }

    static /* synthetic */ int z(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z9, boolean z10, int i12, Object obj) {
        return y(charSequence, charSequence2, i10, i11, z9, (i12 & 16) != 0 ? false : z10);
    }
}
