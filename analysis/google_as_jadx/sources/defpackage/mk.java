package defpackage;

import android.view.View;
import android.view.Window;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mk  reason: default package */
/* loaded from: classes.dex */
public final class mk implements View.OnClickListener {
    final es a;
    final /* synthetic */ mm b;

    public mk(mm mmVar) {
        this.b = mmVar;
        this.a = new es(mmVar.a.getContext(), mmVar.c);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mm mmVar = this.b;
        Window.Callback callback = mmVar.d;
        if (callback != null && mmVar.e) {
            callback.onMenuItemSelected(0, this.a);
        }
    }
}
