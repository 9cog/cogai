package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fyt  reason: default package */
/* loaded from: classes.dex */
final class fyt extends ogp implements ofi {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyt(Object obj, int i) {
        super(0);
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    String format = String.format("[%s] ConversationEntities Parse Failed!, skip processing d=[%s]", Arrays.copyOf(new Object[]{fyw.a, fye.f(((fww) this.a).a.a)}, 2));
                    ogo.d(format, "format(...)");
                    return format;
                }
                String str = fyw.a;
                fww fwwVar = (fww) this.a;
                String format2 = String.format("[%s] fragment processing Starts: a=[%s] p=[%s] d=[%s].", Arrays.copyOf(new Object[]{str, fwwVar.h, fye.f(fwwVar.b.a), fye.f(((fww) this.a).a.a)}, 4));
                ogo.d(format2, "format(...)");
                return format2;
            }
            String format3 = String.format("[%s] fragments processed, dispatch completion event d=[%s].", Arrays.copyOf(new Object[]{fyw.a, fye.f(((fyk) this.a).a.a.a)}, 2));
            ogo.d(format3, "format(...)");
            return format3;
        }
        String format4 = String.format("[%s] - Conversation Processing Skipped: Chronicle not available. d=[%s]", Arrays.copyOf(new Object[]{fyw.a, fye.f(((fww) this.a).a.a)}, 2));
        ogo.d(format4, "format(...)");
        return format4;
    }
}
