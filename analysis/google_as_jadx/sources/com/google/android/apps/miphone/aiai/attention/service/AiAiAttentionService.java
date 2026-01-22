package com.google.android.apps.miphone.aiai.attention.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.service.attention.AttentionService;
import com.google.android.apps.miphone.aiai.attention.service.AiAiAttentionService;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiAttentionService extends bts {
    public static final lph a = fkz.a;
    public Executor b;
    public mar c;
    public btr d;
    public mar e;
    public btr f;

    public final void onCancelAttentionCheck(AttentionService.AttentionCallback attentionCallback) {
        this.d.g(new btf(this, attentionCallback, 1));
    }

    public final void onCheckAttention(AttentionService.AttentionCallback attentionCallback) {
        this.d.b(new btf(this, attentionCallback, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bts
    public final void onCreate() {
        super.onCreate();
        this.d = new btr(this, "com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService", this.c, this.b, new btq() { // from class: bte
            @Override // defpackage.btq
            public final Object a(IBinder iBinder) {
                if (r1 != 0) {
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckService");
                    if (queryLocalInterface instanceof btz) {
                        return (btz) queryLocalInterface;
                    }
                    return new btx(iBinder);
                } else if (iBinder == null) {
                    return null;
                } else {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IProximityDetectService");
                    if (queryLocalInterface2 instanceof bub) {
                        return (bub) queryLocalInterface2;
                    }
                    return new bub(iBinder);
                }
            }
        });
        this.f = new btr(this, "com.google.android.apps.miphone.aiai.stellar.service.AmbientDetectionService", this.e, this.b, new btq() { // from class: bte
            @Override // defpackage.btq
            public final Object a(IBinder iBinder) {
                if (r1 != 0) {
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckService");
                    if (queryLocalInterface instanceof btz) {
                        return (btz) queryLocalInterface;
                    }
                    return new btx(iBinder);
                } else if (iBinder == null) {
                    return null;
                } else {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.attention.service.IProximityDetectService");
                    if (queryLocalInterface2 instanceof bub) {
                        return (bub) queryLocalInterface2;
                    }
                    return new bub(iBinder);
                }
            }
        });
    }

    public final void onDestroy() {
        this.d.h();
        this.f.h();
        super.onDestroy();
    }

    public final void onStartProximityUpdates(AttentionService.ProximityUpdateCallback proximityUpdateCallback) {
        this.f.b(new btf(this, proximityUpdateCallback, 0));
    }

    public final void onStopProximityUpdates() {
        this.f.g(new btp() { // from class: btg
            @Override // defpackage.btp
            public final void a(Object obj) {
                bub bubVar = (bub) obj;
                lph lphVar = AiAiAttentionService.a;
                if (bubVar == null) {
                    return;
                }
                try {
                    ((lpe) ((lpe) AiAiAttentionService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onStopProximityUpdates", 190, "AiAiAttentionService.java")).s("Stop proximity updates.");
                    bubVar.d(2, bubVar.a());
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) AiAiAttentionService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onStopProximityUpdates", (char) 193, "AiAiAttentionService.java")).s("Failed to stop proximity detection.");
                }
            }
        });
    }
}
