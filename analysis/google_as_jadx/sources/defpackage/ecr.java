package defpackage;
/* compiled from: PG */
/* renamed from: ecr  reason: default package */
/* loaded from: classes.dex */
public final class ecr extends ecj {
    private final ecp b;
    private final ecy c;
    private final ecx d;
    private int e = -1;

    private ecr(ecp ecpVar, ecy ecyVar, ecx ecxVar) {
        this.b = ecpVar;
        this.c = ecyVar;
        this.d = ecxVar;
    }

    public static ecr g(String str, ecy ecyVar, ecx ecxVar, eco ecoVar) {
        final ecr ecrVar = new ecr(new ecp(ecyVar, str, ecxVar.b(), new csx(ecoVar)), ecyVar, ecxVar);
        ecyVar.f().e(new hel() { // from class: ecq
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                ecr.this.e();
            }
        });
        return ecrVar;
    }

    @Override // defpackage.ecj
    protected final synchronized Object b() {
        int intValue = ((Integer) this.c.f().d(-1)).intValue();
        if (this.c.d(intValue)) {
            edf a = this.d.a(intValue);
            this.e = a.b;
            return a.a;
        }
        this.b.e();
        ecp ecpVar = this.b;
        Object c = ecpVar.c();
        this.e = ecpVar.f();
        return c;
    }

    @Override // defpackage.ecw
    public final synchronized int f() {
        c();
        return this.e;
    }
}
