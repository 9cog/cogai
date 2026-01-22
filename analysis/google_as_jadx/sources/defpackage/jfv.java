package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jfv  reason: default package */
/* loaded from: classes.dex */
public final class jfv {
    public final Map a;

    public jfv() {
        this((byte[]) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jfv) && ogo.i(this.a, ((jfv) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public jfv(Map map) {
        this.a = map;
    }

    public /* synthetic */ jfv(byte[] bArr) {
        this(new LinkedHashMap());
    }
}
