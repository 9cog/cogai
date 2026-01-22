package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: hbg  reason: default package */
/* loaded from: classes.dex */
public final class hbg implements hbb {
    private final String a = "NowPlaying";
    private final Set b = obr.y(brm.PIPELINE_SETUP_NOW_PLAYING_HISTORY_DATA_SHARE);

    @Override // defpackage.hbb
    public final String a() {
        return this.a;
    }

    @Override // defpackage.hbb
    public final Set b() {
        return this.b;
    }

    @Override // defpackage.hbb
    public final /* synthetic */ boolean c(hdy hdyVar) {
        return gsc.e(this, hdyVar);
    }
}
