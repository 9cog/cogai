package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: kca  reason: default package */
/* loaded from: classes.dex */
public final class kca implements kay {
    final /* synthetic */ kcj a;
    private final kbw b;
    private final kbj c;

    public kca(kcj kcjVar, kbw kbwVar, kbj kbjVar) {
        this.a = kcjVar;
        this.b = kbwVar;
        this.c = kbjVar;
    }

    @Override // defpackage.kay
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        nel nelVar = null;
        if (this.b.f((kpr) obj)) {
            try {
                Object obj2 = ((kpr) obj).b;
                nelVar = (nel) mnz.parseFrom(nel.a, (byte[]) obj2, mnl.a());
            } catch (mor e) {
                Log.e("SurveyConfigHttpRequest", "Parsing SurveyTriggerResponse failed!", e);
            }
        }
        if (nelVar != null) {
            kbi kbiVar = kbi.a;
            nem nemVar = nelVar.b;
            if (nemVar == null) {
                nemVar = nem.a;
            }
            kbiVar.b = nemVar.b;
        }
        kcj kcjVar = this.a;
        final kbj kbjVar = this.c;
        kcjVar.e.post(new Runnable() { // from class: kch
            /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.CharSequence, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                kcs kcsVar = new kcs();
                kbj kbjVar2 = kbj.this;
                Object obj3 = kbjVar2.b;
                Object obj4 = kbjVar2.c;
                Object obj5 = kbjVar2.a;
                synchronized (kbk.b) {
                    if (TextUtils.isEmpty(((mpe) obj4).b)) {
                        Log.w("SurveyController", "No trigger ID set, ignoring show request.");
                        ((eqc) ((mpe) obj4).a).a((String) ((mpe) obj4).b, kbg.TRIGGER_ID_NOT_SET);
                        return;
                    }
                    ((kbk) obj3).g = hnd.K().toEpochMilli();
                    ((kbk) obj3).c.c.put(((mpe) obj4).b, Long.valueOf(hnd.K().toEpochMilli()));
                    mns createBuilder = mxg.a.createBuilder();
                    Object obj6 = ((mpe) obj4).b;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    obj6.getClass();
                    ((mxg) createBuilder.b).b = (String) obj6;
                    kgj kgjVar = kcr.c;
                    Context context = kcr.b;
                    kcr.d();
                    Locale.getDefault().getLanguage();
                    kgj kgjVar2 = kcr.c;
                    Context context2 = kcr.b;
                    kcr.b();
                    lgq m = lgq.m(Locale.getDefault().toLanguageTag());
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mxg mxgVar = (mxg) createBuilder.b;
                    moo mooVar = mxgVar.c;
                    if (!mooVar.c()) {
                        mxgVar.c = mnz.mutableCopy(mooVar);
                    }
                    mmh.addAll(m, mxgVar.c);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    ((mxg) createBuilder.b).d = false;
                    mxg mxgVar2 = (mxg) createBuilder.m();
                    mvr d = kcu.d((Context) ((mpe) obj4).d);
                    mns createBuilder2 = mvi.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar = createBuilder2.b;
                    mvi mviVar = (mvi) mnzVar;
                    mxgVar2.getClass();
                    mviVar.c = mxgVar2;
                    mviVar.b |= 1;
                    if (!mnzVar.isMutable()) {
                        createBuilder2.o();
                    }
                    mvi mviVar2 = (mvi) createBuilder2.b;
                    d.getClass();
                    mviVar2.d = d;
                    mviVar2.b |= 2;
                    mvi mviVar3 = (mvi) createBuilder2.m();
                    kcs kcsVar2 = new kcs();
                    if (mviVar3 == null) {
                        Log.e("NetworkCallerHttp", "Survey trigger request event was null");
                    } else {
                        kbv.a().execute(new kbz((kcj) obj5, mviVar3, kcsVar2, 2));
                    }
                    mns createBuilder3 = mty.a.createBuilder();
                    Object obj7 = ((mpe) obj4).b;
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mnz mnzVar2 = createBuilder3.b;
                    obj7.getClass();
                    ((mty) mnzVar2).b = (String) obj7;
                    if (!mnzVar2.isMutable()) {
                        createBuilder3.o();
                    }
                    mnz mnzVar3 = createBuilder3.b;
                    ((mty) mnzVar3).c = false;
                    if (!mnzVar3.isMutable()) {
                        createBuilder3.o();
                    }
                    ((mty) createBuilder3.b).d = false;
                    mty mtyVar = (mty) createBuilder3.m();
                    Object obj8 = ((mpe) obj4).d;
                    kgj kgjVar3 = kcr.c;
                    Context context3 = kcr.b;
                    kcr.d();
                    lzt e2 = lzt.e();
                    mns createBuilder4 = mtz.a.createBuilder();
                    if (!createBuilder4.b.isMutable()) {
                        createBuilder4.o();
                    }
                    mtz mtzVar = (mtz) createBuilder4.b;
                    mtyVar.getClass();
                    mtzVar.c = mtyVar;
                    mtzVar.b = 3;
                    e2.c((mtz) createBuilder4.m(), kcsVar.b(), kcsVar.a(), (Context) obj8);
                }
            }
        });
    }
}
