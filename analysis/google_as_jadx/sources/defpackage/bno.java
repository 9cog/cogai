package defpackage;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bno  reason: default package */
/* loaded from: classes.dex */
public final class bno {
    public static final lob a = lob.m("com/google/android/apps/miphone/aiai/actions/ranking/impl/UsageStatsManagerWrapperImpl");
    public final UsageStatsManager b;

    public bno(UsageStatsManager usageStatsManager) {
        this.b = usageStatsManager;
    }

    public final List a(long j, long j2) {
        String str;
        List<UsageStats> queryUsageStats = this.b.queryUsageStats(4, j, j2);
        ArrayList arrayList = new ArrayList();
        for (UsageStats usageStats : queryUsageStats) {
            bmi bmiVar = new bmi();
            bmiVar.d("");
            bmiVar.a(0L);
            bmiVar.b(0L);
            bmiVar.c(0L);
            bmiVar.e(0L);
            bmiVar.d(usageStats.getPackageName());
            bmiVar.c(usageStats.getLastTimeUsed());
            bmiVar.e(usageStats.getTotalTimeInForeground());
            bmiVar.a(usageStats.getFirstTimeStamp());
            bmiVar.b(usageStats.getLastTimeStamp());
            if (bmiVar.f == 15 && (str = bmiVar.a) != null) {
                arrayList.add(new bmj(str, bmiVar.b, bmiVar.c, bmiVar.d, bmiVar.e));
            } else {
                StringBuilder sb = new StringBuilder();
                if (bmiVar.a == null) {
                    sb.append(" packageName");
                }
                if ((bmiVar.f & 1) == 0) {
                    sb.append(" beginTimeStamp");
                }
                if ((bmiVar.f & 2) == 0) {
                    sb.append(" endTimeStamp");
                }
                if ((bmiVar.f & 4) == 0) {
                    sb.append(" lastTimeUsed");
                }
                if ((bmiVar.f & 8) == 0) {
                    sb.append(" totalTimeInForeground");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
        }
        return arrayList;
    }
}
