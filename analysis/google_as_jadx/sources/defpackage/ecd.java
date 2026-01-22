package defpackage;
/* compiled from: PG */
/* renamed from: ecd  reason: default package */
/* loaded from: classes.dex */
public final class ecd extends hdv {
    public final hei a;

    public ecd(hei heiVar) {
        this.a = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        hij hijVar = new hij();
        hijVar.c(false);
        hijVar.c(hfc.c(this.a, ece.a).booleanValue());
        if (hijVar.b == 1) {
            return new eca(hijVar.a);
        }
        throw new IllegalStateException("Missing required properties: enableClipboardEntityTypeLogging");
    }
}
