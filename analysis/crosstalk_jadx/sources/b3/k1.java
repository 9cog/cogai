package b3;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k1 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ l1 f5639a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ k1(l1 l1Var, j1 j1Var) {
        this.f5639a = l1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        int i10 = message.what;
        if (i10 == 0) {
            hashMap = this.f5639a.f5644f;
            synchronized (hashMap) {
                g1 g1Var = (g1) message.obj;
                hashMap2 = this.f5639a.f5644f;
                i1 i1Var = (i1) hashMap2.get(g1Var);
                if (i1Var != null && i1Var.i()) {
                    if (i1Var.j()) {
                        i1Var.g("GmsClientSupervisor");
                    }
                    hashMap3 = this.f5639a.f5644f;
                    hashMap3.remove(g1Var);
                }
            }
            return true;
        } else if (i10 != 1) {
            return false;
        } else {
            hashMap4 = this.f5639a.f5644f;
            synchronized (hashMap4) {
                g1 g1Var2 = (g1) message.obj;
                hashMap5 = this.f5639a.f5644f;
                i1 i1Var2 = (i1) hashMap5.get(g1Var2);
                if (i1Var2 != null && i1Var2.a() == 3) {
                    String valueOf = String.valueOf(g1Var2);
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + valueOf, new Exception());
                    ComponentName b10 = i1Var2.b();
                    if (b10 == null) {
                        b10 = g1Var2.a();
                    }
                    if (b10 == null) {
                        String c10 = g1Var2.c();
                        r.k(c10);
                        b10 = new ComponentName(c10, "unknown");
                    }
                    i1Var2.onServiceDisconnected(b10);
                }
            }
            return true;
        }
    }
}
