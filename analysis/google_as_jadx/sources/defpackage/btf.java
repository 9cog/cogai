package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.service.attention.AttentionService;
import com.google.android.apps.miphone.aiai.attention.service.AiAiAttentionService;
/* compiled from: PG */
/* renamed from: btf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class btf implements btp {
    public final /* synthetic */ AiAiAttentionService a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ btf(AiAiAttentionService aiAiAttentionService, Object obj, int i) {
        this.c = i;
        this.a = aiAiAttentionService;
        this.b = obj;
    }

    @Override // defpackage.btp
    public final void a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                btz btzVar = (btz) obj;
                Object obj2 = this.b;
                AiAiAttentionService aiAiAttentionService = this.a;
                if (btzVar != null) {
                    try {
                        btzVar.f(new btv(aiAiAttentionService, (AttentionService.AttentionCallback) obj2));
                        return;
                    } catch (RemoteException e) {
                        ((lpe) ((lpe) ((lpe) AiAiAttentionService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onCheckAttention", 'x', "AiAiAttentionService.java")).s("Failed to check attention.");
                        ((AttentionService.AttentionCallback) obj2).onFailure(2);
                        return;
                    }
                }
                ((AttentionService.AttentionCallback) obj2).onFailure(2);
                return;
            }
            btz btzVar2 = (btz) obj;
            Object obj3 = this.b;
            AiAiAttentionService aiAiAttentionService2 = this.a;
            if (btzVar2 != null) {
                try {
                    btzVar2.e(new btv(aiAiAttentionService2, (AttentionService.AttentionCallback) obj3));
                    return;
                } catch (RemoteException e2) {
                    ((lpe) ((lpe) ((lpe) AiAiAttentionService.a.h()).i(e2)).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onCancelAttentionCheck", (char) 139, "AiAiAttentionService.java")).s("Failed to cancel attention check.");
                    ((AttentionService.AttentionCallback) obj3).onFailure(2);
                    return;
                }
            }
            ((AttentionService.AttentionCallback) obj3).onFailure(3);
            return;
        }
        bub bubVar = (bub) obj;
        Object obj4 = this.b;
        AiAiAttentionService aiAiAttentionService3 = this.a;
        if (bubVar == null) {
            ((AttentionService.ProximityUpdateCallback) obj4).onProximityUpdate(10.0d);
            return;
        }
        try {
            ((lpe) ((lpe) AiAiAttentionService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onStartProximityUpdates", 171, "AiAiAttentionService.java")).s("Start proximity updates.");
            bua buaVar = new bua(aiAiAttentionService3, (AttentionService.ProximityUpdateCallback) obj4);
            Parcel a = bubVar.a();
            bjq.e(a, buaVar);
            bubVar.d(1, a);
        } catch (RemoteException e3) {
            ((lpe) ((lpe) ((lpe) AiAiAttentionService.a.h()).i(e3)).j("com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService", "onStartProximityUpdates", (char) 174, "AiAiAttentionService.java")).s("Failed to start proximity detection.");
            ((AttentionService.ProximityUpdateCallback) obj4).onProximityUpdate(10.0d);
        }
    }
}
