package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: chi  reason: default package */
/* loaded from: classes.dex */
public final class chi extends chc {
    private chq a;
    private chz b;
    private Locale c;
    private Optional d;
    private Optional e;

    public chi() {
        throw null;
    }

    @Override // defpackage.chc
    public final /* bridge */ /* synthetic */ void a(chq chqVar) {
        if (chqVar != null) {
            this.a = chqVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public final chj b() {
        chz chzVar;
        Locale locale;
        chq chqVar = this.a;
        if (chqVar != null && (chzVar = this.b) != null && (locale = this.c) != null) {
            return new chj(chqVar, chzVar, locale, this.d, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" type");
        }
        if (this.b == null) {
            sb.append(" label");
        }
        if (this.c == null) {
            sb.append(" language");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void c(Locale locale) {
        if (locale != null) {
            this.c = locale;
            return;
        }
        throw new NullPointerException("Null language");
    }

    public final void d(Optional optional) {
        if (optional != null) {
            this.d = optional;
            return;
        }
        throw new NullPointerException("Null secondaryLabel");
    }

    public final void e(Optional optional) {
        if (optional != null) {
            this.e = optional;
            return;
        }
        throw new NullPointerException("Null startTime");
    }

    public final void f(chz chzVar) {
        if (chzVar != null) {
            this.b = chzVar;
            return;
        }
        throw new NullPointerException("Null label");
    }

    public chi(byte[] bArr) {
        this.d = Optional.empty();
        this.e = Optional.empty();
    }
}
