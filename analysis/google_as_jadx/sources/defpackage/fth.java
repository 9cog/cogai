package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: fth  reason: default package */
/* loaded from: classes.dex */
public final class fth implements ekd {
    private static final lph a = fls.a;

    @Override // defpackage.ekd
    public final man d(int i) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/overview/settings/OverviewClearDataDelegate", "clearAllData", 41, "OverviewClearDataDelegate.java")).t("Clearing all data for area: %d", i);
        return mgb.I(true);
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/overview/settings/OverviewClearDataDelegate", "clearDataBetween", 33, "OverviewClearDataDelegate.java")).K("Clearing data between %d and %d for area: %d", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i));
        return mgb.I(true);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        if (i == 1) {
            return true;
        }
        return false;
    }
}
