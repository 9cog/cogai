package defpackage;

import android.graphics.Rect;
import android.util.Range;
/* compiled from: PG */
/* renamed from: hti  reason: default package */
/* loaded from: classes.dex */
public final class hti {
    public final int a;
    private final Rect b;
    private final lgq c;
    private final Range d;
    private final Range e;
    private final lgq f;

    public hti() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hti) {
            hti htiVar = (hti) obj;
            Rect rect = this.b;
            if (rect != null ? rect.equals(htiVar.b) : htiVar.b == null) {
                lgq lgqVar = this.c;
                if (lgqVar != null ? hie.T(lgqVar, htiVar.c) : htiVar.c == null) {
                    Range range = this.d;
                    if (range != null ? range.equals(htiVar.d) : htiVar.d == null) {
                        Range range2 = this.e;
                        if (range2 != null ? range2.equals(htiVar.e) : htiVar.e == null) {
                            if (this.a == htiVar.a && hie.T(this.f, htiVar.f)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Rect rect = this.b;
        int i = 0;
        if (rect == null) {
            hashCode = 0;
        } else {
            hashCode = rect.hashCode();
        }
        lgq lgqVar = this.c;
        if (lgqVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = lgqVar.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        Range range = this.d;
        if (range == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = range.hashCode();
        }
        int i3 = ((((i2 * 1000003) ^ hashCode2) * 1000003) ^ hashCode3) * 1000003;
        Range range2 = this.e;
        if (range2 != null) {
            i = range2.hashCode();
        }
        return this.f.hashCode() ^ ((((i3 ^ i) * 1000003) ^ this.a) * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.f;
        Range range = this.e;
        Range range2 = this.d;
        lgq lgqVar2 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(lgqVar2);
        String valueOf3 = String.valueOf(range2);
        String valueOf4 = String.valueOf(range);
        String valueOf5 = String.valueOf(lgqVar);
        return "CameraSpecs{activePixelArraySize=" + valueOf + ", intrinsics=" + valueOf2 + ", exposureRangeNanos=" + valueOf3 + ", sensitivityRange=" + valueOf4 + ", sensorOrientation=" + this.a + ", availableAutoExposureFpsRanges=" + valueOf5 + "}";
    }

    public hti(Rect rect, lgq lgqVar, Range range, Range range2, int i, lgq lgqVar2) {
        this.b = rect;
        this.c = lgqVar;
        this.d = range;
        this.e = range2;
        this.a = i;
        this.f = lgqVar2;
    }
}
