package defpackage;

import android.content.Context;
import android.view.View;
/* compiled from: PG */
/* renamed from: gk  reason: default package */
/* loaded from: classes.dex */
public final class gk extends fq {
    final /* synthetic */ gq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk(gq gqVar, Context context, ga gaVar, View view) {
        super(context, gaVar, view, false);
        this.d = gqVar;
        if (!gaVar.l.o()) {
            View view2 = gqVar.g;
            this.a = view2 == null ? (View) gqVar.f : view2;
        }
        e(gqVar.l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fq
    public final void c() {
        this.d.j = null;
        super.c();
    }
}
