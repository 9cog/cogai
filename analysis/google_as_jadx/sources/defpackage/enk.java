package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: enk  reason: default package */
/* loaded from: classes.dex */
public final class enk extends wr {
    public static final lph a = fly.a;
    public final okn b;
    public final oft c;

    public enk(okn oknVar, oft oftVar) {
        this.b = oknVar;
        this.c = oftVar;
    }

    @Override // defpackage.wr
    public final Set e(String str, Set set) {
        Object v;
        ogo.e(str, "key");
        v = ogo.v(oep.a, new enf(str, this, set, (oei) null, 0));
        return (Set) v;
    }

    @Override // defpackage.wr
    public final void f(String str, int i) {
        ogo.e(str, "key");
        ogo.v(oep.a, new enj(str, i, this, (oei) null, 0));
    }

    @Override // defpackage.wr
    public final void g(String str, Set set) {
        ogo.e(str, "key");
        ogo.v(oep.a, new enf(str, set, this, (oei) null, 3));
    }
}
