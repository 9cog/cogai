package defpackage;
/* compiled from: PG */
/* renamed from: civ  reason: default package */
/* loaded from: classes.dex */
public final class civ extends ciw {
    final /* synthetic */ ciw a;
    final /* synthetic */ ciw b;

    public civ(ciw ciwVar, ciw ciwVar2) {
        this.a = ciwVar;
        this.b = ciwVar2;
    }

    @Override // defpackage.ciw
    public final cix a() {
        cix a = this.a.a();
        if (a.a) {
            return a;
        }
        return this.b.a();
    }
}
