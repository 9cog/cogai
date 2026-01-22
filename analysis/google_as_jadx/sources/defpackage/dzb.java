package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dzb  reason: default package */
/* loaded from: classes.dex */
public final class dzb {
    public man a;
    private Locale b;
    private lhz c;
    private Optional d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private byte j;

    public dzb() {
        throw null;
    }

    public final dzc a() {
        Locale locale;
        man manVar;
        lhz lhzVar;
        if (this.j == 31 && (locale = this.b) != null && (manVar = this.a) != null && (lhzVar = this.c) != null) {
            return new dzc(locale, manVar, lhzVar, this.d, this.e, this.f, this.g, this.h, this.i);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" initialLocale");
        }
        if (this.a == null) {
            sb.append(" availableOnDeviceLangIdLocalesAsync");
        }
        if (this.c == null) {
            sb.append(" allowedLangIdLocales");
        }
        if ((this.j & 1) == 0) {
            sb.append(" shouldEnableProfanityMask");
        }
        if ((this.j & 2) == 0) {
            sb.append(" shouldEnableLangId");
        }
        if ((this.j & 4) == 0) {
            sb.append(" shouldEnableDomainBiasing");
        }
        if ((this.j & 8) == 0) {
            sb.append(" shouldEnablePunctuation");
        }
        if ((this.j & 16) == 0) {
            sb.append(" shouldEnableWordTiming");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lhz lhzVar) {
        if (lhzVar != null) {
            this.c = lhzVar;
            return;
        }
        throw new NullPointerException("Null allowedLangIdLocales");
    }

    public final void c(Optional optional) {
        if (optional != null) {
            this.d = optional;
            return;
        }
        throw new NullPointerException("Null asrBiasingInfo");
    }

    public final void d(Locale locale) {
        if (locale != null) {
            this.b = locale;
            return;
        }
        throw new NullPointerException("Null initialLocale");
    }

    public final void e(boolean z) {
        this.g = z;
        this.j = (byte) (this.j | 4);
    }

    public final void f(boolean z) {
        this.f = z;
        this.j = (byte) (this.j | 2);
    }

    public final void g(boolean z) {
        this.e = z;
        this.j = (byte) (this.j | 1);
    }

    public final void h(boolean z) {
        this.h = z;
        this.j = (byte) (this.j | 8);
    }

    public final void i(boolean z) {
        this.i = z;
        this.j = (byte) (this.j | 16);
    }

    public dzb(byte[] bArr) {
        this.d = Optional.empty();
    }
}
