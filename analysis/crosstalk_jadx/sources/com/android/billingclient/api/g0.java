package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.b6;
import com.google.android.gms.internal.play_billing.j5;
import com.google.android.gms.internal.play_billing.k5;
import com.google.android.gms.internal.play_billing.n5;
import com.google.android.gms.internal.play_billing.o5;
import com.google.android.gms.internal.play_billing.q5;
import com.google.android.gms.internal.play_billing.u5;
import com.google.android.gms.internal.play_billing.y5;
import com.google.android.gms.internal.play_billing.z5;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class g0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f6061a = 0;

    static {
        com.google.android.gms.internal.play_billing.m mVar = h0.f6068a;
    }

    public static y5 a(String str) {
        return (y5) h0.f6068a.getOrDefault(str, y5.BROADCAST_ACTION_UNSPECIFIED);
    }

    public static k5 b(int i10, int i11, h hVar) {
        try {
            j5 G = k5.G();
            q5 G2 = u5.G();
            G2.q(hVar.b());
            G2.p(hVar.a());
            G2.r(i10);
            G.n(G2);
            G.q(i11);
            return (k5) G.i();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }

    public static k5 c(int i10, int i11, h hVar, String str) {
        try {
            q5 G = u5.G();
            G.q(hVar.b());
            G.p(hVar.a());
            G.r(i10);
            if (str != null) {
                G.n(str);
            }
            j5 G2 = k5.G();
            G2.n(G);
            G2.q(i11);
            return (k5) G2.i();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }

    public static o5 d(int i10) {
        try {
            n5 E = o5.E();
            E.p(i10);
            return (o5) E.i();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }

    public static b6 e(int i10, List list) {
        try {
            z5 J = b6.J();
            J.u(3);
            J.n(list);
            return (b6) J.i();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
