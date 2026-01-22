package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ldu  reason: default package */
/* loaded from: classes.dex */
public abstract class ldu implements lnl {
    public transient Collection a;
    private transient Set b;

    public Object a(Object obj, Object obj2) {
        Map map = (Map) hie.H(n(), obj);
        if (map == null) {
            return null;
        }
        return hie.H(map, obj2);
    }

    public Collection b() {
        throw null;
    }

    public abstract Iterator c();

    @Override // defpackage.lnl
    public Set d() {
        Set set = this.b;
        if (set == null) {
            Set e = e();
            this.b = e;
            return e;
        }
        return set;
    }

    public Set e() {
        return new ldt(this);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lnl)) {
            return false;
        }
        return d().equals(((lnl) obj).d());
    }

    public void f() {
        throw null;
    }

    public boolean g(Object obj) {
        return hie.M(n(), obj);
    }

    public final boolean h() {
        if (i() == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return n().toString();
    }
}
