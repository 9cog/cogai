package defpackage;

import android.app.Service;
import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bkb  reason: default package */
/* loaded from: classes.dex */
public final class bkb implements ndw {
    public final Service a;
    public neh b;
    public neh c;
    public neh d;
    public final bkc e;

    public bkb() {
        throw null;
    }

    public final Set a() {
        Optional of = Optional.of(this.e.j());
        int i = eor.a;
        return lhz.J(new eoq((iyi) of.orElse(null)), (eot) this.e.gY.a());
    }

    public bkb(bkc bkcVar, Service service) {
        this.e = bkcVar;
        this.a = service;
        this.b = bkm.b;
        this.c = new bkk(bkcVar, 0, 1);
        this.d = new bkk(bkcVar, 1, 1);
    }
}
