package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: one  reason: default package */
/* loaded from: classes.dex */
public class one extends oje implements ond {
    public final ond b;

    public one(oeo oeoVar, ond ondVar) {
        super(oeoVar, true);
        this.b = ondVar;
    }

    @Override // defpackage.olt
    public final void H(Throwable th) {
        ond ondVar = this.b;
        CancellationException D = D(th, null);
        ondVar.s(D);
        L(D);
    }

    @Override // defpackage.onp
    public final Object c(oei oeiVar) {
        throw null;
    }

    @Override // defpackage.onp
    public final Object d(oei oeiVar) {
        throw null;
    }

    @Override // defpackage.onq
    public final Object f(Object obj, oei oeiVar) {
        throw null;
    }

    @Override // defpackage.onp
    public final Object g() {
        throw null;
    }

    @Override // defpackage.onq
    public final Object h(Object obj) {
        return this.b.h(obj);
    }

    @Override // defpackage.onq
    public final void m(oft oftVar) {
        throw null;
    }

    @Override // defpackage.onq
    public final boolean o(Throwable th) {
        return this.b.o(th);
    }

    @Override // defpackage.onq
    public final boolean r() {
        throw null;
    }

    @Override // defpackage.olt, defpackage.olm
    public final void s(CancellationException cancellationException) {
        if (u()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new oln(a(), null, this);
        }
        H(cancellationException);
    }

    @Override // defpackage.onp
    public final omv v() {
        throw null;
    }
}
