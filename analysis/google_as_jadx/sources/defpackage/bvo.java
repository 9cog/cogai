package defpackage;

import java.util.Comparator;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: bvo  reason: default package */
/* loaded from: classes.dex */
public final class bvo {
    public static final lgq a;
    public static final gbi b;
    public static final gaw c;
    public static final gaw d;

    static {
        lgq u = lgq.u(Pattern.quote("com.android.systemui"), Pattern.quote("com.lge.ime"), Pattern.quote("com.touchtype.swiftkey"), Pattern.quote("com.whirlscape.minuum"), Pattern.quote("com.google.android.as"), Pattern.quote("com.android.settings"), Pattern.quote("com.google.android.settings.intelligence"), ".*launcher.*", ".*inputmethod.*", ".*keyboard.*", ".*devtools.*");
        a = u;
        mns createBuilder = gbi.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gbi gbiVar = (gbi) mnzVar;
        gbiVar.b |= 1;
        gbiVar.c = 50;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        gbi gbiVar2 = (gbi) mnzVar2;
        gbiVar2.b |= 2;
        gbiVar2.d = 100;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        gbi gbiVar3 = (gbi) mnzVar3;
        gbiVar3.b |= 4;
        gbiVar3.e = 1000;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        gbi gbiVar4 = (gbi) createBuilder.b;
        gbiVar4.b |= 8;
        gbiVar4.f = 10000;
        gbi gbiVar5 = (gbi) createBuilder.m();
        b = gbiVar5;
        mns createBuilder2 = gaw.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        gaw gawVar = (gaw) createBuilder2.b;
        gbiVar5.getClass();
        gawVar.e = gbiVar5;
        gawVar.b |= 2;
        mnj a2 = mra.a(300L);
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        gaw gawVar2 = (gaw) createBuilder2.b;
        a2.getClass();
        gawVar2.d = a2;
        gawVar2.b |= 1;
        createBuilder2.K(a());
        createBuilder2.K(b());
        createBuilder2.J(u);
        c = (gaw) createBuilder2.m();
        mns createBuilder3 = gaw.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        gaw gawVar3 = (gaw) createBuilder3.b;
        gbiVar5.getClass();
        gawVar3.e = gbiVar5;
        gawVar3.b |= 2;
        mnj a3 = mra.a(300L);
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        gaw gawVar4 = (gaw) createBuilder3.b;
        a3.getClass();
        gawVar4.d = a3;
        gawVar4.b |= 1;
        createBuilder3.K(a());
        mns createBuilder4 = gbc.a.createBuilder();
        gbe gbeVar = gbe.SCREEN_RESEARCH_PRODUCT;
        if (!createBuilder4.b.isMutable()) {
            createBuilder4.o();
        }
        mnz mnzVar4 = createBuilder4.b;
        gbc gbcVar = (gbc) mnzVar4;
        gbcVar.g = gbeVar.B;
        gbcVar.b |= 4;
        if (!mnzVar4.isMutable()) {
            createBuilder4.o();
        }
        gbc gbcVar2 = (gbc) createBuilder4.b;
        gbcVar2.b |= 2;
        gbcVar2.f = true;
        createBuilder4.N(lgq.C(new Comparator() { // from class: eaz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return dor.h((gay) obj).toString().compareTo(dor.h((gay) obj2).toString());
            }
        }, bvm.L));
        createBuilder4.M(bvm.L);
        createBuilder4.O(dor.i("com.google.android.apps.miphone.aiai.autofill.testapps.autofillapp"));
        createBuilder4.P("text");
        createBuilder3.K((gbc) createBuilder4.m());
        mns createBuilder5 = gbc.a.createBuilder();
        gbe gbeVar2 = gbe.SCREEN_MESSAGES_URLS_TO_BROWSERS;
        if (!createBuilder5.b.isMutable()) {
            createBuilder5.o();
        }
        gbc gbcVar3 = (gbc) createBuilder5.b;
        gbcVar3.g = gbeVar2.B;
        gbcVar3.b |= 4;
        createBuilder5.N(bvm.f);
        createBuilder5.Q(dor.i("com.google.android.apps.miphone.aiai.visualcortex.testapps.textviewapp"));
        createBuilder5.Q(dor.i("com.google.android.apps.miphone.aiai.visualcortex.testapps.reconvapp"));
        createBuilder5.Q(dor.i("com.google.android.apps.miphone.aiai.translate.testapps.chatapp"));
        createBuilder5.O(dor.i("com.google.android.apps.miphone.aiai.autofill.testapps.autofillapp"));
        createBuilder5.M(bvm.D);
        createBuilder5.P("url");
        createBuilder3.K((gbc) createBuilder5.m());
        createBuilder3.K(b());
        createBuilder3.J(u);
        gaw gawVar5 = (gaw) createBuilder3.m();
        mns createBuilder6 = gaw.a.createBuilder();
        mnj mnjVar = mra.a;
        if (!createBuilder6.b.isMutable()) {
            createBuilder6.o();
        }
        gaw gawVar6 = (gaw) createBuilder6.b;
        mnjVar.getClass();
        gawVar6.d = mnjVar;
        gawVar6.b |= 1;
        d = (gaw) createBuilder6.m();
    }

    public static gbc a() {
        mns createBuilder = gbc.a.createBuilder();
        gbe gbeVar = gbe.SCREEN_MESSAGES_ADDRESSES_TO_NAVIGATION;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gbc gbcVar = (gbc) createBuilder.b;
        gbcVar.g = gbeVar.B;
        gbcVar.b |= 4;
        createBuilder.N(bvm.f);
        createBuilder.Q(dor.i("com.google.android.apps.miphone.aiai.visualcortex.testapps.textviewapp"));
        createBuilder.Q(dor.i("com.google.android.apps.miphone.aiai.visualcortex.testapps.reconvapp"));
        createBuilder.Q(dor.i("com.google.android.apps.miphone.aiai.translate.testapps.chatapp"));
        createBuilder.M(bvm.q);
        createBuilder.O(dor.i("com.google.android.apps.miphone.aiai.autofill.testapps.autofillapp"));
        createBuilder.P("address");
        return (gbc) createBuilder.m();
    }

    public static gbc b() {
        mns createBuilder = gbc.a.createBuilder();
        gbe gbeVar = gbe.SCREEN_MESSAGES_TO_PHONE_NUMBER_FIELD;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gbc gbcVar = (gbc) createBuilder.b;
        gbcVar.g = gbeVar.B;
        gbcVar.b |= 4;
        createBuilder.N(bvm.f);
        createBuilder.Q(dor.i("com.google.android.apps.miphone.aiai.visualcortex.testapps.textviewapp"));
        createBuilder.Q(dor.i("com.google.android.apps.miphone.aiai.translate.testapps.chatapp"));
        createBuilder.M(bvm.G);
        createBuilder.O(dor.i("com.google.android.apps.miphone.aiai.autofill.testapps.autofillapp"));
        createBuilder.P("phone");
        return (gbc) createBuilder.m();
    }
}
