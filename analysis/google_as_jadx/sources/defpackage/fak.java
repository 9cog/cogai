package defpackage;

import com.google.android.apps.miphone.aiai.echo.initializer.EchoInitializer;
/* compiled from: PG */
/* renamed from: fak  reason: default package */
/* loaded from: classes.dex */
public final class fak extends ofb implements ofx {
    final /* synthetic */ EchoInitializer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fak(EchoInitializer echoInitializer, oei oeiVar) {
        super(2, oeiVar);
        this.a = echoInitializer;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fak) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        this.a.a.b("reflection");
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fak(this.a, oeiVar);
    }
}
