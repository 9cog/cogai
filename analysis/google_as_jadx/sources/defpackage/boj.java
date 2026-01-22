package defpackage;

import java.util.Comparator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: boj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class boj implements Comparator {
    private final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            bol bolVar = bol.d;
            return boh.a.compare((boh) ((Map.Entry) obj).getValue(), (boh) ((Map.Entry) obj2).getValue());
        }
        bol bolVar2 = bol.d;
        return boh.a.compare((boh) ((Map.Entry) obj).getValue(), (boh) ((Map.Entry) obj2).getValue());
    }
}
