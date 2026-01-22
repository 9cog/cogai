package defpackage;

import android.provider.Settings;
/* compiled from: PG */
/* renamed from: cnz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cnz implements Runnable {
    public final /* synthetic */ coa a;
    private final /* synthetic */ int b;

    public /* synthetic */ cnz(coa coaVar, int i) {
        this.b = i;
        this.a = coaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            coa coaVar = this.a;
            if (cnw.b(coaVar.e)) {
                if (coaVar.d.w()) {
                    coaVar.D("android.permission.RECORD_AUDIO");
                    coaVar.d.q(false);
                    return;
                }
                return;
            } else if (!coaVar.d.w()) {
                coaVar.d.q(true);
                return;
            } else {
                return;
            }
        }
        coa coaVar2 = this.a;
        if (!Settings.canDrawOverlays(coaVar2.e)) {
            if (coaVar2.d.x()) {
                coaVar2.D("android.permission.SYSTEM_ALERT_WINDOW");
                coaVar2.d.r(false);
            }
        } else if (!coaVar2.d.x()) {
            coaVar2.d.r(true);
        }
    }
}
