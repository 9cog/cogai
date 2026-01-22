package defpackage;

import j$.util.Optional;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: bor  reason: default package */
/* loaded from: classes.dex */
public final class bor {
    public long a;
    public long b;
    public Optional c;
    public lgl d;
    public lgq e;
    public Optional f;
    public lgl g;
    public lgq h;
    public byte i;

    public bor() {
        throw null;
    }

    public final void a(bos bosVar) {
        ogo.e(bosVar, "resultCode");
        if (this.g == null) {
            int i = lgq.d;
            this.g = new lgl();
        }
        this.g.h(bosVar);
    }

    public final void b(boc bocVar) {
        String str;
        ogo.e(bocVar, "autofillContext");
        loq l = bot.a.l();
        String str2 = bocVar.a;
        l.v("[LocalRequestInfo$onAutofillContext] [RequestID: %s]", str2);
        StringBuilder sb = new StringBuilder();
        if (str2.length() > 6) {
            str2 = str2.substring(str2.length() - 6);
            ogo.d(str2, "substring(...)");
        }
        String format = String.format("id=%s", Arrays.copyOf(new Object[]{str2}, 1));
        ogo.d(format, "format(...)");
        sb.append(format);
        String format2 = String.format(", slot=%s", Arrays.copyOf(new Object[]{bocVar.d}, 1));
        ogo.d(format2, "format(...)");
        sb.append(format2);
        efu efuVar = bocVar.c;
        if (efuVar != null) {
            str = efuVar.b();
        } else {
            str = null;
        }
        String format3 = String.format(", lang=%s+[%s]", Arrays.copyOf(new Object[]{str, bocVar.g}, 2));
        ogo.d(format3, "format(...)");
        sb.append(format3);
        this.c = Optional.of(sb.toString());
    }

    public final Optional c() {
        if ((this.i & 1) == 0) {
            return Optional.empty();
        }
        return Optional.of(Long.valueOf(this.a));
    }

    public final void d(long j) {
        this.b = j;
        this.i = (byte) (this.i | 2);
    }

    public bor(byte[] bArr) {
        this.c = Optional.empty();
        this.f = Optional.empty();
    }
}
