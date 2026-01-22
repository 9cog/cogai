package defpackage;

import java.util.Comparator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: eel  reason: default package */
/* loaded from: classes.dex */
public final class eel implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return obr.n((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
    }
}
