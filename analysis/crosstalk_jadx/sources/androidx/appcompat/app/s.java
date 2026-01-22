package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
/* loaded from: classes.dex */
final class s {
    private static androidx.core.os.j a(androidx.core.os.j jVar, androidx.core.os.j jVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < jVar.g() + jVar2.g()) {
            Locale d10 = i10 < jVar.g() ? jVar.d(i10) : jVar2.d(i10 - jVar.g());
            if (d10 != null) {
                linkedHashSet.add(d10);
            }
            i10++;
        }
        return androidx.core.os.j.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.j b(androidx.core.os.j jVar, androidx.core.os.j jVar2) {
        return (jVar == null || jVar.f()) ? androidx.core.os.j.e() : a(jVar, jVar2);
    }
}
