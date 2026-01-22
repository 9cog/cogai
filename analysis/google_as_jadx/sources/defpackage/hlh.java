package defpackage;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hlh  reason: default package */
/* loaded from: classes.dex */
public final class hlh extends hng {
    final /* synthetic */ hlo a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlh(hlo hloVar, Looper looper) {
        super(looper);
        this.a = hloVar;
    }

    private static final void a(Message message) {
        hli hliVar = (hli) message.obj;
        hliVar.b();
        hliVar.f();
    }

    private static final boolean b(Message message) {
        if (message.what == 2 || message.what == 1 || message.what == 7) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, hkn] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        if (this.a.m.get() != message.arg1) {
            if (b(message)) {
                a(message);
            }
        } else if ((message.what != 1 && message.what != 7 && message.what != 4 && message.what != 5) || this.a.g()) {
            PendingIntent pendingIntent = null;
            if (message.what == 4) {
                this.a.j = new his(message.arg2);
                hlo hloVar = this.a;
                if (!hloVar.k && !TextUtils.isEmpty(hloVar.r()) && !TextUtils.isEmpty(null)) {
                    try {
                        Class.forName(hloVar.r());
                        hlo hloVar2 = this.a;
                        if (!hloVar2.k) {
                            hloVar2.C(3, null);
                            return;
                        }
                    } catch (ClassNotFoundException unused) {
                    }
                }
                his hisVar = this.a.j;
                if (hisVar == null) {
                    hisVar = new his(8);
                }
                this.a.f.a(hisVar);
                System.currentTimeMillis();
            } else if (message.what == 5) {
                his hisVar2 = this.a.j;
                if (hisVar2 == null) {
                    hisVar2 = new his(8);
                }
                this.a.f.a(hisVar2);
                System.currentTimeMillis();
            } else if (message.what == 3) {
                if (message.obj instanceof PendingIntent) {
                    pendingIntent = (PendingIntent) message.obj;
                }
                this.a.f.a(new his(message.arg2, pendingIntent));
                System.currentTimeMillis();
            } else if (message.what == 6) {
                this.a.C(5, null);
                pac pacVar = this.a.q;
                if (pacVar != null) {
                    pacVar.a.a(message.arg2);
                }
                int i = message.arg2;
                System.currentTimeMillis();
                this.a.w(5, 1, null);
            } else if (message.what == 2 && !this.a.f()) {
                a(message);
            } else if (b(message)) {
                hli hliVar = (hli) message.obj;
                synchronized (hliVar) {
                    obj = hliVar.d;
                    if (hliVar.e) {
                        Log.w("GmsClient", bfn.c(hliVar, "Callback proxy ", " being reused. This is not safe."));
                    }
                }
                if (obj != null) {
                    hliVar.d();
                }
                synchronized (hliVar) {
                    hliVar.e = true;
                }
                hliVar.f();
            } else {
                int i2 = message.what;
                Log.wtf("GmsClient", "Don't know how to handle message: " + i2, new Exception());
            }
        } else {
            a(message);
        }
    }
}
