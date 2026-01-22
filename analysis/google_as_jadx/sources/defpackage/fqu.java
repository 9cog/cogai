package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fqu  reason: default package */
/* loaded from: classes.dex */
final class fqu extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() > 20) {
            ((fqv) entry.getValue()).b();
        }
        if (size() > 20) {
            return true;
        }
        return false;
    }
}
