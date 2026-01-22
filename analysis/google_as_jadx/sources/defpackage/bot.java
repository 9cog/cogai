package defpackage;

import j$.util.Optional;
import java.io.PrintWriter;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: bot  reason: default package */
/* loaded from: classes.dex */
public final class bot implements bou {
    public static final lph a = flb.a;
    private final long b;
    private final long c;
    private final Optional d;
    private final lgq e;
    private final Optional f;
    private final lgq g;

    public bot() {
        throw null;
    }

    @Override // defpackage.bou
    public final void a(PrintWriter printWriter) {
        ogo.e(printWriter, "pw");
        String a2 = dys.a(this.b);
        Object d = ogy.d(this.d, "ac=N/A");
        Long valueOf = Long.valueOf(this.c);
        lgq lgqVar = this.g;
        ArrayList arrayList = new ArrayList(obr.aC(lgqVar));
        lnr listIterator = lgqVar.listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(Integer.valueOf(((bos) listIterator.next()).l));
        }
        printWriter.printf("  [%s] - %s, t=%dms, rc=%s, hl=%s", a2, d, valueOf, arrayList, ogy.d(this.f, "N/A"));
        lnr listIterator2 = this.e.listIterator();
        ogo.d(listIterator2, "iterator(...)");
        while (listIterator2.hasNext()) {
            printWriter.printf(", %s", (String) listIterator2.next());
        }
        printWriter.println();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bot) {
            bot botVar = (bot) obj;
            if (this.b == botVar.b && this.c == botVar.c && this.d.equals(botVar.d) && hie.T(this.e, botVar.e) && this.f.equals(botVar.f) && hie.T(this.g, botVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        long j2 = this.b;
        int hashCode = ((((((int) (j ^ (j >>> 32))) ^ ((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.g;
        Optional optional = this.f;
        lgq lgqVar2 = this.e;
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(lgqVar2);
        String valueOf3 = String.valueOf(optional);
        String valueOf4 = String.valueOf(lgqVar);
        return "LocalRequestInfo{requestTimestampMs=" + this.b + ", processingDurationMillis=" + this.c + ", autofillContext=" + valueOf + ", candidateProviderLog=" + valueOf2 + ", handlerLog=" + valueOf3 + ", resultCodes=" + valueOf4 + "}";
    }

    public bot(long j, long j2, Optional optional, lgq lgqVar, Optional optional2, lgq lgqVar2) {
        this.b = j;
        this.c = j2;
        this.d = optional;
        this.e = lgqVar;
        this.f = optional2;
        this.g = lgqVar2;
    }
}
