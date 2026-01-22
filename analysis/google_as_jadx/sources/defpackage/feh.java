package defpackage;

import android.os.Process;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: feh  reason: default package */
/* loaded from: classes.dex */
public final class feh extends ogp implements ofi {
    final /* synthetic */ fei a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feh(fei feiVar) {
        super(0);
        this.a = feiVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        lgq lgqVar = ewd.i;
        ArrayList arrayList = new ArrayList();
        lnr listIterator = lgqVar.listIterator();
        while (listIterator.hasNext()) {
            fei feiVar = this.a;
            String str = (String) listIterator.next();
            ogo.b(str);
            ewi c = feiVar.a.c(str, Process.myUserHandle().getIdentifier(), 0.0f);
            if (c != null) {
                arrayList.add(c);
            }
        }
        return obr.as(arrayList);
    }
}
