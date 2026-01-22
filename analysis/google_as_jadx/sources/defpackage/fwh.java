package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fwh  reason: default package */
/* loaded from: classes.dex */
final class fwh extends ogp implements ofi {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwh(String str, String str2, int i) {
        super(0);
        this.c = i;
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.c != 0) {
            String format = String.format("[%s][onConversationEntered] p=[%s] [%s]", Arrays.copyOf(new Object[]{fwi.a, fye.f(this.a), this.b}, 3));
            ogo.d(format, "format(...)");
            return format;
        }
        String format2 = String.format("[%s][onConversationExited] p=[%s] [%s]", Arrays.copyOf(new Object[]{fwi.a, fye.f(this.a), this.b}, 3));
        ogo.d(format2, "format(...)");
        return format2;
    }
}
