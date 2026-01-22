package defpackage;

import android.provider.Settings;
/* compiled from: PG */
/* renamed from: coq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class coq implements Runnable {
    public final /* synthetic */ cor a;
    private final /* synthetic */ int b;

    public /* synthetic */ coq(cor corVar, int i) {
        this.b = i;
        this.a = corVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            cor corVar = this.a;
            if (!Settings.canDrawOverlays(corVar.f)) {
                if (corVar.e.x()) {
                    corVar.D(5);
                    corVar.e.r(false);
                    return;
                }
                return;
            } else if (!corVar.e.x()) {
                corVar.e.r(true);
                return;
            } else {
                return;
            }
        }
        cor corVar2 = this.a;
        if (cnw.b(corVar2.f)) {
            if (corVar2.e.w()) {
                corVar2.D(3);
                corVar2.e.q(false);
            }
        } else if (!corVar2.e.w()) {
            corVar2.e.q(true);
        }
    }
}
