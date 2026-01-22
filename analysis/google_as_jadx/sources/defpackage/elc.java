package defpackage;

import com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService;
/* compiled from: PG */
/* renamed from: elc  reason: default package */
/* loaded from: classes.dex */
public final class elc implements maa {
    final /* synthetic */ int a;
    final /* synthetic */ elh b;

    public elc(int i, elh elhVar) {
        this.a = i;
        this.b = elhVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ClearDataService.d(this.a, false, this.b);
        ((lpe) ((lpe) ((lpe) ClearDataService.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/settings/service/ClearDataService$2", "onFailure", 'x', "ClearDataService.java")).s("Could not get result of clear data request");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        boolean booleanValue;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            booleanValue = false;
        } else {
            booleanValue = bool.booleanValue();
        }
        ClearDataService.d(this.a, booleanValue, this.b);
    }
}
