package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: igd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class igd implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ izc b;
    private final /* synthetic */ int c;

    public /* synthetic */ igd(izc izcVar, String str, int i) {
        this.c = i;
        this.b = izcVar;
        this.a = str;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Map, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.c != 0) {
            return Boolean.valueOf(this.b.d.containsKey(this.a));
        }
        return kzi.g((man) this.b.d.get(this.a));
    }
}
