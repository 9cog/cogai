package defpackage;

import android.net.TrafficStats;
import java.net.HttpURLConnection;
import java.net.URL;
/* compiled from: PG */
/* renamed from: hfq  reason: default package */
/* loaded from: classes.dex */
public final class hfq implements iyi {
    private final hfi a;
    private final hdy b;

    public hfq(hfi hfiVar, hdy hdyVar) {
        this.a = hfiVar;
        this.b = hdyVar;
    }

    @Override // defpackage.iyi
    public final HttpURLConnection a(String str) {
        return new hfp(this.a, new URL(str), this.b);
    }

    @Override // defpackage.iyi
    public final /* synthetic */ void b() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // defpackage.iyi
    public final /* synthetic */ void c() {
        TrafficStats.clearThreadStatsUid();
    }

    @Override // defpackage.iyi
    public final boolean d() {
        return false;
    }

    @Override // defpackage.iyi
    public final /* synthetic */ void e(int i) {
        TrafficStats.setThreadStatsTag(i);
    }
}
