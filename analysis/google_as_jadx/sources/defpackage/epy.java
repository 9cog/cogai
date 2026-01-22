package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: epy  reason: default package */
/* loaded from: classes.dex */
final class epy implements maa {
    final /* synthetic */ kay a;
    final /* synthetic */ eqb b;

    public epy(eqb eqbVar, kay kayVar) {
        this.a = kayVar;
        this.b = eqbVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) eqb.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl$1", "onFailure", (char) 132, "SurveyManagerClientImpl.java")).s("Trigger survey error");
        this.a.a(new kpr(0, lmh.a, mvj.a.toByteArray()));
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        kpr d = eqb.d((hhv) obj);
        if (d.a == 200) {
            final eqb eqbVar = this.b;
            Object obj2 = d.b;
            try {
                mvj mvjVar = (mvj) mnz.parseFrom(mvj.a, (byte[]) obj2, mnl.a());
                mwn mwnVar = mvjVar.d;
                if (mwnVar == null) {
                    mwnVar = mwn.a;
                }
                mvt mvtVar = mwnVar.d;
                if (mvtVar == null) {
                    mvtVar = mvt.b;
                }
                eqbVar.e = mvtVar;
                mwn mwnVar2 = mvjVar.d;
                if (mwnVar2 == null) {
                    mwnVar2 = mwn.a;
                }
                Collection.EL.forEach(mwnVar2.g, new Consumer() { // from class: epx
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        mwt mwtVar = (mwt) obj3;
                        String valueOf = String.valueOf(mwtVar.e);
                        eqb eqbVar2 = eqb.this;
                        eqbVar2.c.add(valueOf);
                        eqbVar2.d.add(mwtVar.f);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            } catch (mor e) {
                ((lpe) ((lpe) ((lpe) eqb.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "updateTriggerSurveyInfo", (char) 257, "SurveyManagerClientImpl.java")).s("updateTriggerSurveyInfo error");
            }
        }
        this.a.a(d);
    }
}
