package defpackage;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
/* compiled from: PG */
/* renamed from: lje  reason: default package */
/* loaded from: classes.dex */
class lje extends lfs implements Serializable {
    private static final long serialVersionUID = 3;
    final ljr a;
    final ljr b;
    final kyz c;
    final int d;
    transient ConcurrentMap e;

    public lje(ljr ljrVar, ljr ljrVar2, kyz kyzVar, int i, ConcurrentMap concurrentMap) {
        this.a = ljrVar;
        this.b = ljrVar2;
        this.c = kyzVar;
        this.d = i;
        this.e = concurrentMap;
    }

    @Override // defpackage.lfs, defpackage.lft
    protected final /* synthetic */ Map a() {
        return this.e;
    }

    @Override // defpackage.lfs
    protected final ConcurrentMap b() {
        return this.e;
    }

    @Override // defpackage.lfv
    protected final /* synthetic */ Object i() {
        return this.e;
    }
}
