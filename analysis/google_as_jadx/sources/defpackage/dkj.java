package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: dkj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dkj implements Runnable {
    public final /* synthetic */ dkk a;
    private final /* synthetic */ int b;

    public /* synthetic */ dkj(dkk dkkVar, int i) {
        this.b = i;
        this.a = dkkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        View view = this.a.e;
        if (i != 0) {
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (view != null) {
            view.setVisibility(8);
        }
    }
}
