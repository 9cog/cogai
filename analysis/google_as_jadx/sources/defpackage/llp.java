package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: llp  reason: default package */
/* loaded from: classes.dex */
final class llp extends lmw {
    final /* synthetic */ ldp a;

    public llp() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof llm) {
            llm llmVar = (llm) obj;
            if (llmVar.a() > 0 && this.a.a(llmVar.b()) == llmVar.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof llm) {
            llm llmVar = (llm) obj;
            Object b = llmVar.b();
            int a = llmVar.a();
            if (a != 0) {
                return this.a.i(b, a);
            }
            return false;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.b();
    }

    public llp(ldp ldpVar) {
        this.a = ldpVar;
    }
}
