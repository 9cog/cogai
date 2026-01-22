package defpackage;

import android.content.Context;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: go  reason: default package */
/* loaded from: classes.dex */
public final class go extends fq {
    final /* synthetic */ gq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(gq gqVar, Context context, fg fgVar, View view) {
        super(context, fgVar, view, true);
        this.d = gqVar;
        this.b = 8388613;
        e(gqVar.l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fq
    public final void c() {
        fg fgVar = this.d.c;
        if (fgVar != null) {
            fgVar.close();
        }
        this.d.i = null;
        super.c();
    }
}
