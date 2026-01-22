package defpackage;
/* compiled from: PG */
/* renamed from: enc  reason: default package */
/* loaded from: classes.dex */
public final class enc extends ogp implements oft {
    final /* synthetic */ int a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enc(int i, int i2) {
        super(1);
        this.b = i2;
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
            ogo.e((String) obj, "it");
            return Integer.valueOf(this.a);
        }
        ogo.e((String) obj, "it");
        return Integer.valueOf(this.a);
    }
}
