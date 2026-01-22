package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bay  reason: default package */
/* loaded from: classes.dex */
public final class bay implements bbc, bak {
    public final bbh a;
    public bde b;
    private final azw c;

    public bay(azw azwVar, bdl bdlVar, bdd bddVar) {
        this.c = azwVar;
        bbh a = bddVar.a.a();
        this.a = a;
        bdlVar.i(a);
        a.h(this);
    }

    public static int a(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // defpackage.bbc
    public final void d() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.bak
    public final String g() {
        throw null;
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
    }
}
