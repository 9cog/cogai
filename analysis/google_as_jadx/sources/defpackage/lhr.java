package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lhr  reason: default package */
/* loaded from: classes.dex */
public final class lhr extends lij {
    private static final long serialVersionUID = 0;
    final /* synthetic */ lht a;

    public lhr(lht lhtVar) {
        this.a = lhtVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // defpackage.lij
    public final /* bridge */ /* synthetic */ Object a(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof llm) {
            llm llmVar = (llm) obj;
            if (llmVar.a() > 0 && this.a.a(llmVar.b()) == llmVar.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.b().size();
    }

    @Override // defpackage.lij, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lhs(this.a);
    }
}
