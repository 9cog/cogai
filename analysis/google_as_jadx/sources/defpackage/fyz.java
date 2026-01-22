package defpackage;

import com.google.android.apps.miphone.aiai.pecan.pipelines.impl.ConversationTaskQueueImpl;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fyz  reason: default package */
/* loaded from: classes.dex */
public final class fyz extends ogp implements ofi {
    final /* synthetic */ fww a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyz(fww fwwVar) {
        super(0);
        this.a = fwwVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        String str = ConversationTaskQueueImpl.b;
        fww fwwVar = this.a;
        String format = String.format("d=[%s]", Arrays.copyOf(new Object[]{fye.f(fwwVar.a.a)}, 1));
        ogo.d(format, "format(...)");
        String format2 = String.format("p=[%s]", Arrays.copyOf(new Object[]{fye.f(fwwVar.b.toString())}, 1));
        ogo.d(format2, "format(...)");
        String format3 = String.format("s=[%s.%s]", Arrays.copyOf(new Object[]{fye.f(fwwVar.f.toString()), fye.f(fwwVar.h.toString())}, 2));
        ogo.d(format3, "format(...)");
        String format4 = String.format("c=[%d,%s]", Arrays.copyOf(new Object[]{Integer.valueOf(fwwVar.c.size()), obr.aE(fwwVar.c, ",", null, null, 0, null, fxv.a, 30)}, 2));
        ogo.d(format4, "format(...)");
        String format5 = String.format("%s,%s,%s,%s", Arrays.copyOf(new Object[]{format, format2, format3, format4}, 4));
        ogo.d(format5, "format(...)");
        String format6 = String.format("[%s] dispatched fragment request { %s }", Arrays.copyOf(new Object[]{str, format5}, 2));
        ogo.d(format6, "format(...)");
        return format6;
    }
}
