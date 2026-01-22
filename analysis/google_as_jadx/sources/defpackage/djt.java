package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: djt  reason: default package */
/* loaded from: classes.dex */
final class djt implements View.OnClickListener {
    final /* synthetic */ boolean a;
    final /* synthetic */ dju b;

    public djt(dju djuVar, boolean z) {
        this.a = z;
        this.b = djuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.a(this.a);
    }
}
