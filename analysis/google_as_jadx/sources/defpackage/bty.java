package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: bty  reason: default package */
/* loaded from: classes.dex */
public final class bty extends bjp implements btz {
    final /* synthetic */ AttentionCheckService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bty(AttentionCheckService attentionCheckService) {
        super("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckService");
        this.a = attentionCheckService;
    }

    @Override // defpackage.btz
    public final void e(btw btwVar) {
        bdy bdyVar = new bdy(btwVar, (byte[]) null);
        ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCancelAttentionCheck", 515, "AttentionCheckService.java")).s("onCancelAttentionCheck");
        this.a.e(bdyVar, 3);
    }

    @Override // defpackage.btz
    public final void f(btw btwVar) {
        final bdy bdyVar = new bdy(btwVar, (byte[]) null);
        final AttentionCheckService attentionCheckService = this.a;
        attentionCheckService.c = (bsx) attentionCheckService.b.f();
        ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 249, "AttentionCheckService.java")).v("AttentionCheckService.onCheckAttention with config:\n%s", attentionCheckService.c);
        attentionCheckService.z = bdyVar;
        if (!attentionCheckService.c.d) {
            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 253, "AttentionCheckService.java")).s("Attention check is disabled by config");
            bdyVar.a(2);
            return;
        }
        attentionCheckService.i.b(ehc.ATTENTION);
        if (tx.b(attentionCheckService, "android.permission.CAMERA") != 0) {
            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 263, "AttentionCheckService.java")).s("Attention service does not have sufficient permissions to fulfill the request");
            bdyVar.a(6);
            return;
        }
        final long millis = hnd.L().toMillis();
        bsx bsxVar = attentionCheckService.c;
        int i = bsxVar.n;
        long j = i;
        if (millis - attentionCheckService.q < j) {
            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 276, "AttentionCheckService.java")).x("Attention check done less than %s milliseconds ago! Returning cached value. %s", i, attentionCheckService.r);
            bdyVar.b(attentionCheckService.r, attentionCheckService.q);
        } else if (!attentionCheckService.o && millis - attentionCheckService.p >= j) {
            attentionCheckService.p = millis;
            attentionCheckService.o = true;
            attentionCheckService.u = new btm();
            if (bsxVar.f || bsxVar.g || bsxVar.h) {
                attentionCheckService.h = (bta) attentionCheckService.g.a();
            }
            if (attentionCheckService.c.f && attentionCheckService.h != null) {
                ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 300, "AttentionCheckService.java")).s("proximitySensorEnabled");
                attentionCheckService.h.d(new pac(attentionCheckService));
            }
            if (attentionCheckService.h != null) {
                if (attentionCheckService.c.g) {
                    ((lpe) AttentionCheckService.a.l().j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 312, "AttentionCheckService.java")).s("accelSensorEnabled");
                }
                if (attentionCheckService.c.h) {
                    ((lpe) AttentionCheckService.a.l().j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 315, "AttentionCheckService.java")).s("accelSensorCollectionEnabled");
                }
                bsx bsxVar2 = attentionCheckService.c;
                if (bsxVar2.g || bsxVar2.h) {
                    long millis2 = hnd.L().toMillis() - attentionCheckService.s;
                    if (millis2 > attentionCheckService.c.j && attentionCheckService.t > 0) {
                        ((lpe) ((lpe) ((lpe) AttentionCheckService.a.f()).g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 322, "AttentionCheckService.java")).B("Accel based extension has been triggering for %s ms, which is longer than allowed: %s ms", millis2, attentionCheckService.c.j);
                    } else {
                        attentionCheckService.h.c(new pac(attentionCheckService));
                    }
                }
            }
            attentionCheckService.v = attentionCheckService.j.d(new Runnable() { // from class: bth
                @Override // java.lang.Runnable
                public final void run() {
                    ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 343, "AttentionCheckService.java")).s("Trying to open the camera");
                    AttentionCheckService attentionCheckService2 = AttentionCheckService.this;
                    ((hte) attentionCheckService2.e.a()).c(attentionCheckService2.n);
                    attentionCheckService2.x = 0;
                    attentionCheckService2.u.a = 0;
                    bdy bdyVar2 = bdyVar;
                    mar marVar = attentionCheckService2.j;
                    btk btkVar = new btk(attentionCheckService2, bdyVar2, 1);
                    bsx bsxVar3 = attentionCheckService2.c;
                    attentionCheckService2.w = marVar.d(btkVar, bsxVar3.o + bsxVar3.c, TimeUnit.MILLISECONDS);
                    ((htn) attentionCheckService2.d.a()).b(attentionCheckService2.m, new btl(attentionCheckService2, millis, bdyVar2));
                }
            }, attentionCheckService.c.e, TimeUnit.MILLISECONDS);
        } else {
            bdyVar.a(3);
        }
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        btw btwVar = null;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback");
                if (queryLocalInterface instanceof btw) {
                    btwVar = (btw) queryLocalInterface;
                } else {
                    btwVar = new btu(readStrongBinder);
                }
            }
            bjq.b(parcel);
            e(btwVar);
        } else {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback");
                if (queryLocalInterface2 instanceof btw) {
                    btwVar = (btw) queryLocalInterface2;
                } else {
                    btwVar = new btu(readStrongBinder2);
                }
            }
            bjq.b(parcel);
            f(btwVar);
        }
        return true;
    }

    public bty() {
        super("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckService");
    }
}
