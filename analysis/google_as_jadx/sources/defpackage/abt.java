package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: abt  reason: default package */
/* loaded from: classes.dex */
public final class abt implements aba {
    private final aby a;

    public abt(aby abyVar) {
        this.a = abyVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        if (aaxVar == aax.ON_CREATE) {
            abcVar.J().d(this);
            this.a.b();
            return;
        }
        Objects.toString(aaxVar);
        throw new IllegalStateException("Next event must be ON_CREATE, it was ".concat(aaxVar.toString()));
    }
}
