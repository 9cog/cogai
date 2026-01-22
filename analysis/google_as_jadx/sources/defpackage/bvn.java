package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bvn  reason: default package */
/* loaded from: classes.dex */
public final class bvn {
    public static final gav a;
    public static final gav b;
    public static final gav c;
    public static final gav d;
    private static final List e = obr.P("en", "fr", "de", "es");
    private static final gba f;
    private static final gba g;
    private static final List h;
    private static final gbh i;
    private static final gau j;
    private static final gba k;

    static {
        ftc i2 = fye.i(gba.b.createBuilder());
        i2.x();
        i2.w(obr.P(gax.SCREENSHOT_MEMORY, gax.SMART_REPLY, gax.VISUAL_CORTEX));
        gbj gbjVar = gbj.KEYBOARD_ONLY;
        ogo.e(gbjVar, "value");
        mns mnsVar = (mns) i2.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gba gbaVar = (gba) mnsVar.b;
        gbaVar.e = gbjVar.e;
        gbaVar.c |= 2;
        gba v = i2.v();
        f = v;
        ftc i3 = fye.i(v.toBuilder());
        i3.x();
        mns mnsVar2 = (mns) i3.a;
        if (!mnsVar2.b.isMutable()) {
            mnsVar2.o();
        }
        ((gba) mnsVar2.b).d = gba.emptyIntList();
        i3.x();
        i3.w(obr.P(gax.SCREENSHOT_MEMORY, gax.AICORE_SMART_REPLY, gax.SMART_REPLY, gax.VISUAL_CORTEX));
        g = i3.v();
        List<String> P = obr.P("com.whatsapp", "com.facebook.mlite", "com.kakao.talk", "jp.naver.line.android", "org.thoughtcrime.securesms", "com.instagram.android", "com.google.android.apps.miphone.aiai.autofill.testapps.autofillapp", "com.google.android.apps.miphone.aiai.translate.testapps.chatapp");
        ArrayList arrayList = new ArrayList(obr.aC(P));
        for (String str : P) {
            arrayList.add(dor.i(str));
        }
        h = arrayList;
        mns createBuilder = gbh.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gbh gbhVar = (gbh) createBuilder.b;
        moo mooVar = gbhVar.c;
        if (!mooVar.c()) {
            gbhVar.c = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(arrayList, gbhVar.c);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gbh gbhVar2 = (gbh) mnzVar;
        gbhVar2.b |= 1;
        gbhVar2.d = 3;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        gbh gbhVar3 = (gbh) mnzVar2;
        gbhVar3.b |= 2;
        gbhVar3.e = 5;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        gbh gbhVar4 = (gbh) mnzVar3;
        gbhVar4.b |= 4;
        gbhVar4.f = 0.0f;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        gbh gbhVar5 = (gbh) createBuilder.b;
        gbhVar5.b |= 64;
        gbhVar5.h = false;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        gbh gbhVar6 = (gbh) m;
        i = gbhVar6;
        mns createBuilder2 = gau.a.createBuilder();
        ogo.e(createBuilder2, "builder");
        List unmodifiableList = DesugarCollections.unmodifiableList(((gau) createBuilder2.b).c);
        ogo.d(unmodifiableList, "getTargetsList(...)");
        new mqx(unmodifiableList);
        ogo.e(arrayList, "values");
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        gau gauVar = (gau) createBuilder2.b;
        moo mooVar2 = gauVar.c;
        if (!mooVar2.c()) {
            gauVar.c = mnz.mutableCopy(mooVar2);
        }
        mmh.addAll(arrayList, gauVar.c);
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar4 = createBuilder2.b;
        gau gauVar2 = (gau) mnzVar4;
        gauVar2.b |= 1;
        gauVar2.d = 3;
        if (!mnzVar4.isMutable()) {
            createBuilder2.o();
        }
        gau gauVar3 = (gau) createBuilder2.b;
        gauVar3.b |= 2;
        gauVar3.e = 5;
        List unmodifiableList2 = DesugarCollections.unmodifiableList(gauVar3.g);
        ogo.d(unmodifiableList2, "getAicoreFeatureIdsList(...)");
        new mqx(unmodifiableList2);
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        gau gauVar4 = (gau) createBuilder2.b;
        mof mofVar = gauVar4.g;
        if (!mofVar.c()) {
            gauVar4.g = mnz.mutableCopy(mofVar);
        }
        gauVar4.g.g(103);
        List unmodifiableList3 = DesugarCollections.unmodifiableList(((gau) createBuilder2.b).f);
        ogo.d(unmodifiableList3, "getLanguagesSupportedList(...)");
        new mqx(unmodifiableList3);
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        gau gauVar5 = (gau) createBuilder2.b;
        moo mooVar3 = gauVar5.f;
        if (!mooVar3.c()) {
            gauVar5.f = mnz.mutableCopy(mooVar3);
        }
        gauVar5.f.add("en");
        mnz m2 = createBuilder2.m();
        ogo.d(m2, "build(...)");
        gau gauVar6 = (gau) m2;
        j = gauVar6;
        ftc j2 = fye.j(gav.a.createBuilder());
        j2.A(bvo.c);
        j2.z(f);
        ogo.e(gbhVar6, "value");
        mns mnsVar3 = (mns) j2.a;
        if (!mnsVar3.b.isMutable()) {
            mnsVar3.o();
        }
        gav gavVar = (gav) mnsVar3.b;
        gbhVar6.getClass();
        gavVar.e = gbhVar6;
        gavVar.b |= 16;
        gbc gbcVar = bvp.a;
        gbg gbgVar = bvp.f;
        ogo.e(gbgVar, "value");
        mns mnsVar4 = (mns) j2.a;
        if (!mnsVar4.b.isMutable()) {
            mnsVar4.o();
        }
        gav gavVar2 = (gav) mnsVar4.b;
        gbgVar.getClass();
        gavVar2.h = gbgVar;
        gavVar2.b |= 64;
        List unmodifiableList4 = DesugarCollections.unmodifiableList(((gav) ((mns) j2.a).b).f);
        ogo.d(unmodifiableList4, "getLocalesSupportedList(...)");
        new mqx(unmodifiableList4);
        List list = e;
        ogo.e(list, "values");
        mns mnsVar5 = (mns) j2.a;
        if (!mnsVar5.b.isMutable()) {
            mnsVar5.o();
        }
        gav gavVar3 = (gav) mnsVar5.b;
        moo mooVar4 = gavVar3.f;
        if (!mooVar4.c()) {
            gavVar3.f = mnz.mutableCopy(mooVar4);
        }
        mmh.addAll(list, gavVar3.f);
        gav y = j2.y();
        a = y;
        ftc j3 = fye.j(y.toBuilder());
        j3.z(g);
        ogo.e(gauVar6, "value");
        mns mnsVar6 = (mns) j3.a;
        if (!mnsVar6.b.isMutable()) {
            mnsVar6.o();
        }
        gav gavVar4 = (gav) mnsVar6.b;
        gauVar6.getClass();
        gavVar4.g = gauVar6;
        gavVar4.b |= 32;
        b = j3.y();
        ftc j4 = fye.j(gav.a.createBuilder());
        j4.A(bvo.d);
        j4.z(gba.b);
        c = j4.y();
        mns createBuilder3 = gba.b.createBuilder();
        createBuilder3.L(obr.P(gax.LABS_AGENT, gax.LABS_CONTEXT_STORE, gax.LABS_RICH_CONTENT_PHOTOCHAT, gax.LABS_RICH_CONTENT_PICKER, gax.SCREENSHOT_MEMORY, gax.SMART_REPLY, gax.LABS_RICH_CONTENT, gax.VISUAL_CORTEX, gax.LABS_PHOTOGRAPHY, gax.LABS_ARCS, gax.LABS_BUBBLES, gax.LABS_AMBIENT_AUDIO, gax.LABS_PERSONAL_LAYER, gax.LABS_PAI_AUTOFILL, gax.LABS_INFERENCES, gax.LABS_OCR_SMART_REPLY, gax.LABS_MOSAIC_RECOMMENDATION, gax.LABS_AUTOFILL_SAMPLE));
        mnz m3 = createBuilder3.m();
        ogo.d(m3, "build(...)");
        gba gbaVar2 = (gba) m3;
        k = gbaVar2;
        mns builder = y.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        gav gavVar5 = (gav) builder.b;
        gbaVar2.getClass();
        gavVar5.d = gbaVar2;
        gavVar5.b |= 4;
        mnz m4 = builder.m();
        ogo.d(m4, "build(...)");
        d = (gav) m4;
    }
}
