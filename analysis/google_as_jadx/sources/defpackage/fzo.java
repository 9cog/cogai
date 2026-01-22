package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fzo  reason: default package */
/* loaded from: classes.dex */
public final class fzo implements fym {
    public final ekz a;
    public final fvz b;
    private final fym c;

    public fzo(fvz fvzVar, ekz ekzVar, fym fymVar) {
        ogo.e(fvzVar, "configReader");
        ogo.e(ekzVar, "settingsReader");
        ogo.e(fymVar, "labelerProvider");
        this.b = fvzVar;
        this.a = ekzVar;
        this.c = fymVar;
    }

    @Override // defpackage.fym
    public final List a() {
        return this.c.a();
    }
}
