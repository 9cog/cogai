package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: llo  reason: default package */
/* loaded from: classes.dex */
public abstract class llo implements llm {
    public final boolean equals(Object obj) {
        if (obj instanceof llm) {
            llm llmVar = (llm) obj;
            if (a() == llmVar.a() && a.m(b(), llmVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object b = b();
        if (b == null) {
            hashCode = 0;
        } else {
            hashCode = b.hashCode();
        }
        return a() ^ hashCode;
    }

    public final String toString() {
        String valueOf = String.valueOf(b());
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}
