package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: agc  reason: default package */
/* loaded from: classes.dex */
public final class agc {
    public final agp a;
    public final aht b;
    public final Map c;
    public final ReentrantLock d;
    public final ofi e;
    public final ofi f;
    public final Object g;
    public ws h;
    private final Map i;
    private final Map j;
    private final String[] k;

    public agc(agp agpVar, Map map, Map map2, String... strArr) {
        this.a = agpVar;
        this.i = map;
        this.j = map2;
        this.k = strArr;
        aht ahtVar = new aht(agpVar, map, map2, strArr, new afz(this));
        this.b = ahtVar;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new aga(0);
        this.f = new aga(1);
        ogo.d(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.g = new Object();
        ahtVar.e = new afy(this);
    }

    public final Object a(oei oeiVar) {
        Object e;
        if ((!this.a.t() || this.a.v()) && (e = this.b.e(oeiVar)) == oeq.a) {
            return e;
        }
        return ocn.a;
    }

    public final void b() {
        this.b.f(this.e, this.f);
    }
}
