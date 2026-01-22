package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: fwq  reason: default package */
/* loaded from: classes.dex */
public final class fwq implements jad {
    public static final lph a;
    public static final String b;
    public final dqc c;
    public final dqd d;
    private final Set e;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        b = "fwq";
    }

    public fwq(iys iysVar, jay jayVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "policy");
        this.e = obr.aW(new Class[]{dqc.class, dqd.class});
        lph lphVar = a;
        this.c = (dqc) iysVar.b(new iyx(dqc.class, this, jayVar), fye.c(lphVar, "SenderIdentityReader"));
        this.d = (dqd) iysVar.b(new iyx(dqd.class, this, jayVar), fye.c(lphVar, "SenderIdentityWriter"));
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.e;
    }
}
