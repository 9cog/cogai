package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bum  reason: default package */
/* loaded from: classes.dex */
public final class bum implements jad, bod {
    public static final lph a = flb.a;
    public final bod b;
    public final okh c;
    public final obx d;
    public final obx e;
    public olm f;
    public olm g;
    private final maq h;
    private final Set i;
    private final obx j;
    private final obx k;

    public bum(iys iysVar, jay jayVar, bod bodVar, okh okhVar, maq maqVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "policy");
        ogo.e(bodVar, "observer");
        ogo.e(okhVar, "scope");
        this.b = bodVar;
        this.c = okhVar;
        this.h = maqVar;
        this.i = obr.aW(new Class[]{jbq.class, jbv.class, jby.class, jcd.class});
        this.j = new ocf(new buk(iysVar, this, jayVar, 2));
        this.d = new ocf(new buk(iysVar, this, jayVar, 3));
        this.k = new ocf(new buk(iysVar, this, jayVar, 1));
        this.e = new ocf(new buk(iysVar, this, jayVar, 0));
    }

    @Override // defpackage.bod
    public final void a(jbo jboVar) {
        man a2;
        ogo.e(jboVar, "event");
        jbq jbqVar = (jbq) this.k.a();
        if (jbqVar != null && (a2 = jbqVar.a(this.c, jboVar)) != null) {
            lph lphVar = a;
            ogo.d(lphVar, "logger");
            doz.j(lphVar, a2, "ActivityResumeEvent", this.h);
        }
    }

    @Override // defpackage.bod
    public final void b(lgq lgqVar) {
        man a2;
        ogo.e(lgqVar, "entities");
        jby jbyVar = (jby) this.j.a();
        if (jbyVar != null && (a2 = jbyVar.a(this.c, lgqVar)) != null) {
            lph lphVar = a;
            ogo.d(lphVar, "logger");
            doz.j(lphVar, a2, "ObservedEntity", this.h);
        }
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.i;
    }
}
