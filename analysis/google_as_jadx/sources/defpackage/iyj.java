package defpackage;

import android.net.TrafficStats;
import java.net.HttpURLConnection;
import java.net.URL;
/* compiled from: PG */
/* renamed from: iyj  reason: default package */
/* loaded from: classes.dex */
public final class iyj implements iyi {
    private final oyc a;

    public iyj(otm otmVar) {
        this.a = new oyc(otmVar);
    }

    @Override // defpackage.iyi
    public final HttpURLConnection a(String str) {
        return this.a.c(new URL(str));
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
    public final /* synthetic */ boolean d() {
        return true;
    }

    @Override // defpackage.iyi
    public final /* synthetic */ void e(int i) {
        TrafficStats.setThreadStatsTag(i);
    }
}
