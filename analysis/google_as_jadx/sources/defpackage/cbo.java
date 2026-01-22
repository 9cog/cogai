package defpackage;
/* compiled from: PG */
/* renamed from: cbo  reason: default package */
/* loaded from: classes.dex */
final class cbo implements maa {
    final /* synthetic */ cbp a;
    private final /* synthetic */ int b;

    public cbo(cbp cbpVar, int i) {
        this.b = i;
        this.a = cbpVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.b != 0) {
            ((lpe) ((lpe) cbp.a.l().i(th)).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$1", "onFailure", 64, "SimpleStorageLogger.java")).s("Logging to Simple Storage failed.");
        } else {
            ((lpe) ((lpe) cbp.a.l().i(th)).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$2", "onFailure", 88, "SimpleStorageLogger.java")).s("Registering or unregistering populations failed.");
        }
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.b != 0) {
            Boolean bool = (Boolean) obj;
            ((lpe) cbp.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$1", "onSuccess", 54, "SimpleStorageLogger.java")).v("Logging to Simple Storage succeeded. Data written: %b.", bool);
            if (bool.booleanValue()) {
                nzn.N(heq.AUTOFILL);
                return;
            }
            return;
        }
        Integer num = (Integer) obj;
        if (num != null && num.intValue() > 0) {
            ((lpe) cbp.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$2", "onSuccess", 77, "SimpleStorageLogger.java")).s("Registering Autofill SimplStorage population during init");
            nzn.N(heq.AUTOFILL);
            return;
        }
        ((lpe) cbp.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$2", "onSuccess", 81, "SimpleStorageLogger.java")).s("Unregistering Autofill SimplStorage population during init");
        nzn.M(heq.AUTOFILL);
    }
}
