package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fqs  reason: default package */
/* loaded from: classes.dex */
public final class fqs extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() > 50) {
            return true;
        }
        return false;
    }
}
