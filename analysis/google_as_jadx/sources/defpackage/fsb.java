package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsb  reason: default package */
/* loaded from: classes.dex */
public final class fsb {
    public boolean a;
    public boolean b;
    public long c;
    public int d;
    public int e;

    public fsb() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        if (r0 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 == 0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fsb(Bundle bundle) {
        if (bundle.containsKey("op")) {
            this.a = true;
            Bundle bundle2 = bundle.getBundle("op");
            if (bundle2 == null) {
                this.d = 0;
            } else {
                int c = fss.c(bundle2.getInt("value"));
                this.d = c;
            }
            this.a = false;
        } else {
            this.a = false;
        }
        if (bundle.containsKey("status")) {
            this.b = true;
            Bundle bundle3 = bundle.getBundle("status");
            if (bundle3 == null) {
                this.e = 0;
            } else {
                int c2 = fss.c(bundle3.getInt("value"));
                this.e = c2;
            }
            this.b = false;
        } else {
            this.b = false;
        }
        if (bundle.containsKey("durationMs")) {
            this.c = bundle.getLong("durationMs");
        }
    }
}
