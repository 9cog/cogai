package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fse  reason: default package */
/* loaded from: classes.dex */
public final class fse {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public String e;
    public boolean f;
    public String g;
    public boolean h;
    public String i;
    public int j;

    public fse() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 == 0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fse(Bundle bundle) {
        if (bundle.containsKey("userInteraction")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("userInteraction");
            if (bundle2 == null) {
                this.j = 0;
            } else {
                int K = dor.K(bundle2.getInt("value"));
                this.j = K;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("overviewSessionId")) {
            this.b = true;
            this.c = bundle.getString("overviewSessionId");
        } else {
            this.b = false;
        }
        if (bundle.containsKey("taskSnapshotSessionId")) {
            this.d = true;
            this.e = bundle.getString("taskSnapshotSessionId");
        } else {
            this.d = false;
        }
        if (bundle.containsKey("taskAppComponentName")) {
            this.f = true;
            this.g = bundle.getString("taskAppComponentName");
        } else {
            this.f = false;
        }
        if (!bundle.containsKey("interactionSessionId")) {
            this.h = false;
            return;
        }
        this.h = true;
        this.i = bundle.getString("interactionSessionId");
    }
}
