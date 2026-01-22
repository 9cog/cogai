package defpackage;

import android.hardware.display.DisplayManager;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dim  reason: default package */
/* loaded from: classes.dex */
public final class dim {
    public int a;
    public byte b;
    public Object c;
    public Object d;
    private int e;

    public dim() {
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [dil, java.lang.Object] */
    public final din a() {
        Object obj;
        ?? r1;
        if (this.b == 3 && (obj = this.c) != null && (r1 = this.d) != 0) {
            return new din((DisplayManager) obj, r1, this.a, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" displayManager");
        }
        if (this.d == null) {
            sb.append(" captionsDisplayChangeListener");
        }
        if ((this.b & 1) == 0) {
            sb.append(" displayId");
        }
        if ((this.b & 2) == 0) {
            sb.append(" nextDisplayId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.e = i;
        this.b = (byte) (this.b | 2);
    }

    public final cfd c() {
        Object obj;
        if (this.b == 3 && (obj = this.c) != null) {
            return new cfd(this.a, (chv) obj, this.e, (Optional) this.d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.b & 1) == 0) {
            sb.append(" clientUid");
        }
        if (this.c == null) {
            sb.append(" audioSource");
        }
        if ((this.b & 2) == 0) {
            sb.append(" initialVolume");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void d(chv chvVar) {
        if (chvVar != null) {
            this.c = chvVar;
            return;
        }
        throw new NullPointerException("Null audioSource");
    }

    public final void e(int i) {
        this.a = i;
        this.b = (byte) (this.b | 1);
    }

    public final void f(int i) {
        this.e = i;
        this.b = (byte) (this.b | 2);
    }

    public final void g(Optional optional) {
        if (optional != null) {
            this.d = optional;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public dim(din dinVar) {
        this.c = dinVar.a;
        this.d = dinVar.b;
        this.a = dinVar.c;
        this.e = dinVar.d;
        this.b = (byte) 3;
    }

    public dim(byte[] bArr, byte[] bArr2) {
        this.d = Optional.empty();
    }
}
