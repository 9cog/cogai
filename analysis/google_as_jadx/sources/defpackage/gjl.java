package defpackage;
/* compiled from: PG */
/* renamed from: gjl  reason: default package */
/* loaded from: classes.dex */
public final class gjl {
    public String a;
    public int b;
    public mda c;
    public jni d;
    public boolean e;
    public boolean f;
    public boolean g;
    public byte h;

    public final void a(mda mdaVar) {
        if (mdaVar != null) {
            this.c = mdaVar;
            return;
        }
        throw new NullPointerException("Null downloadableLanguagePacksRaw");
    }

    public final void b(jni jniVar) {
        if (jniVar != null) {
            this.d = jniVar;
            return;
        }
        throw new NullPointerException("Null downloadableTrainingPlansConfig");
    }

    public final void c(boolean z) {
        this.f = z;
        this.h = (byte) (this.h | 4);
    }

    public final void d(int i) {
        this.b = i;
        this.h = (byte) (this.h | 1);
    }

    public final void e(boolean z) {
        this.g = z;
        this.h = (byte) (this.h | 8);
    }

    public final void f(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null superpacksManifestUrl");
    }

    public final void g(boolean z) {
        this.e = z;
        this.h = (byte) (this.h | 2);
    }
}
