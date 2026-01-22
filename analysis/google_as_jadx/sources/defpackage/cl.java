package defpackage;

import android.os.Message;
import android.view.View;
/* compiled from: PG */
/* renamed from: cl  reason: default package */
/* loaded from: classes.dex */
final class cl implements View.OnClickListener {
    final /* synthetic */ cs a;

    public cl(cs csVar) {
        this.a = csVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        Message message4;
        cs csVar = this.a;
        if (view == csVar.j && (message4 = csVar.l) != null) {
            message = Message.obtain(message4);
        } else if (view == csVar.m && (message3 = csVar.o) != null) {
            message = Message.obtain(message3);
        } else if (view == csVar.p && (message2 = csVar.r) != null) {
            message = Message.obtain(message2);
        } else {
            message = null;
        }
        if (message != null) {
            message.sendToTarget();
        }
        cs csVar2 = this.a;
        csVar2.I.obtainMessage(1, csVar2.b).sendToTarget();
    }
}
