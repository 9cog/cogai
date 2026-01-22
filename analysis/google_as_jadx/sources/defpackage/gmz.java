package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: gmz  reason: default package */
/* loaded from: classes.dex */
public final class gmz extends LinkedHashMap {
    public gmz() {
        super(200);
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() > 200) {
            return true;
        }
        return false;
    }
}
