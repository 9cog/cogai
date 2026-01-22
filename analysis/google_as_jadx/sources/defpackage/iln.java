package defpackage;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: iln  reason: default package */
/* loaded from: classes.dex */
public final class iln {
    public static final /* synthetic */ int a = 0;
    private static final kyt b = new kyr(new kyr(new kyr(new kym('a', 'z'), new kym('A', 'Z')), new kym('0', '9')), kyt.d("-_"));
    private static final Pattern c = Pattern.compile("^[\\-a-zA-Z0-9_]+$");
    private static final String d;
    private static final Pattern e;
    private static final Pattern f;

    static {
        String format = String.format(Locale.US, "(?:\\.(%s))??%s", "[\\-a-zA-Z0-9_]+", ".fetched");
        d = format;
        e = Pattern.compile(String.format(Locale.US, "^(%s)(?:(?:%s)|(?:%s))??$", "[\\-a-zA-Z0-9_]+", format, ".staged"));
        f = Pattern.compile(String.format(Locale.US, "^(%s)-([0-9]+)$", "[\\-a-zA-Z0-9_]+"));
    }

    public static ily a(ily ilyVar, String str) {
        String str2;
        if (str != null) {
            str2 = ".".concat(str);
        } else {
            str2 = "";
        }
        ikq ikqVar = (ikq) ilyVar;
        String str3 = ikqVar.b;
        String str4 = ikqVar.a;
        return new ikq(str4, str3 + str2 + ".fetched");
    }

    public static ily b(ily ilyVar) {
        ikq ikqVar = (ikq) ilyVar;
        return new ikq(ikqVar.a, ikqVar.b.concat(".staged"));
    }

    public static inc c(String str) {
        String str2;
        String group;
        String group2;
        Matcher matcher = e.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            Matcher matcher2 = f.matcher(str2);
            if (matcher2.find() && (group = matcher2.group(1)) != null && (group2 = matcher2.group(2)) != null) {
                try {
                    return inc.c(group, Integer.parseInt(group2));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public static String d(String str, int i) {
        return str + "-" + i;
    }

    public static void e(String str) {
        if (str.length() != 0) {
            if (str.length() <= 256) {
                if (b.f(str)) {
                    return;
                }
                String valueOf = String.valueOf(c);
                throw new IllegalArgumentException(str + " is not valid, expected: " + valueOf);
            }
            throw new IllegalArgumentException(a.am(str, "Name '", "' exceeds maximum length of 256"));
        }
        throw new IllegalArgumentException("Name should not be empty");
    }

    public static void f(String str) {
        if (str != null) {
            e(str);
        }
    }
}
