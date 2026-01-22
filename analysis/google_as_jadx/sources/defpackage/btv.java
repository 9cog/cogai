package defpackage;

import android.os.Parcel;
import android.service.attention.AttentionService;
import com.google.android.apps.miphone.aiai.attention.service.AiAiAttentionService;
/* compiled from: PG */
/* renamed from: btv  reason: default package */
/* loaded from: classes.dex */
public final class btv extends bjp implements btw {
    final /* synthetic */ AiAiAttentionService a;
    private final AttentionService.AttentionCallback b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btv(AiAiAttentionService aiAiAttentionService, AttentionService.AttentionCallback attentionCallback) {
        super("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback");
        this.a = aiAiAttentionService;
        this.b = attentionCallback;
    }

    @Override // defpackage.btw
    public final void e(int i) {
        this.a.d.f();
        this.b.onFailure(i);
    }

    @Override // defpackage.btw
    public final void f(int i, long j) {
        this.a.d.f();
        this.b.onSuccess(i, j);
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int readInt = parcel.readInt();
            bjq.b(parcel);
            e(readInt);
        } else {
            int readInt2 = parcel.readInt();
            long readLong = parcel.readLong();
            bjq.b(parcel);
            f(readInt2, readLong);
        }
        return true;
    }

    public btv() {
        super("com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback");
    }
}
