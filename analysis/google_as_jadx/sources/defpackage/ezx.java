package defpackage;

import android.app.usage.UsageStats;
/* compiled from: PG */
/* renamed from: ezx  reason: default package */
/* loaded from: classes.dex */
final class ezx extends ogp implements oft {
    final /* synthetic */ ohl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezx(ohl ohlVar) {
        super(1);
        this.a = ohlVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        UsageStats usageStats = (UsageStats) obj;
        ogo.e(usageStats, "it");
        long totalTimeInForeground = usageStats.getTotalTimeInForeground();
        boolean z = false;
        if (totalTimeInForeground >= 0 && totalTimeInForeground <= this.a.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
