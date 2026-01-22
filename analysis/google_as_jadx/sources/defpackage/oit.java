package defpackage;
/* compiled from: PG */
/* renamed from: oit  reason: default package */
/* loaded from: classes.dex */
public final class oit extends ogp implements oft {
    final /* synthetic */ String a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oit(int i) {
        super(1);
        this.b = i;
        this.a = "    ";
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
            String str = (String) obj;
            ogo.e(str, "line");
            return this.a.concat(String.valueOf(str));
        }
        String str2 = (String) obj;
        ogo.e(str2, "it");
        if (ogy.v(str2)) {
            int length = str2.length();
            String str3 = this.a;
            if (length < str3.length()) {
                return str3;
            }
            return str2;
        }
        return this.a.concat(String.valueOf(str2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oit(int i, byte[] bArr) {
        super(1);
        this.b = i;
        this.a = "";
    }
}
