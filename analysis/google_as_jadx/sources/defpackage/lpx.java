package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lpx  reason: default package */
/* loaded from: classes.dex */
public final class lpx extends lqa {
    private final Map a;
    private final Map b;
    private final lpz c;
    private final lpy d;

    public lpx(lpw lpwVar) {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        hashMap.putAll(lpwVar.c);
        hashMap2.putAll(lpwVar.d);
        this.c = lpwVar.e;
        this.d = lpwVar.f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lqa
    public final void a(lot lotVar, Object obj, Object obj2) {
        lpz lpzVar = (lpz) this.a.get(lotVar);
        if (lpzVar != null) {
            lpzVar.a(lotVar, obj, obj2);
        } else {
            this.c.a(lotVar, obj, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lqa
    public final void b(lot lotVar, Iterator it, Object obj) {
        lpy lpyVar = (lpy) this.b.get(lotVar);
        if (lpyVar != null) {
            lpyVar.a(lotVar, it, obj);
        } else if (this.d != null && !this.a.containsKey(lotVar)) {
            this.d.a(lotVar, it, obj);
        } else {
            while (it.hasNext()) {
                a(lotVar, it.next(), obj);
            }
        }
    }
}
