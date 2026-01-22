package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lhp  reason: default package */
/* loaded from: classes.dex */
public class lhp extends ldw implements Serializable {
    private static final long serialVersionUID = 0;
    public final transient lgy map;
    final transient int size;

    public lhp(lgy lgyVar, int i) {
        this.map = lgyVar;
        this.size = i;
    }

    @Override // defpackage.llh
    public /* bridge */ /* synthetic */ Collection b(Object obj) {
        throw null;
    }

    public final lht c() {
        return (lht) super.r();
    }

    @Override // defpackage.llh
    public final int e() {
        throw null;
    }

    @Override // defpackage.ldo
    public final /* synthetic */ lln f() {
        return new lhm(this);
    }

    @Override // defpackage.ldo
    public final /* synthetic */ Collection g() {
        return new lhk(this);
    }

    @Override // defpackage.ldo
    public final /* synthetic */ Collection h() {
        return new lho(this);
    }

    @Override // defpackage.ldo
    public final /* bridge */ /* synthetic */ Iterator i() {
        throw null;
    }

    @Override // defpackage.ldo, defpackage.llh
    /* renamed from: k */
    public final lhz v() {
        return this.map.keySet();
    }

    @Override // defpackage.ldo
    public final Map l() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.ldo
    public final Set m() {
        throw new AssertionError("unreachable");
    }

    @Override // defpackage.llh
    @Deprecated
    public final void n() {
        throw null;
    }

    @Override // defpackage.llh
    public final boolean p(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // defpackage.ldo, defpackage.llh
    @Deprecated
    public final void q(Object obj, Object obj2) {
        throw null;
    }

    @Override // defpackage.ldo, defpackage.llh
    public final /* bridge */ /* synthetic */ lln r() {
        throw null;
    }

    @Override // defpackage.ldo, defpackage.llh
    public /* bridge */ /* synthetic */ Collection s() {
        throw null;
    }

    @Override // defpackage.ldo, defpackage.llh
    public final /* bridge */ /* synthetic */ Collection t() {
        return (lgh) super.t();
    }

    @Override // defpackage.ldo, defpackage.llh
    public /* synthetic */ Map u() {
        return this.map;
    }

    @Override // defpackage.ldo
    public final boolean x(Object obj) {
        if (obj != null && super.x(obj)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ldo, defpackage.llh
    @Deprecated
    public final boolean y(Object obj, Object obj2) {
        throw null;
    }

    @Override // defpackage.ldo, defpackage.llh
    @Deprecated
    public final void z(Object obj, Iterable iterable) {
        throw null;
    }
}
