package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ohz  reason: default package */
/* loaded from: classes.dex */
public final class ohz implements Iterator, ogz {
    final /* synthetic */ oia a;
    private Object b;
    private int c = -2;

    public ohz(oia oiaVar) {
        this.a = oiaVar;
    }

    private final void a() {
        Object a;
        int i;
        if (this.c == -2) {
            a = this.a.a.a();
        } else {
            oia oiaVar = this.a;
            Object obj = this.b;
            ogo.b(obj);
            a = oiaVar.b.a(obj);
        }
        this.b = a;
        if (a == null) {
            i = 0;
        } else {
            i = 1;
        }
        this.c = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < 0) {
            a();
        }
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c < 0) {
            a();
        }
        if (this.c != 0) {
            Object obj = this.b;
            ogo.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.c = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
