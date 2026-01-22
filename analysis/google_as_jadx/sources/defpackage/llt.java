package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: llt  reason: default package */
/* loaded from: classes.dex */
final class llt extends lls implements Serializable {
    static final lls a = new llt();
    private static final long serialVersionUID = 0;

    private llt() {
    }

    @Override // defpackage.lls, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        llu lluVar = (llu) obj;
        llu lluVar2 = (llu) obj2;
        return les.b.b(lluVar.b, lluVar2.b).b(lluVar.c, lluVar2.c).a();
    }
}
