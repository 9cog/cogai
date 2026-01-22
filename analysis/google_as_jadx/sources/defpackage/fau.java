package defpackage;

import j$.util.Map;
import j$.util.Optional;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fau  reason: default package */
/* loaded from: classes.dex */
public final class fau {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fau(hdy hdyVar) {
        ogo.e(hdyVar, "configReader");
        this.a = hdyVar;
        this.f = hgz.aC();
        this.d = hgz.aC();
        this.c = hgz.aC();
        this.b = hgz.aC();
        this.e = hgz.aC();
    }

    public static final bgh c(float f, bgf bgfVar, int i, String str, int i2, int i3, String str2, int i4, int i5, boolean z, int i6, bge bgeVar) {
        mns createBuilder = bgh.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgh bghVar = (bgh) mnzVar;
        bghVar.j = bgfVar.m;
        bghVar.b |= 128;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar2 = (bgh) createBuilder.b;
        bghVar2.b |= 16;
        bghVar2.g = f;
        int min = Math.min(50, i);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar3 = (bgh) createBuilder.b;
        bghVar3.b |= 2;
        bghVar3.d = min;
        int min2 = Math.min(50, i2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar4 = (bgh) createBuilder.b;
        bghVar4.b |= 4;
        bghVar4.e = min2;
        Map map = fao.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar5 = (bgh) createBuilder.b;
        bghVar5.h = 1;
        bghVar5.b |= 32;
        ogo.e(str, "uiSurface");
        bgg bggVar = (bgg) Map.EL.getOrDefault(fao.c, str, bgg.UNKNOWN);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgh bghVar6 = (bgh) mnzVar2;
        bghVar6.i = bggVar.e;
        bghVar6.b |= 64;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar7 = (bgh) createBuilder.b;
        bghVar7.b |= 8;
        bghVar7.f = i3;
        ogo.e(str2, "launchLocation");
        bgc bgcVar = (bgc) Map.EL.getOrDefault(fao.d, str2, bgc.UNKNOWN_CONTAINER);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgh bghVar8 = (bgh) mnzVar3;
        bghVar8.k = bgcVar.s;
        bghVar8.b |= 256;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        bgh bghVar9 = (bgh) mnzVar4;
        bghVar9.b |= 512;
        bghVar9.l = i4;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        bgh bghVar10 = (bgh) mnzVar5;
        bghVar10.b |= 1024;
        bghVar10.m = i5;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        bgh bghVar11 = (bgh) mnzVar6;
        bghVar11.n = bgeVar.e;
        bghVar11.b |= 2048;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        bgh bghVar12 = (bgh) mnzVar7;
        bghVar12.b |= 4096;
        bghVar12.o = z;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        bgh bghVar13 = (bgh) createBuilder.b;
        bghVar13.b |= 8192;
        bghVar13.p = i6;
        return (bgh) createBuilder.m();
    }

    public static final boolean e(ewk ewkVar) {
        if (ewkVar.c.a == evx.c) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final void a(ffe ffeVar, ewx ewxVar, int i) {
        ogo.e(ffeVar, "modelId");
        ogo.e(ewxVar, "predictions");
        java.util.Map map = fao.a;
        ogo.e(ffeVar, "<this>");
        this.e.put(new fas((bgf) Map.EL.getOrDefault(fao.b, ffeVar, bgf.UNKNOWN_SOURCE), ewxVar.a), new far(ewxVar, i, i));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final void b() {
        this.f.clear();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final void d(ffu ffuVar, ewx ewxVar, int i) {
        ogo.e(ffuVar, "predictorId");
        java.util.Map map = fao.a;
        ogo.e(ffuVar, "<this>");
        this.e.put(new fas((bgf) Map.EL.getOrDefault(fao.a, ffuVar, bgf.UNKNOWN_SOURCE), ewxVar.a), new far(ewxVar, i, 0));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, hdy] */
    public final String f(String str) {
        ogo.e(str, "str");
        if (((exb) this.a.f()).B) {
            Object k = ((bdy) this.f).k(str);
            ogo.d(k, "intern(...)");
            return (String) k;
        }
        return str;
    }

    public fau(egr egrVar, hdy hdyVar, Optional optional, ohg ohgVar, nzn nznVar) {
        ogo.e(egrVar, "intelligenceStatsLog");
        ogo.e(hdyVar, "echoConfigReader");
        ogo.e(optional, "simpleStorageConfigReader");
        ogo.e(ohgVar, "random");
        ogo.e(nznVar, "simpleStorage");
        this.a = egrVar;
        this.b = optional;
        this.c = ohgVar;
        this.d = (exb) hdyVar.f();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }
}
