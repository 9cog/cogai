package h8;

import java.util.Collection;
import java.util.Iterator;
import p7.a0;
/* loaded from: classes.dex */
public class n extends m {
    public static final boolean h(String str, String suffix, boolean z9) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(suffix, "suffix");
        return !z9 ? str.endsWith(suffix) : l(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean i(String str, String str2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return h(str, str2, z9);
    }

    public static boolean j(String str, String str2, boolean z9) {
        return str == null ? str2 == null : !z9 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean k(CharSequence charSequence) {
        boolean z9;
        kotlin.jvm.internal.k.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            e8.c u9 = o.u(charSequence);
            if (!(u9 instanceof Collection) || !((Collection) u9).isEmpty()) {
                Iterator<Integer> it = u9.iterator();
                while (it.hasNext()) {
                    if (!a.c(charSequence.charAt(((a0) it).nextInt()))) {
                        z9 = false;
                        break;
                    }
                }
            }
            z9 = true;
            if (!z9) {
                return false;
            }
        }
        return true;
    }

    public static final boolean l(String str, int i10, String other, int i11, int i12, boolean z9) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(other, "other");
        return !z9 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z9, i10, other, i11, i12);
    }

    public static final String m(String str, String oldValue, String newValue, boolean z9) {
        int a10;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(oldValue, "oldValue");
        kotlin.jvm.internal.k.e(newValue, "newValue");
        int i10 = 0;
        int x9 = o.x(str, oldValue, 0, z9);
        if (x9 < 0) {
            return str;
        }
        int length = oldValue.length();
        a10 = e8.f.a(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i10, x9);
                sb.append(newValue);
                i10 = x9 + length;
                if (x9 >= str.length()) {
                    break;
                }
                x9 = o.x(str, oldValue, x9 + a10, z9);
            } while (x9 > 0);
            sb.append((CharSequence) str, i10, str.length());
            String sb2 = sb.toString();
            kotlin.jvm.internal.k.d(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String n(String str, String str2, String str3, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m(str, str2, str3, z9);
    }

    public static final boolean o(String str, String prefix, boolean z9) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(prefix, "prefix");
        return !z9 ? str.startsWith(prefix) : l(str, 0, prefix, 0, prefix.length(), z9);
    }

    public static /* synthetic */ boolean p(String str, String str2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return o(str, str2, z9);
    }
}
