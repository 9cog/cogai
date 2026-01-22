package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: esa  reason: default package */
/* loaded from: classes.dex */
public final class esa extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esa(String str, int i, int i2) {
        super(1);
        this.c = i2;
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            ewl ewlVar = (ewl) obj;
            ogo.e(ewlVar, "it");
            return Boolean.valueOf(ewlVar.c(this.a, this.b));
        }
        ewl ewlVar2 = (ewl) obj;
        ogo.e(ewlVar2, "it");
        return Boolean.valueOf(ewlVar2.c(this.a, this.b));
    }
}
