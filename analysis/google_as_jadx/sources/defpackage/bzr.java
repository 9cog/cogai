package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bzr  reason: default package */
/* loaded from: classes.dex */
public final class bzr implements ekd {
    public static final lph a = flb.a;
    public final bxx b;
    private final mar c;

    public bzr(bxx bxxVar, mar marVar) {
        this.b = bxxVar;
        this.c = marVar;
    }

    @Override // defpackage.ekd
    public final man d(final int i) {
        return mgb.N(new lzb() { // from class: bzq
            @Override // defpackage.lzb
            public final man a() {
                ((lpe) bzr.a.m().j("com/google/android/apps/miphone/aiai/autofill/settings/AutofillClearDataDelegate", "clearAllData", 48, "AutofillClearDataDelegate.java")).t("Clearing all data for area: %d", i);
                return bzr.this.b.a(eay.a());
            }
        }, this.c);
    }

    @Override // defpackage.ekd
    public final man e(final int i, final long j, final long j2) {
        return mgb.N(new lzb() { // from class: bzp
            @Override // defpackage.lzb
            public final man a() {
                int i2 = i;
                long j3 = j;
                long j4 = j2;
                ((lpe) bzr.a.m().j("com/google/android/apps/miphone/aiai/autofill/settings/AutofillClearDataDelegate", "clearDataBetween", 35, "AutofillClearDataDelegate.java")).K("Clearing data from %s to %s for area: %d", dys.a(j3), dys.a(j4), Integer.valueOf(i2));
                return bzr.this.b.a(new eay(false, Optional.empty(), j3, j4));
            }
        }, this.c);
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
