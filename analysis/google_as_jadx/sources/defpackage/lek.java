package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lek  reason: default package */
/* loaded from: classes.dex */
final class lek extends ldl {
    final /* synthetic */ lem a;
    private final Object b;
    private int c;

    public lek(lem lemVar, int i) {
        this.a = lemVar;
        this.b = lemVar.e(i);
        this.c = i;
    }

    private final void a() {
        int i = this.c;
        if (i != -1 && i < this.a.size() && a.m(this.b, this.a.e(this.c))) {
            return;
        }
        this.c = this.a.d(this.b);
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getValue() {
        Map j = this.a.j();
        if (j != null) {
            return j.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return this.a.h(i);
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map j = this.a.j();
        if (j != null) {
            return j.put(this.b, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            this.a.put(this.b, obj);
            return null;
        }
        lem lemVar = this.a;
        Object h = lemVar.h(i);
        lemVar.n(this.c, obj);
        return h;
    }
}
