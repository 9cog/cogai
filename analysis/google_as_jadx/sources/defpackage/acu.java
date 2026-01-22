package defpackage;

import java.util.List;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: acu  reason: default package */
/* loaded from: classes.dex */
public final class acu implements abm {
    public final acz a;
    public boolean b = false;
    public final jko c;

    public acu(acz aczVar, jko jkoVar) {
        this.a = aczVar;
        this.c = jkoVar;
    }

    @Override // defpackage.abm
    public final void a(Object obj) {
        if (acs.b(2)) {
            Objects.toString(this.a);
            acz.e(obj);
        }
        this.b = true;
        jko jkoVar = this.c;
        jkoVar.a.clear();
        jkoVar.a.addAll((List) obj);
        jkoVar.a.notifyDataSetChanged();
    }

    public final String toString() {
        return this.c.toString();
    }
}
