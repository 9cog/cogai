package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jjw  reason: default package */
/* loaded from: classes.dex */
public final class jjw {
    public final Object a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    private final Object f;

    public jjw(kp kpVar, ip ipVar, mv mvVar, kr krVar) {
        ki kiVar = new ki(this);
        this.f = kiVar;
        this.a = kpVar;
        this.c = ipVar;
        this.d = mvVar.b(this);
        this.e = krVar;
        this.b = kpVar.b();
        kpVar.u(kiVar);
    }

    private static boolean b(Map map, Map map2) {
        for (String str : ((lgy) map2).keySet()) {
            if (map.containsKey(str)) {
                Set set = (Set) map.get(str);
                Set set2 = (Set) map2.get(str);
                a.x(set, "set1");
                a.x(set2, "set2");
                if (!new lmt(set, set2).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.List, java.util.Collection] */
    public final synchronized kzi a(jjp jjpVar) {
        jjx jjxVar;
        jjv a;
        jjp jjpVar2;
        if (((LinkedList) this.f).size() + 1 > this.b && (jjpVar2 = (jjp) ((LinkedList) this.f).pollFirst()) != null) {
            Object obj = this.c;
            Collection collection = (Collection) ((ldj) obj).a.remove(jjpVar2);
            if (collection == null) {
                Collections.emptyList();
            } else {
                ?? a2 = ((ldj) obj).a();
                a2.addAll(collection);
                ((ldj) obj).b -= collection.size();
                collection.clear();
                DesugarCollections.unmodifiableList(a2);
            }
            this.d.remove(jjpVar2);
            if (jjpVar2.e() && this.e.containsKey(jjpVar2)) {
                man manVar = (man) this.e.get(jjpVar2);
                if (!manVar.isDone()) {
                    manVar.cancel(false);
                }
            }
        }
        lgy lgyVar = jjpVar.f;
        Object obj2 = this.f;
        ListIterator listIterator = ((LinkedList) obj2).listIterator(((LinkedList) obj2).size());
        kzi kziVar = kyi.a;
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            jjp jjpVar3 = (jjp) listIterator.previous();
            mxi mxiVar = ((bjj) jjpVar3.h.b).d;
            if (mxiVar == null) {
                mxiVar = mxi.a;
            }
            mqg mqgVar = mxiVar.c;
            if (mqgVar == null) {
                mqgVar = mqg.a;
            }
            mxi mxiVar2 = ((bjj) jjpVar.h.b).d;
            if (mxiVar2 == null) {
                mxiVar2 = mxi.a;
            }
            mqg mqgVar2 = mxiVar2.c;
            if (mqgVar2 == null) {
                mqgVar2 = mqg.a;
            }
            mrc.e(mqgVar);
            mrc.e(mqgVar2);
            int compare = Long.compare(mqgVar.b, mqgVar2.b);
            if (compare == 0) {
                compare = Integer.compare(mqgVar.c, mqgVar2.c);
            }
            if (compare <= 0) {
                listIterator.next();
                break;
            } else if (jjpVar3.d() && jjpVar3.c().contains(jjpVar.a()) && (lgyVar.isEmpty() || jjpVar3.f.isEmpty() || b(jjpVar3.f, lgyVar))) {
                if (!kziVar.e()) {
                    kziVar = kzi.h(jjpVar3);
                }
            }
        }
        listIterator.add(jjpVar);
        if (kziVar.e()) {
            listIterator.previous();
            ((ldo) this.c).q(jjpVar, ((jjp) kziVar.b()).b());
            jjxVar = new jjx(listIterator, 2, kziVar);
        } else {
            jjpVar.e();
            jjxVar = new jjx(listIterator, 1, kyi.a);
        }
        if (jjxVar.c - 1 != 0) {
            lgy lgyVar2 = jjpVar.f;
            jju jjuVar = new jju();
            int i = lgq.d;
            lgl lglVar = new lgl();
            while (jjxVar.a.hasNext()) {
                jjp jjpVar4 = (jjp) jjxVar.a.next();
                if (lgyVar2.isEmpty() || jjpVar4.f.isEmpty() || b(jjpVar4.f, lgyVar2)) {
                    lglVar.h(jjpVar4);
                    if (jjpVar4 == jjxVar.b.b()) {
                        break;
                    }
                }
            }
            jjuVar.b(lglVar.f());
            jjuVar.a = 7;
            return kzi.h(jjuVar.a());
        } else if (jjpVar.d()) {
            ListIterator listIterator2 = jjxVar.a;
            lgy lgyVar3 = jjpVar.f;
            lhz c = jjpVar.c();
            jjk b = jjpVar.b();
            jju jjuVar2 = new jju();
            int i2 = lgq.d;
            lgl lglVar2 = new lgl();
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (listIterator2.hasPrevious()) {
                    jjp jjpVar5 = (jjp) listIterator2.previous();
                    if (lgyVar3.isEmpty() || jjpVar5.f.isEmpty() || b(jjpVar5.f, lgyVar3)) {
                        arrayDeque.add(jjpVar5);
                        if (c.contains(jjpVar5.a())) {
                            if (this.d.contains(jjpVar5)) {
                                jjuVar2.a = 6;
                            } else if (((ldo) this.c).w(jjpVar5, b)) {
                                jjuVar2.a = 5;
                            } else {
                                ((ldo) this.c).q(jjpVar5, b);
                                jjuVar2.a = 2;
                            }
                            lglVar2.j(arrayDeque.descendingIterator());
                            jjuVar2.b(lglVar2.f());
                            a = jjuVar2.a();
                        }
                    }
                } else {
                    jjuVar2.b(lgq.j(this.f));
                    jjuVar2.a = 3;
                    a = jjuVar2.a();
                    break;
                }
            }
            return kzi.h(a);
        } else {
            return kyi.a;
        }
    }

    public jjw(kzi kziVar, int i) {
        this.f = new LinkedList();
        this.c = new ldv();
        this.d = new HashSet();
        this.a = new Object();
        this.e = new HashMap();
        this.b = 300;
        jjf jjfVar = (jjf) kziVar.c(jjf.a());
        this.b = i;
    }
}
