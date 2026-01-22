package defpackage;

import android.graphics.Rect;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hal  reason: default package */
/* loaded from: classes.dex */
public final class hal {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final Rect e;
    public final hdg f;
    private final hdg g;

    public hal() {
        throw null;
    }

    public final ham a() {
        return new ham(this.g, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hal) {
            hal halVar = (hal) obj;
            if (this.f.equals(halVar.f) && this.g.equals(halVar.g) && this.a == halVar.a && this.b == halVar.b && this.c == halVar.c && this.d == halVar.d && this.e.equals(halVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.f.hashCode() ^ 1000003) * 1000003) ^ this.g.hashCode();
        Rect rect = this.e;
        return ((this.d ^ (((((((hashCode * 1000003) ^ this.a) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003)) * 1000003) ^ rect.hashCode();
    }

    public final String toString() {
        Rect rect = this.e;
        hdg hdgVar = this.g;
        String obj = this.f.toString();
        String obj2 = hdgVar.toString();
        String obj3 = rect.toString();
        return "TextNodeFeatures{self=" + obj + ", rootNode=" + obj2 + ", viewSplitLine=" + this.a + ", depth=" + this.b + ", depthToFullWidth=" + this.c + ", textSize=" + this.d + ", boundingBox=" + obj3 + "}";
    }

    public hal(hdg hdgVar, hdg hdgVar2, int i, int i2, int i3, int i4, Rect rect) {
        if (hdgVar == null) {
            throw new NullPointerException("Null self");
        }
        this.f = hdgVar;
        if (hdgVar2 != null) {
            this.g = hdgVar2;
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = rect;
            return;
        }
        throw new NullPointerException("Null rootNode");
    }
}
