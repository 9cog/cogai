package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.service.attention.AttentionService;
import com.google.android.apps.miphone.aiai.attention.service.AiAiAttentionService;
/* compiled from: PG */
/* renamed from: bua  reason: default package */
/* loaded from: classes.dex */
public final class bua extends bjp implements IInterface {
    final /* synthetic */ AiAiAttentionService a;
    private final AttentionService.ProximityUpdateCallback b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bua(AiAiAttentionService aiAiAttentionService, AttentionService.ProximityUpdateCallback proximityUpdateCallback) {
        super("com.google.android.apps.miphone.aiai.attention.service.IProximityDetectCallback");
        this.a = aiAiAttentionService;
        this.b = proximityUpdateCallback;
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            double readDouble = parcel.readDouble();
            bjq.b(parcel);
            this.a.f.f();
            this.b.onProximityUpdate(readDouble);
            return true;
        }
        return false;
    }

    public bua() {
        super("com.google.android.apps.miphone.aiai.attention.service.IProximityDetectCallback");
    }
}
