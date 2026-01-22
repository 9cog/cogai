package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lku  reason: default package */
/* loaded from: classes.dex */
final class lku extends lno {
    final /* synthetic */ kza a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lku(Iterator it, kza kzaVar) {
        super(it);
        this.a = kzaVar;
    }

    @Override // defpackage.lno
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return new lgi(obj, ((lng) this.a).a(obj));
    }
}
