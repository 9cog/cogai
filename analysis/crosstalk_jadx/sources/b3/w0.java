package b3;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import b3.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w0 extends n3.e {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ c f5692b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c cVar, Looper looper) {
        super(looper);
        this.f5692b = cVar;
    }

    private static final void a(Message message) {
        x0 x0Var = (x0) message.obj;
        x0Var.b();
        x0Var.e();
    }

    private static final boolean b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c.a aVar;
        c.a aVar2;
        y2.a aVar3;
        y2.a aVar4;
        boolean z9;
        if (this.f5692b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !this.f5692b.s()) || message.what == 5)) && !this.f5692b.c()) {
            a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            this.f5692b.f5562z = new y2.a(message.arg2);
            if (c.f0(this.f5692b)) {
                c cVar = this.f5692b;
                z9 = cVar.A;
                if (!z9) {
                    cVar.g0(3, null);
                    return;
                }
            }
            c cVar2 = this.f5692b;
            aVar4 = cVar2.f5562z;
            y2.a aVar5 = aVar4 != null ? cVar2.f5562z : new y2.a(8);
            this.f5692b.f5552p.b(aVar5);
            this.f5692b.K(aVar5);
        } else if (i11 == 5) {
            c cVar3 = this.f5692b;
            aVar3 = cVar3.f5562z;
            y2.a aVar6 = aVar3 != null ? cVar3.f5562z : new y2.a(8);
            this.f5692b.f5552p.b(aVar6);
            this.f5692b.K(aVar6);
        } else if (i11 == 3) {
            Object obj = message.obj;
            y2.a aVar7 = new y2.a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f5692b.f5552p.b(aVar7);
            this.f5692b.K(aVar7);
        } else if (i11 == 6) {
            this.f5692b.g0(5, null);
            c cVar4 = this.f5692b;
            aVar = cVar4.f5557u;
            if (aVar != null) {
                aVar2 = cVar4.f5557u;
                aVar2.j(message.arg2);
            }
            this.f5692b.L(message.arg2);
            c.e0(this.f5692b, 5, 1, null);
        } else if (i11 == 2 && !this.f5692b.g()) {
            a(message);
        } else if (b(message)) {
            ((x0) message.obj).c();
        } else {
            int i12 = message.what;
            Log.wtf("GmsClient", "Don't know how to handle message: " + i12, new Exception());
        }
    }
}
