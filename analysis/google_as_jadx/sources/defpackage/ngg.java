package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* compiled from: PG */
/* renamed from: ngg  reason: default package */
/* loaded from: classes.dex */
public final class ngg {
    public static final ngg a = new ngg(new ngd(1), ngd.a);
    private final ConcurrentMap b = new ConcurrentHashMap();

    public ngg(ngf... ngfVarArr) {
        for (ngf ngfVar : ngfVarArr) {
            this.b.put(ngfVar.b(), ngfVar);
        }
    }

    public static ngg a() {
        return new ngg(new ngf[0]);
    }
}
