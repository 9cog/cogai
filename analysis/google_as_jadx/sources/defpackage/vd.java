package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: vd  reason: default package */
/* loaded from: classes.dex */
public final class vd implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ Context b;
    final /* synthetic */ vc c;
    final /* synthetic */ int d;

    public vd(String str, Context context, vc vcVar, int i) {
        this.a = str;
        this.b = context;
        this.c = vcVar;
        this.d = i;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Objects.requireNonNull(new Object[]{this.c}[0]));
        return vg.b(this.a, this.b, DesugarCollections.unmodifiableList(arrayList), this.d);
    }
}
