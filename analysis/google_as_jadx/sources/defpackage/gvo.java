package defpackage;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: gvo  reason: default package */
/* loaded from: classes.dex */
public final class gvo {
    public static final ULocale a = new ULocale("no");

    public static ULocale a(String str) {
        if (TextUtils.equals(str, "zh")) {
            return ULocale.forLocale(new Locale("zh_Hans"));
        }
        if (TextUtils.equals(str, "tl")) {
            return ULocale.forLocale(new Locale("fil"));
        }
        if (TextUtils.equals(str, "nb")) {
            return a;
        }
        return ULocale.forLocale(new Locale(str));
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        return sb.toString();
    }

    public static String c(String str) {
        return b(a(str).getDisplayName());
    }

    public static boolean d(int i) {
        if (i == 1 || i == 5 || i == 6) {
            return true;
        }
        return false;
    }

    public static boolean e(int i) {
        if (i != 4 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    public static boolean f(int i) {
        if (i != 0 && i != 8) {
            return false;
        }
        return true;
    }

    public static boolean g(gsf gsfVar) {
        if (!TextUtils.equals(gsfVar.a, ULocale.ENGLISH.getName()) && !gsfVar.e) {
            return true;
        }
        return false;
    }
}
