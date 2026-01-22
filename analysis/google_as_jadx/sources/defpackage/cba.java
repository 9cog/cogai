package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: cba  reason: default package */
/* loaded from: classes.dex */
final class cba extends LinkedHashMap {
    private final int a = 50;

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() > this.a) {
            return true;
        }
        return false;
    }
}
