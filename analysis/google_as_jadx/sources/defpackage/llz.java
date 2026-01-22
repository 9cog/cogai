package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: llz  reason: default package */
/* loaded from: classes.dex */
final class llz implements Serializable {
    final llu a;
    final lfi b;

    public llz(llu lluVar, lfi lfiVar) {
        this.a = lluVar;
        this.b = lfiVar;
    }

    private Object readResolve() {
        return new lma(this.a, this.b);
    }
}
