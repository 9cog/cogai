package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cyu  reason: default package */
/* loaded from: classes.dex */
public final class cyu implements maa {
    final /* synthetic */ crk a;
    final /* synthetic */ cly b;
    final /* synthetic */ cyy c;

    public cyu(cyy cyyVar, crk crkVar, cly clyVar) {
        this.a = crkVar;
        this.b = clyVar;
        this.c = cyyVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cyy.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$1", "onFailure", 'i', "SettingsModelAvailableViewModel.java")).s("SettingsModelAvailableViewModel: Error checking model availability");
        this.c.b.i((Object) false);
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        Object obj2;
        cix cixVar = (cix) obj;
        boolean z = false;
        if (cixVar != null && !cixVar.a) {
            z = true;
        }
        this.c.b.i(Boolean.valueOf(z));
        if (!z) {
            if (cixVar != null) {
                obj2 = cixVar.b;
            } else {
                obj2 = "unknown";
            }
            ((lpe) ((lpe) cyy.a.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$1", "onSuccess", 97, "SettingsModelAvailableViewModel.java")).v("SettingsModelAvailableViewModel: Model is is not available (%s)", obj2);
            final cyy cyyVar = this.c;
            final crk crkVar = this.a;
            final cyx cyxVar = new cyx(cyyVar, this.b);
            cyyVar.d(new Function() { // from class: cyt
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    Void r2 = (Void) obj3;
                    crk crkVar2 = crkVar;
                    cyy cyyVar2 = cyy.this;
                    crj crjVar = cyxVar;
                    synchronized (cyyVar2) {
                        crkVar2.h(crjVar);
                        cyyVar2.d(null);
                    }
                    return null;
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            crkVar.f(cyxVar);
        }
    }
}
