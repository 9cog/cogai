package defpackage;

import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import j$.util.Optional;
import java.util.List;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: czh  reason: default package */
/* loaded from: classes.dex */
public final class czh implements oc {
    final /* synthetic */ czi a;

    public czh(czi cziVar) {
        this.a = cziVar;
    }

    @Override // defpackage.oc
    public final void a() {
        czi cziVar = this.a;
        if (!cziVar.L) {
            cziVar.L = true;
            Object bh = cziVar.bh();
            CaptionsSettingsActivity captionsSettingsActivity = (CaptionsSettingsActivity) cziVar;
            bjx bjxVar = (bjx) bh;
            captionsSettingsActivity.q = (cic) bjxVar.d.aK.a();
            captionsSettingsActivity.r = (cot) bjxVar.d.aJ.a();
            captionsSettingsActivity.s = (crk) bjxVar.d.aI.a();
            captionsSettingsActivity.t = (cji) bjxVar.d.ay.a();
            captionsSettingsActivity.u = (cnt) bjxVar.d.aE.a();
            captionsSettingsActivity.K = (bdy) bjxVar.d.aF.a();
            captionsSettingsActivity.v = (cpc) bjxVar.d.aA.a();
            captionsSettingsActivity.w = new czy((cji) bjxVar.d.ay.a(), (crk) bjxVar.d.aI.a(), (cnt) bjxVar.d.aE.a(), (cic) bjxVar.d.aK.a(), (cot) bjxVar.d.aJ.a(), (cly) bjxVar.d.aH.a(), Optional.of(bjxVar.c()), Optional.of(bjxVar.b()));
            captionsSettingsActivity.x = Optional.of(new bdy((cnt) bjxVar.d.aE.a(), (byte[]) null));
            captionsSettingsActivity.y = Optional.of(new ftc((cnt) bjxVar.d.aE.a()));
            captionsSettingsActivity.z = dxv.b();
            captionsSettingsActivity.A = Optional.empty();
            bkc bkcVar = bjxVar.d;
            final him himVar = new him(((ggp) bkcVar.e.a()).e(hej.DEVICE_PERSONALIZATION_SERVICES, (Executor) bkcVar.X.a()));
            hei heiVar = himVar.b;
            ((hen) heiVar).d.x(new hea() { // from class: hil
                @Override // defpackage.hea
                public final void a(List list) {
                    if (hfc.h(list, "PcsSurvey__")) {
                        him.this.d();
                    }
                }
            });
            captionsSettingsActivity.B = Optional.of(new ftc(himVar));
            captionsSettingsActivity.C = (cly) bjxVar.d.aH.a();
            captionsSettingsActivity.D = (eqg) bjxVar.d.cb.a();
        }
    }
}
