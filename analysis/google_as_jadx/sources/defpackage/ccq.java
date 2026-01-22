package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService;
/* compiled from: PG */
/* renamed from: ccq  reason: default package */
/* loaded from: classes.dex */
public abstract class ccq extends Service implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: d */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            CaptionsOnboardingService captionsOnboardingService = (CaptionsOnboardingService) this;
            bkb bkbVar = (bkb) bh();
            bkc bkcVar = bkbVar.e;
            captionsOnboardingService.d = new dla((dle) bkcVar.cz.a(), new ndp(), (cji) bkcVar.ay.a());
            captionsOnboardingService.b = (eqg) bkbVar.e.cb.a();
            captionsOnboardingService.c = (cot) bkbVar.e.aJ.a();
        }
        super.onCreate();
    }
}
