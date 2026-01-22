package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ltk  reason: default package */
/* loaded from: classes.dex */
final class ltk implements Serializable {
    private static final long serialVersionUID = 0;
    private final String a;
    private final int b;

    public ltk(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private Object readResolve() {
        return new ltl(this.a, this.b);
    }
}
