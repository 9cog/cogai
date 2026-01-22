package defpackage;

import com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl.CIS;
/* compiled from: PG */
/* renamed from: ddk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ddk implements Runnable {
    public final /* synthetic */ CIS a;
    private final /* synthetic */ int b;

    public /* synthetic */ ddk(CIS cis, int i) {
        this.b = i;
        this.a = cis;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onDestroy", 168, "CIS.java")).s("CaptionsInCallService.onDestroy()");
            CIS cis = this.a;
            cis.d.clear();
            cis.e.clear();
            cis.g.c();
            return;
        }
        CIS cis2 = this.a;
        cis2.c = cis2.f.getPackageName();
        cis2.g.b();
    }
}
