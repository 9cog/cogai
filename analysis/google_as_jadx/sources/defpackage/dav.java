package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dav  reason: default package */
/* loaded from: classes.dex */
public final class dav implements oc {
    final /* synthetic */ daw a;

    public dav(daw dawVar) {
        this.a = dawVar;
    }

    @Override // defpackage.oc
    public final void a() {
        daw dawVar = this.a;
        if (!dawVar.p) {
            dawVar.p = true;
            Object bh = dawVar.bh();
            TtsVoicesSelectionActivity ttsVoicesSelectionActivity = (TtsVoicesSelectionActivity) dawVar;
            bjx bjxVar = (bjx) bh;
            Context context = (Context) bjxVar.d.a.a();
            bkc bkcVar = bjxVar.d;
            mar b = dxk.b();
            clx clxVar = (clx) bkcVar.aG.a();
            dgk c = bjxVar.d.c();
            bdy bdyVar = (bdy) bjxVar.d.cC.a();
            bkc bkcVar2 = bjxVar.d;
            ttsVoicesSelectionActivity.q = new dbw(context, b, clxVar, c, bdyVar, new nzn(bkcVar2.F, bkcVar2.a, bkcVar2.cA, null, null));
            ttsVoicesSelectionActivity.r = (cnt) bjxVar.d.aE.a();
        }
    }
}
