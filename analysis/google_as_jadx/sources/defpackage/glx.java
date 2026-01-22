package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: glx  reason: default package */
/* loaded from: classes.dex */
public final class glx extends ace {
    public final mar b;
    public final oan e;
    public final lph a = fmb.a;
    public Optional c = Optional.empty();
    public Optional d = Optional.empty();

    public glx(oan oanVar, mar marVar) {
        this.e = oanVar;
        this.b = marVar;
    }

    public static boolean e(gkk gkkVar, gkk gkkVar2) {
        if (gkkVar.c.equals(gkkVar2.c) && gkkVar.d == gkkVar2.d) {
            return true;
        }
        return false;
    }

    public final abk a() {
        if (this.d.isEmpty()) {
            this.d = Optional.of(new glw(this));
        }
        return (abk) this.d.get();
    }

    public final void b(gkk gkkVar) {
        if (this.d.isEmpty()) {
            this.d = Optional.of(new glw(this));
        }
        oan oanVar = this.e;
        mns createBuilder = gjs.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gjs gjsVar = (gjs) createBuilder.b;
        gjsVar.c = gkkVar;
        gjsVar.b |= 1;
        knj.E(oax.a(oanVar.a.a(gkb.a(), oanVar.b), (gjs) createBuilder.m()), new gls(this, 1), this.b);
    }

    public final void d(gkk gkkVar) {
        if (this.d.isEmpty()) {
            this.d = Optional.of(new glw(this));
        }
        oan oanVar = this.e;
        mns createBuilder = gkp.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gkp gkpVar = (gkp) createBuilder.b;
        gkpVar.c = gkkVar;
        gkpVar.b |= 1;
        knj.E(oax.a(oanVar.a.a(gkb.e(), oanVar.b), (gkp) createBuilder.m()), new gls(this, 0), this.b);
    }
}
