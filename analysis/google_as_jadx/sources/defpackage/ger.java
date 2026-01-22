package defpackage;

import android.content.ComponentName;
import android.net.Uri;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ger  reason: default package */
/* loaded from: classes.dex */
public final class ger implements gcb {
    private static final lph a = flx.a;
    private final lhz b;

    public ger(Set set) {
        this.b = lhz.G(set);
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
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        Uri uri = gcaVar.f;
        int size = this.b.size();
        if (uri != null && gcaVar.a != null) {
            if (size <= 0) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotProcessor", "parseContents", 45, "ScreenshotProcessor.java")).s("ScreenshotProcessor: no screenshot listeners exist.");
                int i = lgq.d;
                return lmc.a;
            }
            new ComponentName(gcaVar.i, gcaVar.j);
            gcaVar.n.getIdentifier();
            fni fniVar = gcaVar.b.b;
            String str = null;
            if ((fniVar.b & 1) != 0 && !fniVar.c.isEmpty()) {
                str = gcaVar.b.b.c;
            }
            lph lphVar = a;
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotProcessor", "parseContents", 58, "ScreenshotProcessor.java")).v("--ScreenshotProcessor#parseContents: input locusId, %s", str);
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotProcessor", "parseContents", 71, "ScreenshotProcessor.java")).t("ScreenshotProcessor: parseContents notifying %d listeners...", size);
            lnq it = this.b.iterator();
            while (it.hasNext()) {
                gdx gdxVar = (gdx) it.next();
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotProcessor", "parseContents", 76, "ScreenshotProcessor.java")).v("ScreenshotProcessor: parseContents notifying %s listener...", gdxVar.getClass().getSimpleName());
                gdxVar.a();
            }
            int i2 = lgq.d;
            return lmc.a;
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotProcessor", "parseContents", 41, "ScreenshotProcessor.java")).s("ScreenshotProcessor: parseContents screenshot bitmap is not valid");
        int i3 = lgq.d;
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
