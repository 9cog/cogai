package defpackage;

import android.content.ComponentName;
/* compiled from: PG */
/* renamed from: bqu  reason: default package */
/* loaded from: classes.dex */
public final class bqu {
    public static final bqu a = a(new ComponentName("", ""), -1);
    public final ComponentName b;
    public final int c;

    public bqu() {
        throw null;
    }

    public static bqu a(ComponentName componentName, int i) {
        if (componentName != null) {
            return new bqu(componentName, i);
        }
        throw new NullPointerException("Null componentName");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqu) {
            bqu bquVar = (bqu) obj;
            if (this.b.equals(bquVar.b) && this.c == bquVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "TaskKey{componentName=" + valueOf + ", id=" + this.c + "}";
    }

    public bqu(ComponentName componentName, int i) {
        this.b = componentName;
        this.c = i;
    }
}
