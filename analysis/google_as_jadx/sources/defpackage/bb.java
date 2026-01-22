package defpackage;

import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bb  reason: default package */
/* loaded from: classes.dex */
public final class bb implements ba {
    final int a;
    final /* synthetic */ bd b;

    public bb(bd bdVar, int i) {
        this.b = bdVar;
        this.a = i;
    }

    @Override // defpackage.ba
    public final boolean h(ArrayList arrayList, ArrayList arrayList2) {
        return this.b.ae(arrayList, arrayList2, this.a, 1);
    }
}
