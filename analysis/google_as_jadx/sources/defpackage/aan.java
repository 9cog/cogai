package defpackage;

import java.lang.reflect.Method;
/* compiled from: PG */
@Deprecated
/* renamed from: aan  reason: default package */
/* loaded from: classes.dex */
final class aan {
    final int a;
    final Method b;

    public aan(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aan)) {
            return false;
        }
        aan aanVar = (aan) obj;
        if (this.a == aanVar.a && this.b.getName().equals(aanVar.b.getName())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b.getName().hashCode();
    }
}
