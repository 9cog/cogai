package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.screencontent.lens.processor.LensScreenProcessor;
import java.util.List;
/* compiled from: PG */
/* renamed from: get  reason: default package */
/* loaded from: classes.dex */
public final class get implements gcd {
    private static final lph b = flx.a;
    public final ftc a;
    private final Context c;
    private final bpq d;
    private final gdy e;
    private final gep f;
    private final hdy g;
    private final egz h;
    private final egr i;
    private final LensScreenProcessor j;
    private final ger k;
    private final ehd l;
    private final nvp m;
    private final fqf n;

    public get(Context context, hdy hdyVar, gdy gdyVar, ftc ftcVar, bpq bpqVar, nvp nvpVar, gep gepVar, egz egzVar, ehd ehdVar, egr egrVar, fqf fqfVar, LensScreenProcessor lensScreenProcessor, ger gerVar) {
        this.c = context;
        this.g = hdyVar;
        this.e = gdyVar;
        this.a = ftcVar;
        this.d = bpqVar;
        this.m = nvpVar;
        this.f = gepVar;
        this.h = egzVar;
        this.i = egrVar;
        this.n = fqfVar;
        this.l = ehdVar;
        this.j = lensScreenProcessor;
        this.k = gerVar;
    }

    @Override // defpackage.gcd
    public final int a() {
        return 0;
    }

    @Override // defpackage.gcd
    public final gdc b() {
        return gdc.SCREENSHOT_NOTIFICATION;
    }

    @Override // defpackage.gcd
    public final String c() {
        return "Screenshot";
    }

    @Override // defpackage.gcd
    public final List d() {
        return lgq.n(gdb.SCREEN_CONTENT, gdb.BITMAP);
    }

    @Override // defpackage.gcd
    public final List e() {
        if (!((gem) this.g.f()).a) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotScreenProcessorProvider", "getScreenProcessors", 80, "ScreenshotScreenProcessorProvider.java")).s("Screenshot smart actions are disabled; returning 0 screen processors");
            int i = lgq.d;
            return lmc.a;
        }
        lgq s = lgq.s(this.k, new gef(this.g, this.c.getPackageManager()), new gee(this.e), new gej(this.a), new gei(this.c, this.d, this.m, this.f, this.h, this.i, this.g), new gfa(this.l, this.i, this.n), this.j);
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotScreenProcessorProvider", "getScreenProcessors", 103, "ScreenshotScreenProcessorProvider.java")).t("Screenshot smart actions are enabled; returning %d screen processors", ((lmc) s).c);
        return s;
    }

    @Override // defpackage.gcd
    public final void f() {
        if (((gem) this.g.f()).a) {
            this.a.a();
        }
        this.g.g(new hel() { // from class: ges
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gem gemVar = (gem) obj2;
                if (((gem) obj).a) {
                    get.this.a.a();
                }
            }
        });
    }
}
