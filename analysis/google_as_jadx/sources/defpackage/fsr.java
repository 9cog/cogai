package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsr  reason: default package */
/* loaded from: classes.dex */
public final class fsr {
    public boolean a;
    public boolean b;

    public fsr() {
    }

    public fsr(Bundle bundle) {
        if (bundle.containsKey("containsPendingIntents")) {
            this.a = bundle.getBoolean("containsPendingIntents");
        }
        if (bundle.containsKey("containsBitmaps")) {
            this.b = bundle.getBoolean("containsBitmaps");
        }
    }
}
