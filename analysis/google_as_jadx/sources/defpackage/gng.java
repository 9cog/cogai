package defpackage;

import android.text.TextUtils;
import j$.util.DesugarArrays;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: gng  reason: default package */
/* loaded from: classes.dex */
public final class gng {
    public static final /* synthetic */ int a = 0;
    private static final Pattern b;
    private static final mjx c;

    static {
        lph lphVar = fmf.a;
        c = mjx.g("\\|");
        b = Pattern.compile("<(.*?)>");
        Pattern.compile("[<>]");
    }

    public static lgq a(String str) {
        Stream filter = DesugarArrays.stream(e(str, 1).split("#")).filter(new Predicate() { // from class: gnf
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = gng.a;
                if (!((String) obj).isEmpty()) {
                    return true;
                }
                return false;
            }
        });
        int i = lgq.d;
        return (lgq) filter.collect(led.a);
    }

    public static String b() {
        return String.format(Locale.US, "%s%s%s%s%s", "aiaitc", "|", "", "|", dor.ab("aiai-"));
    }

    public static String c(String str) {
        return e(str, 0);
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = b.matcher(str);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            sb.append(".");
            sb.append(matcher.group(1));
        }
        return sb.toString();
    }

    private static String e(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            List c2 = c.c(str);
            if (i < c2.size()) {
                return (String) c2.get(i);
            }
            return "";
        }
        return "";
    }
}
