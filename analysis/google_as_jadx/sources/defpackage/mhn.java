package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: mhn  reason: default package */
/* loaded from: classes.dex */
public final class mhn {
    public static final /* synthetic */ int a = 0;
    private static final Pattern b = Pattern.compile("^[^|]*\\|([^|]*)\\|[^|]*$");

    public static lgq a(String str) {
        if (TextUtils.isEmpty(str)) {
            int i = lgq.d;
            return lmc.a;
        }
        Matcher matcher = b.matcher(str);
        if (!matcher.find()) {
            int i2 = lgq.d;
            return lmc.a;
        }
        return lgq.j(mjx.f(";").c(matcher.group(1)));
    }

    public static String b(int i, List list) {
        hgz.at(list);
        ArrayList arrayList = new ArrayList();
        lnr listIterator = ((lgq) list).listIterator();
        while (listIterator.hasNext()) {
            arrayList.add((String) ((kzi) listIterator.next()).a(new kza() { // from class: mhm
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    return ((nzl) obj).a;
                }
            }).c(""));
        }
        return String.format(Locale.US, "%s|%s|%d", "androidtc", new kze(";").c(arrayList), Integer.valueOf(i));
    }

    public static String c(Context context, String str, int i, int i2, List list) {
        hgz.at(str);
        hgz.at(list);
        return b(Arrays.hashCode(new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2), context.getPackageName()}), list);
    }
}
