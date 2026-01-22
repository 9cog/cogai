package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: cuw  reason: default package */
/* loaded from: classes.dex */
final class cuw implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        ced cedVar = (ced) obj;
        ced cedVar2 = (ced) obj2;
        if (cedVar.a.equals(chz.MUSIC) && !cedVar2.a.equals(chz.MUSIC)) {
            return -1;
        }
        if (!cedVar.a.equals(chz.MUSIC) && cedVar2.a.equals(chz.MUSIC)) {
            return 1;
        }
        if (cedVar.e.isPresent() && cedVar2.e.isPresent()) {
            return Float.compare(((Float) cedVar2.e.get()).floatValue(), ((Float) cedVar.e.get()).floatValue());
        }
        return Float.compare(cedVar2.b, cedVar.b);
    }
}
