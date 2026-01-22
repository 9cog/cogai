package defpackage;

import android.os.Bundle;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: koi  reason: default package */
/* loaded from: classes.dex */
public final class koi extends vu {
    final /* synthetic */ kon a;

    public koi(kon konVar) {
        this.a = konVar;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        super.c(view, xqVar);
        xqVar.g(1048576);
        xqVar.a.setDismissable(true);
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (i == 1048576) {
            this.a.d(3);
            return true;
        }
        return super.i(view, i, bundle);
    }
}
