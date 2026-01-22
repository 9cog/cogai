package defpackage;

import java.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmz  reason: default package */
/* loaded from: classes.dex */
public final class lmz extends lih {
    final Object b;
    final Object c;
    final Object d;

    public lmz(Object obj, Object obj2, Object obj3) {
        hgz.at(obj);
        this.b = obj;
        hgz.at(obj2);
        this.c = obj2;
        hgz.at(obj3);
        this.d = obj3;
    }

    @Override // defpackage.ldu
    public final /* bridge */ /* synthetic */ Collection b() {
        return new lmy(this.d);
    }

    @Override // defpackage.ldu
    public final /* bridge */ /* synthetic */ Set e() {
        return new lmy(t(this.b, this.c, this.d));
    }

    @Override // defpackage.lnl
    public final int i() {
        return 1;
    }

    @Override // defpackage.lih
    public final lgy j() {
        return lgy.j(this.c, lgy.j(this.b, this.d));
    }

    @Override // defpackage.lih, defpackage.lnl
    /* renamed from: k */
    public final lgy n() {
        return lgy.j(this.b, lgy.j(this.c, this.d));
    }

    @Override // defpackage.lih
    Object writeReplace() {
        return lig.a(this, new int[]{0}, new int[]{0});
    }
}
