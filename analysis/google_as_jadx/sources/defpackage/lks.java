package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lks  reason: default package */
/* loaded from: classes.dex */
final class lks extends lno {
    public lks(Iterator it) {
        super(it);
    }

    @Override // defpackage.lno
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return ((Map.Entry) obj).getKey();
    }
}
