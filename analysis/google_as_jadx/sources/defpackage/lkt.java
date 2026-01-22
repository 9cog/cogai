package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lkt  reason: default package */
/* loaded from: classes.dex */
final class lkt extends lno {
    public lkt(Iterator it) {
        super(it);
    }

    @Override // defpackage.lno
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return ((Map.Entry) obj).getValue();
    }
}
