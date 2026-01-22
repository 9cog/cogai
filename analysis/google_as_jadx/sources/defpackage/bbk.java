package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
/* compiled from: PG */
/* renamed from: bbk  reason: default package */
/* loaded from: classes.dex */
public final class bbk implements bbc {
    private final bbc a;
    private final bbh b;
    private final bbh c;
    private final bbh d;
    private final bbh e;
    private final bbh f;
    private boolean g = true;

    public bbk(bbc bbcVar, bdl bdlVar, osh oshVar) {
        this.a = bbcVar;
        bbh a = ((bci) oshVar.e).a();
        this.b = a;
        a.h(this);
        bdlVar.i(a);
        bbh a2 = ((bcj) oshVar.c).a();
        this.c = a2;
        a2.h(this);
        bdlVar.i(a2);
        bbh a3 = ((bcj) oshVar.a).a();
        this.d = a3;
        a3.h(this);
        bdlVar.i(a3);
        bbh a4 = ((bcj) oshVar.d).a();
        this.e = a4;
        a4.h(this);
        bdlVar.i(a4);
        bbh a5 = ((bcj) oshVar.b).a();
        this.f = a5;
        a5.h(this);
        bdlVar.i(a5);
    }

    public final void a(Paint paint) {
        if (!this.g) {
            return;
        }
        this.g = false;
        float floatValue = ((Float) this.e.e()).floatValue();
        double floatValue2 = ((Float) this.d.e()).floatValue() * 0.017453292519943295d;
        float sin = ((float) Math.sin(floatValue2)) * floatValue;
        float cos = ((float) Math.cos(floatValue2 + 3.141592653589793d)) * floatValue;
        int intValue = ((Integer) this.b.e()).intValue();
        paint.setShadowLayer(((Float) this.f.e()).floatValue(), sin, cos, Color.argb(Math.round(((Float) this.c.e()).floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
    }

    public final void b(bga bgaVar) {
        this.b.d = bgaVar;
    }

    public final void c(bga bgaVar) {
        this.d.d = bgaVar;
    }

    @Override // defpackage.bbc
    public final void d() {
        this.g = true;
        this.a.d();
    }

    public final void e(bga bgaVar) {
        this.e.d = bgaVar;
    }

    public final void f(bga bgaVar) {
        this.c.d = new bbj(bgaVar);
    }

    public final void g(bga bgaVar) {
        this.f.d = bgaVar;
    }
}
