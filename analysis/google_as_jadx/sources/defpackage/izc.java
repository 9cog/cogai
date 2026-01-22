package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: izc  reason: default package */
/* loaded from: classes.dex */
public final class izc {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public izc(hzv hzvVar, hzw hzwVar, iet ietVar, Executor executor) {
        this.b = hzvVar;
        this.c = hzwVar;
        this.d = ietVar;
        this.a = executor;
    }

    public static izc j(Executor executor) {
        return new izc(executor, new igg());
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ohn, java.lang.Object] */
    public final izd a() {
        return new izd((String) this.a, this.c, this.d, this.b);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    public final String b() {
        Collection values = this.d.values();
        int i = ina.a;
        return ina.h(values, new kza() { // from class: imy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                int i2 = ina.a;
                if (obj == null) {
                    return "";
                }
                return obj.toString();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final List c(imh imhVar) {
        ArrayList arrayList = new ArrayList();
        for (ity ityVar : this.d.values()) {
            if (ityVar.b.equals(imhVar)) {
                arrayList.add(ityVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void d(ivo ivoVar) {
        imh imhVar = ivoVar.e;
        if (c(imhVar).isEmpty()) {
            ivoVar.f.run();
            this.b.remove(imhVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final boolean e(String str) {
        return this.d.containsKey(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man f(final String str, final man manVar) {
        int i = iey.a;
        return ((ggp) this.c).p(new lzb() { // from class: igf
            /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, igh] */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Map, java.lang.Object] */
            @Override // defpackage.lzb
            public final man a() {
                String str2 = str;
                izc izcVar = izc.this;
                man manVar2 = manVar;
                try {
                    izcVar.b.a(str2, izcVar.d.size() + 1);
                    izcVar.d.put(str2, manVar2);
                    return mai.a;
                } catch (Exception e) {
                    iey.g(e, "%s: Failed to add download future (%s) to map", "DownloadFutureMap", str2);
                    return mgb.H(e);
                }
            }
        }, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man g(String str) {
        int i = iey.a;
        return ((ggp) this.c).o(new igd(this, str, 1), this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man h(String str) {
        int i = iey.a;
        return ((ggp) this.c).o(new igd(this, str, 0), this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man i(final String str) {
        int i = iey.a;
        return ((ggp) this.c).p(new lzb() { // from class: ige
            /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, igh] */
            @Override // defpackage.lzb
            public final man a() {
                izc izcVar = izc.this;
                String str2 = str;
                try {
                    izcVar.d.remove(str2);
                    izcVar.b.b(str2, izcVar.d.size());
                    return mai.a;
                } catch (Exception e) {
                    iey.g(e, "%s: Failed to remove download future (%s) from map", "DownloadFutureMap", str2);
                    return mgb.H(e);
                }
            }
        }, this.a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection, java.lang.Object, java.lang.Iterable] */
    public final hie k(String str, ohn ohnVar, oft oftVar) {
        izc izcVar = new izc(str, ohnVar);
        oftVar.a(izcVar);
        izd a = izcVar.a();
        ?? r4 = this.d;
        if (!r4.isEmpty()) {
            for (izd izdVar : r4) {
                if (ogo.i(izdVar.a, a.a) && !ogo.i(izdVar, a)) {
                    String str2 = a.a;
                    throw new IllegalArgumentException("Duplicate inner type declared with name: " + str2 + " and different contents");
                }
            }
        }
        this.d.add(a);
        return new izs(a.a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final void l(String str, hie hieVar) {
        this.c.put(str, hieVar);
    }

    public izc(Executor executor, igh ighVar) {
        this.c = new ggp((byte[]) null, (byte[]) null);
        this.d = new HashMap();
        this.a = executor;
        this.b = ighVar;
    }

    public izc(ilm ilmVar) {
        this.c = new itz(this);
        this.d = new HashMap();
        this.b = new HashMap();
        this.a = ilmVar;
    }

    public izc(String str, ohn ohnVar) {
        this.a = str;
        this.b = ohnVar;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashSet();
    }
}
