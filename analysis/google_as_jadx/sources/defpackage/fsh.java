package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsh  reason: default package */
/* loaded from: classes.dex */
public final class fsh {
    public int a;
    public int b;
    public int c;
    public int d;

    private fsh() {
    }

    public fsh(Bundle bundle) {
        if (bundle.containsKey("left")) {
            this.a = bundle.getInt("left");
        }
        if (bundle.containsKey("top")) {
            this.b = bundle.getInt("top");
        }
        if (bundle.containsKey("right")) {
            this.c = bundle.getInt("right");
        }
        if (bundle.containsKey("bottom")) {
            this.d = bundle.getInt("bottom");
        }
    }
}
