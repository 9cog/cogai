package defpackage;

import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: act  reason: default package */
/* loaded from: classes.dex */
public final class act extends abl {
    public final int j = 54321;
    public final acz k;
    public acu l;
    private abc m;

    public act(acz aczVar) {
        this.k = aczVar;
        if (aczVar.j == null) {
            aczVar.j = this;
            aczVar.d = 54321;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.abk
    public final void e() {
        if (acs.b(2)) {
            toString();
        }
        acz aczVar = this.k;
        aczVar.f = true;
        aczVar.h = false;
        aczVar.g = false;
        acy acyVar = (acy) aczVar;
        List list = acyVar.c;
        if (list != null) {
            acyVar.b(list);
            return;
        }
        aczVar.d();
        acyVar.a = new acx(acyVar);
        acyVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.abk
    public final void f() {
        if (acs.b(2)) {
            toString();
        }
        acz aczVar = this.k;
        aczVar.f = false;
        aczVar.d();
    }

    @Override // defpackage.abk
    public final void g(abm abmVar) {
        super.g(abmVar);
        this.m = null;
        this.l = null;
    }

    public final void j() {
        abc abcVar = this.m;
        acu acuVar = this.l;
        if (abcVar != null && acuVar != null) {
            super.g(acuVar);
            d(abcVar, acuVar);
        }
    }

    public final void k() {
        if (acs.b(3)) {
            toString();
        }
        this.k.d();
        this.k.g = true;
        acu acuVar = this.l;
        if (acuVar != null) {
            g(acuVar);
            if (acuVar.b) {
                if (acs.b(2)) {
                    Objects.toString(acuVar.a);
                }
                jko jkoVar = acuVar.c;
                jkoVar.a.clear();
                jkoVar.a.notifyDataSetChanged();
            }
        }
        acz aczVar = this.k;
        act actVar = aczVar.j;
        if (actVar != null) {
            if (actVar == this) {
                aczVar.j = null;
                aczVar.h = true;
                aczVar.f = false;
                aczVar.g = false;
                aczVar.i = false;
                return;
            }
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        throw new IllegalStateException("No listener register");
    }

    public final void l(abc abcVar, jko jkoVar) {
        acu acuVar = new acu(this.k, jkoVar);
        d(abcVar, acuVar);
        abm abmVar = this.l;
        if (abmVar != null) {
            g(abmVar);
        }
        this.m = abcVar;
        this.l = acuVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.j);
        sb.append(" : ");
        sb.append(this.k.getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this.k)));
        sb.append("}}");
        return sb.toString();
    }
}
