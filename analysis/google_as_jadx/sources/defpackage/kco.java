package defpackage;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: kco  reason: default package */
/* loaded from: classes.dex */
public final class kco extends ClickableSpan {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;

    public kco(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        kcs kcsVar = new kcs();
        String str = this.b;
        if (str == null) {
            str = "https://www.google.com/policies/terms/";
        }
        kgj.n(this.a, str);
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        lzt e = lzt.e();
        mns createBuilder = muy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).b = a.G(2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Context context2 = this.a;
        ((muy) createBuilder.b).c = mic.K(5);
        e.d((muy) createBuilder.m(), kcsVar.b(), kcsVar.a(), context2);
    }
}
