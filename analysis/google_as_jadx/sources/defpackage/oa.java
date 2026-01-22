package defpackage;
/* compiled from: PG */
/* renamed from: oa  reason: default package */
/* loaded from: classes.dex */
public final class oa {
    public final int a;
    public final int b;
    public final Object c;

    public oa() {
        this.c = new oa[256];
        this.b = 0;
        this.a = 0;
    }

    public final int a(boolean z) {
        if (z) {
            return this.b;
        }
        return this.a;
    }

    public oa(int i, int i2) {
        this.c = null;
        this.b = i;
        int i3 = i2 & 7;
        this.a = i3 == 0 ? 8 : i3;
    }

    public oa(int i, int i2, oft oftVar) {
        this.a = i;
        this.b = i2;
        this.c = oftVar;
    }

    public oa(int i, String str, int i2) {
        this.b = i;
        this.c = str;
        this.a = i2;
    }
}
