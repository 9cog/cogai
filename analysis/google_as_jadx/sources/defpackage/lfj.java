package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lfj  reason: default package */
/* loaded from: classes.dex */
final class lfj implements Serializable {
    private static final long serialVersionUID = 0;
    private final lfi a;

    public lfj(lfi lfiVar) {
        this.a = lfiVar;
    }

    private Object readResolve() {
        return new lfk(this.a);
    }
}
