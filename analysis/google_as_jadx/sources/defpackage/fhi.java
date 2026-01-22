package defpackage;

import j$.time.Instant;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: fhi  reason: default package */
/* loaded from: classes.dex */
public final class fhi implements gcb {
    private static final lph b = fli.a;
    public final eyu a;
    private final ExecutorService c;

    public fhi(eyu eyuVar, ExecutorService executorService) {
        this.a = eyuVar;
        this.c = executorService;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ gcc a() {
        return gbs.b();
    }

    @Override // defpackage.gcb
    public final /* synthetic */ String b() {
        return gbs.a(this);
    }

    @Override // defpackage.gcb
    public final lgq d(final gca gcaVar) {
        if (gcaVar.f != null && !hgz.ay(gcaVar.i) && gcaVar.n != null) {
            this.c.execute(new Runnable() { // from class: fhh
                @Override // java.lang.Runnable
                public final void run() {
                    gca gcaVar2 = gcaVar;
                    fhi.this.a.e(new fhf(gcaVar2.f, gcaVar2.i, gcaVar2.n.getIdentifier(), Instant.now()));
                }
            });
            int i = lgq.d;
            return lmc.a;
        }
        ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/echo/screenshotmanager/impl/ScreenshotManagerImpl", "suggestSelections", 46, "ScreenshotManagerImpl.java")).s("Screenshot notification missing expected fields");
        int i2 = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq f(nzn nznVar, fnq fnqVar, gca gcaVar, foo fooVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ void c(egz egzVar, foc focVar) {
    }
}
