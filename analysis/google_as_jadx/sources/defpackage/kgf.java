package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: kgf  reason: default package */
/* loaded from: classes.dex */
final class kgf extends ClickableSpan {
    final /* synthetic */ String a;
    final /* synthetic */ kgg b;

    public kgf(kgg kggVar, String str) {
        this.a = str;
        this.b = kggVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.b.ah(new Intent("android.intent.action.VIEW", Uri.parse(this.a)));
    }
}
