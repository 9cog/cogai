package defpackage;

import android.content.Context;
import android.os.IInterface;
/* compiled from: PG */
/* renamed from: efs  reason: default package */
/* loaded from: classes.dex */
public final class efs implements aaq {
    public final aaz a;
    public final oft b;
    public final oft c;
    public final ojc g;
    private final ofi i;
    private final oiz j;
    private final okh k;
    public final efp d = new efp(this);
    public volatile ojc e = new ojc(null, ojd.a);
    public final ojt h = new ojt();
    public final oiz f = new oiz(false, ojd.a);

    public efs(ofi ofiVar, aaz aazVar, oft oftVar, oft oftVar2) {
        this.i = ofiVar;
        this.a = aazVar;
        this.b = oftVar;
        this.c = oftVar2;
        ojd ojdVar = ojd.a;
        this.g = new ojc(null, ojdVar);
        this.j = new oiz(false, ojdVar);
        oms omsVar = efh.a;
        this.k = ogy.U(efh.i.plus(new olo()));
    }

    @Override // defpackage.aaq
    public final void b() {
        this.h.O(this.i.a());
    }

    @Override // defpackage.aaq
    public final void c() {
        ojt ojtVar = (ojt) this.e.a;
        if (ojtVar != null) {
            if (true != ojtVar.t()) {
                ojtVar = null;
            }
            if (ojtVar != null) {
                ojtVar.s(null);
            }
        }
        if (this.f.b()) {
            ((Context) this.i.a()).unbindService(this.d);
        }
    }

    public final okn g(ohs ohsVar) {
        oiz oizVar;
        boolean b;
        Object obj;
        IInterface iInterface;
        Object obj2;
        ojt ojtVar;
        ogo.e(ohsVar, "property");
        do {
            oizVar = this.j;
            b = oizVar.b();
            if (!b) {
                okh okhVar = this.k;
                oms omsVar = efh.a;
                ogl.s(okhVar, efh.a, null, new efq(this, null), 2);
            }
        } while (!oizVar.a(b, true));
        try {
            this.h.O(this.i.a());
        } catch (NullPointerException unused) {
        }
        ojc ojcVar = this.g;
        do {
            obj = ojcVar.a;
            iInterface = (IInterface) obj;
            if (iInterface == null || !iInterface.asBinder().pingBinder()) {
                iInterface = null;
            }
        } while (!ojcVar.d(obj, iInterface));
        if (iInterface != null) {
            return ogy.ab(iInterface);
        }
        ojc ojcVar2 = this.e;
        do {
            obj2 = ojcVar2.a;
            ojtVar = (ojt) obj2;
            if (ojtVar == null || ((!ojtVar.t() && !ojtVar.bS()) || ojtVar.u())) {
                okh okhVar2 = this.k;
                ojt ojtVar2 = new ojt();
                ogl.s(okhVar2, null, null, new efr(this, ojtVar2, null), 3);
                ojtVar = ojtVar2;
            }
        } while (!ojcVar2.d(obj2, ojtVar));
        return ojtVar;
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void d() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void a(abc abcVar) {
    }
}
