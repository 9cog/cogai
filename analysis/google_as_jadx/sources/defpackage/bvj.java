package defpackage;
/* compiled from: PG */
/* renamed from: bvj  reason: default package */
/* loaded from: classes.dex */
public final class bvj implements ecz {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public bvj(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [edc, java.lang.Object] */
    @Override // defpackage.ecz
    public final int a() {
        int i = this.b;
        if (i != 0) {
            ?? r2 = this.a;
            if (i != 1) {
                return r2.a();
            }
            return ((abs) r2).w();
        }
        return ((abs) this.a).w();
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [edc, java.lang.Object] */
    @Override // defpackage.ecz
    public final /* synthetic */ Object b(Object obj) {
        int i;
        int i2;
        float f;
        gbj gbjVar;
        int i3 = this.b;
        if (i3 != 0) {
            boolean z = true;
            if (i3 != 1) {
                gav gavVar = (gav) obj;
                ogo.e(gavVar, "model");
                gbh gbhVar = gavVar.e;
                if (gbhVar == null) {
                    gbhVar = gbh.a;
                }
                ede b = this.a.b();
                Boolean bool = bvy.a;
                lhz o = dor.o(gbhVar.c, b);
                lhz G = lhz.G(o);
                lhz G2 = lhz.G(dor.g(o));
                int i4 = gbhVar.b;
                if ((i4 & 1) != 0) {
                    i = gbhVar.d;
                } else {
                    i = 3;
                }
                int i5 = i;
                if ((i4 & 2) != 0) {
                    i2 = gbhVar.e;
                } else {
                    i2 = 5;
                }
                int i6 = i2;
                if ((i4 & 4) != 0) {
                    f = gbhVar.f;
                } else {
                    f = 0.0f;
                }
                float f2 = f;
                if ((i4 & 32) != 0) {
                    gbjVar = gbj.b(gbhVar.g);
                    if (gbjVar == null) {
                        gbjVar = gbj.SUPPORT_ALL;
                    }
                } else {
                    gbjVar = gbj.SUPPORT_ALL;
                }
                gbj gbjVar2 = gbjVar;
                if (gbjVar2 != null) {
                    boolean z2 = gbhVar.h;
                    lhz G3 = lhz.G(lhz.G(gbhVar.i));
                    if ((gbhVar.b & 128) != 0) {
                        z = gbhVar.j;
                    } else {
                        bvy.a.booleanValue();
                    }
                    boolean z3 = z;
                    if (G != null && G2 != null && G3 != null) {
                        return new bvy(G, G2, i5, i6, f2, gbjVar2, z2, G3, z3);
                    }
                    StringBuilder sb = new StringBuilder();
                    if (G == null) {
                        sb.append(" targets");
                    }
                    if (G2 == null) {
                        sb.append(" targetPackages");
                    }
                    if (G3 == null) {
                        sb.append(" languagesSupported");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
                throw new NullPointerException("Null uiMode");
            }
            gav gavVar2 = (gav) obj;
            ogo.e(gavVar2, "model");
            gba gbaVar = gavVar2.d;
            if (gbaVar == null) {
                gbaVar = gba.b;
            }
            ecm ecmVar = ((abs) this.a).x(gbaVar).d;
            if (ecmVar != null) {
                moo mooVar = gavVar2.f;
                ogo.d(mooVar, "getLocalesSupportedList(...)");
                lhz D = hgz.D(mooVar);
                if (D != null) {
                    return new bvq(ecmVar, D);
                }
                throw new NullPointerException("Null supportedLocales");
            }
            throw new NullPointerException("Null target");
        }
        gav gavVar3 = (gav) obj;
        ogo.e(gavVar3, "model");
        gba gbaVar2 = gavVar3.d;
        if (gbaVar2 == null) {
            gbaVar2 = gba.b;
        }
        return ((abs) this.a).x(gbaVar2);
    }
}
