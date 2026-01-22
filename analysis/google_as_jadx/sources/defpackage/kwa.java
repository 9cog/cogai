package defpackage;

import java.util.UUID;
/* compiled from: PG */
/* renamed from: kwa  reason: default package */
/* loaded from: classes.dex */
public final class kwa extends kvk {
    public static final kwa a = new kwa();
    private static final UUID b = UUID.randomUUID();

    public kwa() {
        super("<skip trace>", b, kwf.a, kvr.e());
    }

    @Override // defpackage.kwl
    public final kwg i() {
        return kwf.a;
    }

    @Override // defpackage.kwl
    public final kwl l(String str, kwg kwgVar, nvp nvpVar) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // defpackage.kwl
    public final void j() {
    }

    @Override // defpackage.kwl
    public final void k() {
    }
}
