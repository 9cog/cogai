package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fzk  reason: default package */
/* loaded from: classes.dex */
final class fzk extends ogp implements ofi {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzk(Object obj, int i) {
        super(0);
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.b != 0) {
            String format = String.format("[%s] labeling completed for l=[%s]", Arrays.copyOf(new Object[]{fzl.b, this.a.getClass().getSimpleName()}, 2));
            ogo.d(format, "format(...)");
            return format;
        }
        String format2 = String.format("[%s] Pecan pipeline (re)loaded with enabled labelers : [%s]", Arrays.copyOf(new Object[]{fzl.b, obr.aE(((fzl) this.a).d, ",", null, null, 0, null, fzj.a, 30)}, 2));
        ogo.d(format2, "format(...)");
        return format2;
    }
}
