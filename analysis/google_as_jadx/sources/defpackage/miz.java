package defpackage;

import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: miz  reason: default package */
/* loaded from: classes.dex */
public final class miz implements Comparator {
    final /* synthetic */ mja a;

    public miz(mja mjaVar) {
        this.a = mjaVar;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return Float.compare(((Float) this.a.a.get((String) obj2)).floatValue(), ((Float) this.a.a.get((String) obj)).floatValue());
    }
}
