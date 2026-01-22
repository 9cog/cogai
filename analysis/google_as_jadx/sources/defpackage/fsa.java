package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsa  reason: default package */
/* loaded from: classes.dex */
public final class fsa {
    public boolean a;
    public Object b;
    public boolean c;
    public String d;

    public fsa() {
    }

    public final void a(Object obj) {
        this.b = obj;
        this.a = true;
    }

    public fsa(Bundle bundle) {
        if (bundle.containsKey("screenshotFeedback")) {
            this.a = true;
            int i = bundle.getInt("screenshotFeedback#tag");
            if (i == 2) {
                Bundle bundle2 = bundle.getBundle("screenshotFeedback");
                if (bundle2 == null) {
                    this.b = null;
                } else {
                    this.b = new fsb(bundle2);
                }
            } else if (i != 3) {
                this.a = false;
            } else {
                Bundle bundle3 = bundle.getBundle("screenshotFeedback");
                if (bundle3 == null) {
                    this.b = null;
                } else {
                    this.b = new frz(bundle3);
                }
            }
        } else {
            this.a = false;
        }
        if (!bundle.containsKey("screenshotId")) {
            this.c = false;
            return;
        }
        this.c = true;
        this.d = bundle.getString("screenshotId");
    }
}
