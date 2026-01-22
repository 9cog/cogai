package defpackage;

import android.provider.DeviceConfig;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eer  reason: default package */
/* loaded from: classes.dex */
public final class eer extends ogp implements ofi {
    final /* synthetic */ hfc a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eer(hfc hfcVar, int i) {
        super(0);
        this.b = i;
        this.a = hfcVar;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.b != 0) {
            String str = hej.DEVICE_PERSONALIZATION_SERVICES.e;
            heb hebVar = (heb) this.a;
            return Boolean.valueOf(DeviceConfig.getBoolean(str, hebVar.a, hebVar.b.booleanValue()));
        }
        String str2 = hej.DEVICE_PERSONALIZATION_SERVICES.e;
        hee heeVar = (hee) this.a;
        return Integer.valueOf(DeviceConfig.getInt(str2, heeVar.a, heeVar.b.intValue()));
    }
}
