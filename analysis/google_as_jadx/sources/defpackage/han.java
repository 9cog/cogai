package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: han  reason: default package */
/* loaded from: classes.dex */
final class han {
    public final mft a;
    public final Rect b;

    public han() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof han) {
            han hanVar = (han) obj;
            if (this.a.equals(hanVar.a) && this.b.equals(hanVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        Rect rect = this.b;
        String obj = this.a.toString();
        String obj2 = rect.toString();
        return "ViewNodeLabel{viewType=" + obj + ", boundingBox=" + obj2 + "}";
    }

    public han(mft mftVar, Rect rect) {
        if (mftVar == null) {
            throw new NullPointerException("Null viewType");
        }
        this.a = mftVar;
        this.b = rect;
    }
}
