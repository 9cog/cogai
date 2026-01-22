package h8;

import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.jvm.internal.l implements y7.l<String, String> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f9636e = new a();

        a() {
            super(1);
        }

        @Override // y7.l
        /* renamed from: a */
        public final String invoke(String line) {
            kotlin.jvm.internal.k.e(line, "line");
            return line;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.jvm.internal.l implements y7.l<String, String> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f9637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f9637e = str;
        }

        @Override // y7.l
        /* renamed from: a */
        public final String invoke(String line) {
            kotlin.jvm.internal.k.e(line, "line");
            return this.f9637e + line;
        }
    }

    private static final y7.l<String, String> b(String str) {
        return str.length() == 0 ? a.f9636e : new b(str);
    }

    private static final int c(String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (!h8.a.c(str.charAt(i10))) {
                break;
            } else {
                i10++;
            }
        }
        return i10 == -1 ? str.length() : i10;
    }

    public static final String d(String str, String newIndent) {
        String invoke;
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(newIndent, "newIndent");
        List<String> J = o.J(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : J) {
            if (!e.k((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p7.l.i(arrayList, 10));
        for (String str2 : arrayList) {
            arrayList2.add(Integer.valueOf(c(str2)));
        }
        Integer num = (Integer) p7.l.x(arrayList2);
        int i10 = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * J.size());
        y7.l<String, String> b10 = b(newIndent);
        int e10 = p7.l.e(J);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : J) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p7.l.h();
            }
            String str3 = (String) obj2;
            if ((i10 == 0 || i10 == e10) && e.k(str3)) {
                str3 = null;
            } else {
                String c02 = q.c0(str3, intValue);
                if (c02 != null && (invoke = b10.invoke(c02)) != null) {
                    str3 = invoke;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i11;
        }
        String sb = ((StringBuilder) p7.l.t(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        kotlin.jvm.internal.k.d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    public static String e(String str) {
        kotlin.jvm.internal.k.e(str, "<this>");
        return d(str, "");
    }
}
