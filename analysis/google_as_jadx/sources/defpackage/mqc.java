package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mqc  reason: default package */
/* loaded from: classes.dex */
final class mqc implements Iterator {
    final /* synthetic */ mqe a;
    private int b = -1;
    private boolean c;
    private Iterator d;

    public mqc(mqe mqeVar) {
        this.a = mqeVar;
    }

    private final Iterator a() {
        if (this.d == null) {
            this.d = this.a.c.entrySet().iterator();
        }
        return this.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.b + 1;
        mqe mqeVar = this.a;
        if (i < mqeVar.b) {
            return true;
        }
        if (!mqeVar.c.isEmpty() && a().hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.c = true;
        int i = this.b + 1;
        this.b = i;
        mqe mqeVar = this.a;
        if (i < mqeVar.b) {
            return (mqb) mqeVar.a[i];
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.c) {
            this.c = false;
            this.a.e();
            int i = this.b;
            mqe mqeVar = this.a;
            if (i < mqeVar.b) {
                this.b = i - 1;
                mqeVar.c(i);
                return;
            }
            a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
