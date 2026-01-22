package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class n4 extends RuntimeException {
    public n4(m3 m3Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final q2 a() {
        return new q2(getMessage());
    }
}
