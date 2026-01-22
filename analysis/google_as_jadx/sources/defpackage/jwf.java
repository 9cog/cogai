package defpackage;
/* compiled from: PG */
/* renamed from: jwf  reason: default package */
/* loaded from: classes.dex */
public final class jwf implements jwh {
    private final /* synthetic */ int a;

    public jwf(int i) {
        this.a = i;
    }

    @Override // defpackage.jwh
    public final void a(jwz jwzVar) {
        if (this.a != 0) {
            if (jwzVar instanceof jwx) {
                ((jwx) jwzVar).a();
            }
        } else if (jwzVar instanceof jwv) {
            ((jwv) jwzVar).a();
        }
    }
}
