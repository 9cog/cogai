package defpackage;
/* compiled from: PG */
/* renamed from: bkt  reason: default package */
/* loaded from: classes.dex */
public final class bkt {
    public boolean a;
    public String b;
    public int c;
    public lgq d;
    public String e;
    public float f;
    public float g;
    public byte h;

    public final void a(String str) {
        if (str != null) {
            this.e = str;
            return;
        }
        throw new NullPointerException("Null actionRankingType");
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.d = lgqVar;
            return;
        }
        throw new NullPointerException("Null actionRankingTypeByEntityType");
    }

    public final void c(boolean z) {
        this.a = z;
        this.h = (byte) (this.h | 1);
    }

    public final void d(float f) {
        this.g = f;
        this.h = (byte) (this.h | 8);
    }

    public final void e(float f) {
        this.f = f;
        this.h = (byte) (this.h | 4);
    }
}
