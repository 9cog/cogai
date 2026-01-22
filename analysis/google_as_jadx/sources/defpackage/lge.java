package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lge  reason: default package */
/* loaded from: classes.dex */
public abstract class lge extends lgy implements Map, j$.util.Map {
    private static final long serialVersionUID = 912559;

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public abstract lge a();

    @Override // defpackage.lgy
    public final /* bridge */ /* synthetic */ lgh bt() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.lgy, java.util.Map
    /* renamed from: f */
    public final lhz values() {
        return a().keySet();
    }

    @Override // defpackage.lgy
    public Object writeReplace() {
        return new lgd(this);
    }
}
