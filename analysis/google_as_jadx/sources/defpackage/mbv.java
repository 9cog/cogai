package defpackage;

import android.os.IBinder;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: mbv  reason: default package */
/* loaded from: classes.dex */
public final class mbv implements lab {
    private final nju a;
    private final nkt b;
    private boolean c;

    public mbv(nju njuVar, nkt nktVar, abc abcVar) {
        this.a = njuVar;
        this.b = nktVar;
        nxl.p(abcVar.J(), njuVar);
    }

    @Override // defpackage.lab
    /* renamed from: b */
    public final synchronized IBinder a() {
        if (!this.c) {
            try {
                this.c = true;
                ((nxa) this.a).e();
            } catch (IOException e) {
                ((lnz) ((lnz) ((lnz) mbw.a.g()).i(e)).j("com/google/frameworks/client/data/android/binder/IoGrpcInterop$ServerLifecycle", "get", 76, "IoGrpcInterop.java")).v("Unable to start server %s", this.a);
            }
        }
        return this.b.a;
    }
}
