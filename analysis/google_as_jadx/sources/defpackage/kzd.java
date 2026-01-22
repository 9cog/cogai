package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kzd  reason: default package */
/* loaded from: classes.dex */
public final class kzd extends kze {
    final /* synthetic */ kze a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzd(kze kzeVar, kze kzeVar2) {
        super(kzeVar2);
        this.a = kzeVar;
    }

    @Override // defpackage.kze
    public final void a(Appendable appendable, Iterator it) {
        a.x(it, "parts");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                appendable.append(kze.e(next));
                break;
            }
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (next2 != null) {
                appendable.append(this.a.b);
                appendable.append(kze.e(next2));
            }
        }
    }
}
