package defpackage;

import android.content.res.Configuration;
/* compiled from: PG */
/* renamed from: any  reason: default package */
/* loaded from: classes.dex */
public final class any {
    public final ama a;
    public final aol b;
    private final Configuration c;
    private final float d;

    public any(ama amaVar, aol aolVar, Configuration configuration, float f) {
        ogo.e(configuration, "configuration");
        this.a = amaVar;
        this.b = aolVar;
        this.c = configuration;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof any)) {
            return false;
        }
        any anyVar = (any) obj;
        if (ogo.i(this.a, anyVar.a) && ogo.i(this.b, anyVar.b) && ogo.i(this.c, anyVar.c) && Float.compare(this.d, anyVar.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d);
    }

    public final String toString() {
        return "ParentContainerInfo(windowBounds=" + this.a + ", windowLayoutInfo=" + this.b + ", configuration=" + this.c + ", density=" + this.d + ')';
    }
}
