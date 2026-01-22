package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: frz  reason: default package */
/* loaded from: classes.dex */
public final class frz {
    public boolean a;
    public String b;
    public boolean c;
    public boolean d;
    public fry e;

    public frz() {
    }

    public frz(Bundle bundle) {
        if (bundle.containsKey("actionType")) {
            this.a = true;
            this.b = bundle.getString("actionType");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("isSmartActions")) {
            this.c = bundle.getBoolean("isSmartActions");
        }
        if (!bundle.containsKey("quickShareInfo")) {
            this.d = false;
            return;
        }
        this.d = true;
        Bundle bundle2 = bundle.getBundle("quickShareInfo");
        if (bundle2 == null) {
            this.e = null;
        } else {
            this.e = new fry(bundle2);
        }
    }
}
