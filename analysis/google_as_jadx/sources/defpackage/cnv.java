package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: cnv  reason: default package */
/* loaded from: classes.dex */
public final class cnv implements ned {
    public static cnt b(Context context, nco ncoVar, nco ncoVar2, ehd ehdVar, cji cjiVar, cpc cpcVar, cpd cpdVar, fqf fqfVar, egq egqVar) {
        lph lphVar = cnu.a;
        int i = lgq.d;
        lgl lglVar = new lgl();
        if (cjiVar.L()) {
            ((lpe) ((lpe) cnu.a.f()).j("com/google/android/apps/miphone/aiai/captions/logging/impl/CaptionsEventLoggerModule", "provideCaptionsEventLogger", 48, "CaptionsEventLoggerModule.java")).s("provideCaptionsEventLogger(): Possibly using Clearcut logger for logging");
            lglVar.h(new coa(context, ncoVar, cpcVar, cjiVar, cpdVar, fqfVar, egqVar));
        }
        if (!cjiVar.E()) {
            ((lpe) ((lpe) cnu.a.f()).j("com/google/android/apps/miphone/aiai/captions/logging/impl/CaptionsEventLoggerModule", "provideCaptionsEventLogger", 62, "CaptionsEventLoggerModule.java")).s("provideCaptionsEventLogger(): Using Westworld logger for logging");
            lglVar.h(new cor(context, ncoVar2, ehdVar, cjiVar, cpcVar, cpdVar, fqfVar, egqVar));
        }
        return new cog(lglVar.f());
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
