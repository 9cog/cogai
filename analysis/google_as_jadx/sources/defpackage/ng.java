package defpackage;

import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ng  reason: default package */
/* loaded from: classes.dex */
public final class ng extends ogp implements ofi {
    final /* synthetic */ ni a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(ni niVar, int i) {
        super(0);
        this.b = i;
        this.a = niVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        Bundle bundle;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                final nx nxVar = new nx(new nd(this.a, 2));
                boolean i2 = ogo.i(Looper.myLooper(), Looper.getMainLooper());
                final ni niVar = this.a;
                if (!i2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: nh
                        @Override // java.lang.Runnable
                        public final void run() {
                            ni.this.l(nxVar);
                        }
                    });
                } else {
                    niVar.l(nxVar);
                }
                return nxVar;
            }
            ni niVar2 = this.a;
            Application application = niVar2.getApplication();
            if (niVar2.getIntent() != null) {
                bundle = this.a.getIntent().getExtras();
            } else {
                bundle = null;
            }
            return new aca(application, this.a, bundle);
        }
        return new knb(this.a.n);
    }
}
