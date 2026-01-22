package defpackage;

import android.app.ActivityManager;
import j$.util.Optional;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ekm  reason: default package */
/* loaded from: classes.dex */
public final class ekm implements ekd {
    public static final lph a = fly.a;
    public final ActivityManager b;
    private final Executor c;

    public ekm(ActivityManager activityManager, Executor executor) {
        this.b = activityManager;
        this.c = executor;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return mgb.N(new lzb() { // from class: ekl
            @Override // defpackage.lzb
            public final man a() {
                ((lpe) ((lpe) ekm.a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/AllAreasClearDataDelegate", "clearAllData", 66, "AllAreasClearDataDelegate.java")).s("Deleting all data from the app");
                ekm.this.b.clearApplicationUserData();
                return mgb.I(true);
            }
        }, this.c);
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return mgb.I(true);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        return a.j(i);
    }
}
