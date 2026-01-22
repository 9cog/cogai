package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class z6 extends f7 implements a7 {
    public z6() {
        super("com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.f7
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            g7.b(parcel);
            d((Bundle) g7.a(parcel, Bundle.CREATOR));
            return true;
        }
        return false;
    }
}
