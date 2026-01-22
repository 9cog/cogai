package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gff  reason: default package */
/* loaded from: classes.dex */
public final class gff extends hdv {
    public final hei a;

    public gff(hei heiVar) {
        this.a = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        hij hijVar = new hij();
        hijVar.b(false);
        hijVar.b(hfc.c(this.a, gfg.a).booleanValue());
        if (hijVar.b == 1) {
            return new gfc(hijVar.a);
        }
        throw new IllegalStateException("Missing required properties: enableInternalSettings");
    }
}
