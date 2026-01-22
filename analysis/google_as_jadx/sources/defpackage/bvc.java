package defpackage;

import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bvc  reason: default package */
/* loaded from: classes.dex */
public final class bvc {
    public static final efu a = efu.a(Locale.ENGLISH);

    public static boolean a(bvh bvhVar, Set set, efu efuVar) {
        if (bvhVar.a) {
            if (set != null && !set.isEmpty()) {
                if (set.contains(efuVar.b()) || set.contains(efuVar.a)) {
                    return true;
                }
                return false;
            } else if (a.a.equals(efuVar.a)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }
}
