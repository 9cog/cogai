package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: gpc  reason: default package */
/* loaded from: classes.dex */
public final class gpc extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() > 5) {
            return true;
        }
        return false;
    }
}
