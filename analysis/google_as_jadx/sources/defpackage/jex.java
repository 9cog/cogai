package defpackage;
/* compiled from: PG */
/* renamed from: jex  reason: default package */
/* loaded from: classes.dex */
public final class jex implements jeu {
    private final agp a;

    public jex(agp agpVar) {
        this.a = agpVar;
    }

    @Override // defpackage.jeu
    public final Object a(oei oeiVar) {
        return wl.o(this.a, false, true, new jev(), oeiVar);
    }

    @Override // defpackage.jeu
    public final Object b(long j, long j2, oei oeiVar) {
        return wl.o(this.a, false, true, new jew(j, j2), oeiVar);
    }
}
