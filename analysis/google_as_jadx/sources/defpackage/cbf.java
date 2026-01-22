package defpackage;
/* compiled from: PG */
/* renamed from: cbf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cbf implements Runnable {
    public final /* synthetic */ cbi a;
    public final /* synthetic */ boq b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boa d;
    private final /* synthetic */ int e;

    public /* synthetic */ cbf(cbi cbiVar, boq boqVar, String str, boa boaVar, int i) {
        this.e = i;
        this.a = cbiVar;
        this.b = boqVar;
        this.c = str;
        this.d = boaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e != 0) {
            String str = this.c;
            boq boqVar = this.b;
            ((lpe) cbi.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "onSuggestionSelectedInternal", 169, "LearningControllerImpl.java")).G("LearningControllerImpl#onSuggestionSelectedInternal: slot: %s, autofillId: %s", boqVar, str);
            cbi cbiVar = this.a;
            cbiVar.b.f(boqVar, str, this.d);
            return;
        }
        String str2 = this.c;
        boq boqVar2 = this.b;
        ((lpe) cbi.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "onSuggestionDismissedInternal", 179, "LearningControllerImpl.java")).G("LearningControllerImpl#onSuggestionDismissedInternal: slot: %s, autofillId: %s", boqVar2, str2);
        cbi cbiVar2 = this.a;
        cbiVar2.b.e(boqVar2, str2, this.d);
    }
}
