package defpackage;

import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ayw  reason: default package */
/* loaded from: classes.dex */
public final class ayw extends ofb implements ofx {
    final /* synthetic */ awp a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayw(awp awpVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = awpVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ayw) c((wn) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        String str = ayx.a;
        apt.b();
        Objects.toString(this.a);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ayw(this.a, oeiVar);
    }
}
