package defpackage;

import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: gef  reason: default package */
/* loaded from: classes.dex */
public final class gef implements gcb {
    static final dyt a = new dyu(dyv.class, "boarding_pass_validation_passed");
    public static final dyt b = new dyu(dyx.class, "boarding_pass_target_app_package_name");
    private static final lph c = flx.a;
    private final hdy d;
    private final PackageManager e;

    public gef(hdy hdyVar, PackageManager packageManager) {
        this.d = hdyVar;
        this.e = packageManager;
    }

    @Override // defpackage.gcb
    public final gcc a() {
        return new gcc(msg.SCREENSHOT_INTELLIGENCE_BOARDING_PASS_GATE_PARSE_CONTENTS, null);
    }

    @Override // defpackage.gcb
    public final String b() {
        return "BoardingPassGateScreenProcessor";
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        boolean z = false;
        if (!Boolean.TRUE.equals(gcaVar.m) || ((gem) this.d.f()).e) {
            if (((gem) this.d.f()).d) {
                nznVar.D(b, new dyx("com.google.android.gms"));
            } else if (((gem) this.d.f()).c) {
                try {
                    this.e.getPackageInfo("com.google.android.apps.walletnfcrel", 0);
                    nznVar.D(b, new dyx("com.google.android.apps.walletnfcrel"));
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            z = true;
        }
        ((lpe) c.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BoardingPassGateScreenProcessor", "parseContents", 54, "BoardingPassGateScreenProcessor.java")).v("--BoardingPassGateScreenProcessor#parseContents: validatedScreenshot = %b", Boolean.valueOf(z));
        if (z) {
            nznVar.D(a, dyv.a);
        }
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
