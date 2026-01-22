package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lqd  reason: default package */
/* loaded from: classes.dex */
public final class lqd {
    private static final lpz a = new lqb();
    private static final lpy b = new lqc();

    public static lqa a(Set set) {
        lpw lpwVar = new lpw(a);
        lpwVar.f = b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lot lotVar = (lot) it.next();
            lre.m(lotVar, "key");
            if (lotVar.b) {
                lpy lpyVar = lpw.b;
                lre.m(lotVar, "key");
                lre.j(lotVar.b, "key must be repeating");
                lpwVar.c.remove(lotVar);
                lpwVar.d.put(lotVar, lpyVar);
            } else {
                lpz lpzVar = lpw.a;
                lre.m(lotVar, "key");
                lpwVar.d.remove(lotVar);
                lpwVar.c.put(lotVar, lpzVar);
            }
        }
        return new lpx(lpwVar);
    }
}
