package h8;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void a(Appendable appendable, T t9, y7.l<? super T, ? extends CharSequence> lVar) {
        CharSequence valueOf;
        kotlin.jvm.internal.k.e(appendable, "<this>");
        if (lVar != null) {
            t9 = (T) lVar.invoke(t9);
        } else {
            if (!(t9 == 0 ? true : t9 instanceof CharSequence)) {
                if (t9 instanceof Character) {
                    appendable.append(((Character) t9).charValue());
                    return;
                }
                valueOf = String.valueOf((Object) t9);
                appendable.append(valueOf);
            }
        }
        valueOf = (CharSequence) t9;
        appendable.append(valueOf);
    }
}
