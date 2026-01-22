package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ogh  reason: default package */
/* loaded from: classes.dex */
public abstract class ogh implements Serializable, ohm {
    public static final Object b = ogg.a;
    private transient ohm a;
    protected final Object c;
    public final String d;
    public final String e;
    private final Class f;
    private final boolean g;

    /* JADX INFO: Access modifiers changed from: protected */
    public ogh(Object obj, Class cls, String str, String str2, boolean z) {
        this.c = obj;
        this.f = cls;
        this.d = str;
        this.e = str2;
        this.g = z;
    }

    public final ohm c() {
        ohm ohmVar = this.a;
        if (ohmVar == null) {
            f();
            this.a = this;
            return this;
        }
        return ohmVar;
    }

    public final oho d() {
        Class cls = this.f;
        if (cls == null) {
            return null;
        }
        if (this.g) {
            int i = ogx.a;
            return new ogq(cls);
        }
        int i2 = ogx.a;
        return new ogj(cls);
    }

    @Override // defpackage.ohm
    public final Object e() {
        throw null;
    }

    protected abstract void f();
}
