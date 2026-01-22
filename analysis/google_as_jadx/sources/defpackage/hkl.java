package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.internal.BasePendingResult;
/* compiled from: PG */
/* renamed from: hkl  reason: default package */
/* loaded from: classes.dex */
public final class hkl extends hng {
    public hkl() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                int i2 = message.what;
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i2, new Exception());
                return;
            }
            ((BasePendingResult) message.obj).D();
            return;
        }
        Pair pair = (Pair) message.obj;
        hjz hjzVar = (hjz) pair.first;
        hjy hjyVar = (hjy) pair.second;
        try {
            hjzVar.a();
        } catch (RuntimeException e) {
            BasePendingResult.A(hjyVar);
            throw e;
        }
    }

    public hkl(Looper looper) {
        super(looper);
    }
}
