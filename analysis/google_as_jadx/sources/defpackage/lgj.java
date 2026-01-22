package defpackage;

import java.io.Serializable;
import java.util.EnumSet;
/* compiled from: PG */
/* renamed from: lgj  reason: default package */
/* loaded from: classes.dex */
final class lgj implements Serializable {
    private static final long serialVersionUID = 0;
    final EnumSet a;

    public lgj(EnumSet enumSet) {
        this.a = enumSet;
    }

    Object readResolve() {
        return new lgk(this.a.clone());
    }
}
