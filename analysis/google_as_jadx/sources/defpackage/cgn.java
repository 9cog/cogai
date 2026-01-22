package defpackage;

import android.view.View;
import com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService;
/* compiled from: PG */
/* renamed from: cgn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cgn implements View.OnClickListener {
    public final /* synthetic */ CaptionsActivationBoostService a;
    private final /* synthetic */ int b;

    public /* synthetic */ cgn(CaptionsActivationBoostService captionsActivationBoostService, int i) {
        this.b = i;
        this.a = captionsActivationBoostService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b != 0) {
            CaptionsActivationBoostService captionsActivationBoostService = this.a;
            captionsActivationBoostService.b.j();
            captionsActivationBoostService.d();
            captionsActivationBoostService.e.C(captionsActivationBoostService.a);
            return;
        }
        CaptionsActivationBoostService captionsActivationBoostService2 = this.a;
        captionsActivationBoostService2.d();
        captionsActivationBoostService2.f.ifPresent(new cgo(0));
        captionsActivationBoostService2.e.s();
    }
}
