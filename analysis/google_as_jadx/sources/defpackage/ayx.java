package defpackage;
/* compiled from: PG */
/* renamed from: ayx  reason: default package */
/* loaded from: classes.dex */
public final class ayx {
    public static final String a = apt.a("ConstraintTrkngWrkr");

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bdx bdxVar, awp awpVar, oei oeiVar) {
        ayv ayvVar;
        int i;
        if (oeiVar instanceof ayv) {
            ayvVar = (ayv) oeiVar;
            int i2 = ayvVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ayvVar.b = i2 - Integer.MIN_VALUE;
                Object obj = ayvVar.a;
                oeq oeqVar = oeq.a;
                i = ayvVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ayu ayuVar = new ayu(new oos(bdxVar.f(awpVar), new ayw(awpVar, null)));
                    ayvVar.b = 1;
                    obj = ogy.al(ayuVar, ayvVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                return new Integer(((atx) obj).a);
            }
        }
        ayvVar = new ayv(oeiVar);
        Object obj2 = ayvVar.a;
        oeq oeqVar2 = oeq.a;
        i = ayvVar.b;
        if (i == 0) {
        }
        return new Integer(((atx) obj2).a);
    }
}
