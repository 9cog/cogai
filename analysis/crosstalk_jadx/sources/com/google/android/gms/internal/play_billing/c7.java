package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public abstract class c7 extends f7 implements d7 {
    public static d7 j(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        return queryLocalInterface instanceof d7 ? (d7) queryLocalInterface : new b7(iBinder);
    }
}
