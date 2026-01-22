package defpackage;
/* compiled from: PG */
/* renamed from: acj  reason: default package */
/* loaded from: classes.dex */
public final class acj {
    public static final acn a = new ncu();
    public final anm b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public acj(bdx bdxVar, acg acgVar) {
        this(bdxVar, acgVar, acm.a);
        ogo.e(bdxVar, "store");
    }

    public final ace a(Class cls) {
        ohn A = ogl.A(cls);
        String b = A.b();
        if (b != null) {
            return this.b.j(A, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public acj(bdx bdxVar, acg acgVar, aco acoVar) {
        ogo.e(bdxVar, "store");
        ogo.e(acgVar, "factory");
        ogo.e(acoVar, "defaultCreationExtras");
        this.b = new anm(bdxVar, acgVar, acoVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public acj(ack ackVar) {
        this(r0, r1, wr.h(ackVar));
        acg acgVar;
        bdx av = ackVar.av();
        if (ackVar instanceof aat) {
            acgVar = ((aat) ackVar).K();
        } else {
            acgVar = acq.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public acj(ack ackVar, acg acgVar) {
        this(ackVar.av(), acgVar, wr.h(ackVar));
        ogo.e(acgVar, "factory");
    }
}
