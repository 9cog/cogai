package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ily  reason: default package */
/* loaded from: classes.dex */
public abstract class ily implements Comparable {
    private static final mjx a = mjx.e(':').h().d();
    public static final /* synthetic */ int c = 0;

    public static ily d(String str) {
        List c2 = a.c(str);
        if (c2.size() == 2) {
            return new ikq((String) c2.get(0), (String) c2.get(1));
        }
        throw new ils("Invalid input: ".concat(String.valueOf(str)));
    }

    public static final String g(String str, String str2) {
        return a.ap(str2, str, ":");
    }

    public abstract String a();

    public abstract String b();

    @Override // java.lang.Comparable
    /* renamed from: c */
    public final int compareTo(ily ilyVar) {
        int compareTo = b().compareTo(ilyVar.b());
        if (compareTo == 0) {
            return a().compareTo(ilyVar.a());
        }
        return compareTo;
    }

    public final String e() {
        return f(true);
    }

    public final String f(boolean z) {
        String a2;
        String b = b();
        if (ina.q(b)) {
            a2 = "redacted";
        } else {
            a2 = a();
        }
        if (z) {
            return g(b, a2);
        }
        return a2;
    }

    public String toString() {
        return g(b(), a());
    }
}
