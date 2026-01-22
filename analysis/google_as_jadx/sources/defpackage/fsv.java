package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsv  reason: default package */
/* loaded from: classes.dex */
public final class fsv {
    public float a;
    public float b;
    public float c;
    public float d;

    public fsv() {
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putFloat("left", this.a);
        bundle.putFloat("top", this.b);
        bundle.putFloat("width", this.c);
        bundle.putFloat("height", this.d);
        return bundle;
    }

    public fsv(Bundle bundle) {
        if (bundle.containsKey("left")) {
            this.a = bundle.getFloat("left");
        }
        if (bundle.containsKey("top")) {
            this.b = bundle.getFloat("top");
        }
        if (bundle.containsKey("width")) {
            this.c = bundle.getFloat("width");
        }
        if (bundle.containsKey("height")) {
            this.d = bundle.getFloat("height");
        }
    }
}
