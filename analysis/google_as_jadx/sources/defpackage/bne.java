package defpackage;

import android.content.Context;
import android.util.LruCache;
/* compiled from: PG */
/* renamed from: bne  reason: default package */
/* loaded from: classes.dex */
public final class bne implements bmf, bkp {
    private final Context a;
    private final LruCache b;
    private final LruCache c;

    static {
        ogo.d(fmf.a, "textClassifier(...)");
    }

    public bne(bno bnoVar, Context context, bmd bmdVar, dor dorVar, nzn nznVar, fqf fqfVar) {
        ogo.e(bnoVar, "usageStatsManager");
        ogo.e(context, "context");
        ogo.e(bmdVar, "appUsageStatsTracker");
        ogo.e(dorVar, "clearcutLogger");
        ogo.e(nznVar, "actionCache");
        ogo.e(fqfVar, "packageAllowlist");
        this.a = context;
        ogo.d(context.getPackageManager(), "getPackageManager(...)");
        this.b = new LruCache(16);
        this.c = new LruCache(16);
        new LruCache(16);
        oms omsVar = efh.a;
        ogy.U(efh.i.plus(new okg("InvocationRankerLoggerImpl")));
    }

    @Override // defpackage.bkp
    public final void a(String str) {
        ogo.e(str, "sessionId");
    }

    @Override // defpackage.bkp
    public final void b(String str, String str2) {
        ogo.e(str, "sessionId");
        this.c.put(str, str2);
    }

    @Override // defpackage.bkp
    public final void c(String str, String str2) {
        ogo.e(str, "sessionId");
        ogo.e(str2, "sourcePackageName");
        this.b.put(str, str2);
    }

    @Override // defpackage.bkp
    public final void d(String str) {
        ogo.e(str, "sessionId");
    }
}
