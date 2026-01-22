package com.google.android.gms.internal.play_billing;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public enum a {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);
    
    private static final m zzp;
    private final int zzr;

    static {
        a[] values;
        l lVar = new l();
        for (a aVar : values()) {
            lVar.a(Integer.valueOf(aVar.zzr), aVar);
        }
        zzp = lVar.b();
    }

    a(int i10) {
        this.zzr = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a g(int i10) {
        m mVar = zzp;
        Integer valueOf = Integer.valueOf(i10);
        return !mVar.containsKey(valueOf) ? RESPONSE_CODE_UNSPECIFIED : (a) mVar.get(valueOf);
    }
}
