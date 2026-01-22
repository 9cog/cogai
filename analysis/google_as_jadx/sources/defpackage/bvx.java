package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: bvx  reason: default package */
/* loaded from: classes.dex */
public final class bvx {
    public static final Pattern a = a(bvo.a);
    public final gaw b;
    public final long c;
    public final Pattern d;
    public final osh e;
    private final bop f;
    private final lhz g;

    public bvx() {
        throw null;
    }

    public static Pattern a(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append("|");
            }
            sb.append("\\A");
            sb.append(str);
            sb.append("\\z");
        }
        return Pattern.compile(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bvx) {
            bvx bvxVar = (bvx) obj;
            if (this.b.equals(bvxVar.b) && this.c == bvxVar.c && this.e.equals(bvxVar.e) && this.f.equals(bvxVar.f) && this.d.equals(bvxVar.d) && this.g.equals(bvxVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        int hashCode = ((((((this.b.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        lhz lhzVar = this.g;
        Pattern pattern = this.d;
        bop bopVar = this.f;
        osh oshVar = this.e;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(oshVar);
        String valueOf3 = String.valueOf(bopVar);
        String valueOf4 = String.valueOf(pattern);
        String valueOf5 = String.valueOf(lhzVar);
        return "UnpackedScreenModel{screenModel=" + valueOf + ", cacheTtlMs=" + this.c + ", scenariosMatcher=" + valueOf2 + ", ranker=" + valueOf3 + ", ignoredPackages=" + valueOf4 + ", supportedLocales=" + valueOf5 + "}";
    }

    public bvx(gaw gawVar, long j, osh oshVar, bop bopVar, Pattern pattern, lhz lhzVar) {
        this.b = gawVar;
        this.c = j;
        this.e = oshVar;
        this.f = bopVar;
        this.d = pattern;
        this.g = lhzVar;
    }
}
