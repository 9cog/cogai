package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
/* compiled from: PG */
/* renamed from: bvp  reason: default package */
/* loaded from: classes.dex */
public final class bvp {
    public static final gbc a;
    public static final gbc b;
    public static final gbc c;
    public static final gbc d;
    public static final gbf e;
    public static final gbg f;

    static {
        ftc h = gbr.h(gbc.a.createBuilder());
        h.o(gbe.SCREENSHOT_MEMORY_SHOPPING_SUGGEST);
        h.s();
        lgq lgqVar = bvm.ab;
        ogo.d(lgqVar, "SCREENSHOT_MEMORY_SHOPPING_TARGETS");
        h.p(lgqVar);
        h.t();
        h.q("PRODUCT");
        h.u();
        h.r();
        gbc n = h.n();
        a = n;
        ftc h2 = gbr.h(gbc.a.createBuilder());
        h2.o(gbe.SCREENSHOT_MEMORY_MUSIC_SUGGEST);
        h2.s();
        lgq lgqVar2 = bvm.ac;
        ogo.d(lgqVar2, "SCREENSHOT_MEMORY_MUSIC_TARGETS");
        h2.p(lgqVar2);
        h2.t();
        h2.q("MUSIC");
        h2.u();
        h2.r();
        gbc n2 = h2.n();
        b = n2;
        ftc h3 = gbr.h(gbc.a.createBuilder());
        h3.o(gbe.SCREENSHOT_MEMORY_VIDEO_SUGGEST);
        h3.s();
        lgq lgqVar3 = bvm.ad;
        ogo.d(lgqVar3, "SCREENSHOT_MEMORY_VIDEO_TARGETS");
        h3.p(lgqVar3);
        h3.t();
        h3.q("MOVIE_TV_SHOW");
        h3.u();
        h3.r();
        gbc n3 = h3.n();
        c = n3;
        ftc h4 = gbr.h(gbc.a.createBuilder());
        h4.o(gbe.SCREENSHOT_MEMORY_LOCATION_SUGGEST);
        h4.s();
        lgq lgqVar4 = bvm.ae;
        ogo.d(lgqVar4, "SCREENSHOT_MEMORY_LOCATION_TARGETS");
        h4.p(lgqVar4);
        h4.t();
        h4.q("LOCATION");
        h4.u();
        h4.r();
        gbc n4 = h4.n();
        d = n4;
        mns createBuilder = gbf.a.createBuilder();
        ogo.e(createBuilder, "builder");
        List unmodifiableList = DesugarCollections.unmodifiableList(((gbf) createBuilder.b).d);
        ogo.d(unmodifiableList, "getSupportedScoreModelVersionList(...)");
        new mqx(unmodifiableList);
        List N = obr.N("score_model_version_1");
        ogo.e(N, "values");
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gbf gbfVar = (gbf) createBuilder.b;
        moo mooVar = gbfVar.d;
        if (!mooVar.c()) {
            gbfVar.d = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(N, gbfVar.d);
        mns createBuilder2 = gbb.a.createBuilder();
        ogo.e(createBuilder2, "builder");
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        gbb gbbVar = (gbb) mnzVar;
        gbbVar.b |= 1;
        gbbVar.c = 1;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        gbb gbbVar2 = (gbb) mnzVar2;
        gbbVar2.b |= 2;
        gbbVar2.d = 1.0f;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        gbb gbbVar3 = (gbb) createBuilder2.b;
        gbbVar3.b |= 4;
        gbbVar3.e = -0.005f;
        mnz m = createBuilder2.m();
        ogo.d(m, "build(...)");
        gbb gbbVar4 = (gbb) m;
        ogo.e(gbbVar4, "value");
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gbf gbfVar2 = (gbf) createBuilder.b;
        gbbVar4.getClass();
        gbfVar2.c = gbbVar4;
        gbfVar2.b = 2;
        mnz m2 = createBuilder.m();
        ogo.d(m2, "build(...)");
        gbf gbfVar3 = (gbf) m2;
        e = gbfVar3;
        mns createBuilder3 = gbg.a.createBuilder();
        ogo.e(createBuilder3, "builder");
        List unmodifiableList2 = DesugarCollections.unmodifiableList(((gbg) createBuilder3.b).c);
        ogo.d(unmodifiableList2, "getScenariosList(...)");
        new mqx(unmodifiableList2);
        List P = obr.P(n, n2, n3, n4);
        ogo.e(P, "values");
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        gbg gbgVar = (gbg) createBuilder3.b;
        moo mooVar2 = gbgVar.c;
        if (!mooVar2.c()) {
            gbgVar.c = mnz.mutableCopy(mooVar2);
        }
        mmh.addAll(P, gbgVar.c);
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        gbg gbgVar2 = (gbg) createBuilder3.b;
        gbgVar2.b |= 1;
        gbgVar2.d = 3;
        List unmodifiableList3 = DesugarCollections.unmodifiableList(gbgVar2.e);
        ogo.d(unmodifiableList3, "getScreenshotMemoryRankersList(...)");
        new mqx(unmodifiableList3);
        List N2 = obr.N(gbfVar3);
        ogo.e(N2, "values");
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        gbg gbgVar3 = (gbg) createBuilder3.b;
        moo mooVar3 = gbgVar3.e;
        if (!mooVar3.c()) {
            gbgVar3.e = mnz.mutableCopy(mooVar3);
        }
        mmh.addAll(N2, gbgVar3.e);
        mnz m3 = createBuilder3.m();
        ogo.d(m3, "build(...)");
        f = (gbg) m3;
    }
}
