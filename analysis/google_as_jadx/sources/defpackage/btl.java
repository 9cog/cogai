package defpackage;

import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: btl  reason: default package */
/* loaded from: classes.dex */
public final class btl {
    final /* synthetic */ long a;
    final /* synthetic */ AttentionCheckService b;
    final /* synthetic */ bdy c;

    public btl(AttentionCheckService attentionCheckService, long j, bdy bdyVar) {
        this.a = j;
        this.c = bdyVar;
        this.b = attentionCheckService;
    }

    public final void a(hth hthVar) {
        String str;
        Object ae;
        int i;
        int i2;
        AttentionCheckService attentionCheckService = this.b;
        if (!attentionCheckService.o) {
            attentionCheckService.a();
            return;
        }
        long millis = hnd.L().toMillis() - this.a;
        AttentionCheckService attentionCheckService2 = this.b;
        if (millis > attentionCheckService2.c.o) {
            attentionCheckService2.e(this.c, 5);
            return;
        }
        mrk a = ((hte) attentionCheckService2.e.a()).a(hthVar.a);
        boolean d = ((hte) this.b.e.a()).d(a);
        btm btmVar = this.b.u;
        int i3 = btmVar.a;
        if (i3 < 0) {
            i3 = 0;
        }
        btmVar.a = i3 + 1;
        if (btmVar.b >= 0 && a != null && a.b.size() != 0) {
            btmVar.b++;
            Iterator it = a.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mrj mrjVar = (mrj) it.next();
                mnx mnxVar = mrm.b;
                mrjVar.c(mnxVar);
                Object k = mrjVar.i.k(mnxVar.d);
                if (k == null) {
                    ae = mnxVar.b;
                } else {
                    ae = mnxVar.ae(k);
                }
                mrl mrlVar = ((mrm) ae).c;
                if (mrlVar == null) {
                    mrlVar = mrl.a;
                }
                mrp mrpVar = mrlVar.b;
                if (mrpVar == null) {
                    mrpVar = mrp.a;
                }
                if ((mrpVar.b & 1) != 0) {
                    btmVar.j = mrjVar;
                    btmVar.k = btmVar.a;
                    btmVar.l = a.b.size();
                    btmVar.e++;
                    btmVar.f += d ? 1 : 0;
                    btmVar.g = Math.round(mrjVar.g);
                    mrg mrgVar = mrjVar.b;
                    if (mrgVar == null) {
                        mrgVar = mrg.a;
                    }
                    btmVar.h = Math.abs(Math.round(mrgVar.d - mrgVar.b));
                    btmVar.i = Math.abs(Math.round(mrgVar.e - mrgVar.c));
                    for (mri mriVar : mrjVar.c) {
                        int i4 = mriVar.b;
                        int O = mic.O(i4);
                        if (O != 0 && O == 1) {
                            int i5 = btmVar.c;
                            int E = a.E(mriVar.c);
                            if (E == 0 || E != 2) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            btmVar.c = i5 + i2;
                        }
                        int O2 = mic.O(i4);
                        if (O2 != 0 && O2 == 2) {
                            int i6 = btmVar.d;
                            int E2 = a.E(mriVar.c);
                            if (E2 == 0 || E2 != 2) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            btmVar.d = i6 + i;
                        }
                    }
                }
            }
        }
        AttentionCheckService attentionCheckService3 = this.b;
        attentionCheckService3.x++;
        int i7 = attentionCheckService3.c.b;
        lpe lpeVar = (lpe) AttentionCheckService.a.l().j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService$2", "onNewFrame", 388, "AttentionCheckService.java");
        Integer valueOf = Integer.valueOf(this.b.x);
        Integer valueOf2 = Integer.valueOf(i7);
        Boolean valueOf3 = Boolean.valueOf(d);
        if (a == null) {
            str = "(No face detected)";
        } else {
            str = "";
        }
        lpeVar.L("(%s out of %s) Attention on: %s %s", valueOf, valueOf2, valueOf3, str);
        if (!d && this.b.x <= i7) {
            return;
        }
        if (this.b.x > i7) {
            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService$2", "onNewFrame", 396, "AttentionCheckService.java")).t("Max frames per check reached: %s", this.b.x);
        }
        AttentionCheckService attentionCheckService4 = this.b;
        attentionCheckService4.t = 0;
        attentionCheckService4.f(this.c, d ? 1 : 0);
    }

    public final void b() {
        this.b.e(this.c, 4);
    }
}
