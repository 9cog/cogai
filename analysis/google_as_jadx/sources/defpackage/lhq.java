package defpackage;

import j$.util.Objects;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lhq  reason: default package */
/* loaded from: classes.dex */
final class lhq extends lnq {
    int a;
    Object b;
    final /* synthetic */ Iterator c;

    public lhq(Iterator it) {
        this.c = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a <= 0 && !this.c.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        if (i <= 0) {
            llm llmVar = (llm) this.c.next();
            this.b = llmVar.b();
            i = llmVar.a();
        }
        this.a = i - 1;
        return Objects.requireNonNull(this.b);
    }
}
