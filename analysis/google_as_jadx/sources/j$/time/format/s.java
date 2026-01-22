package j$.time.format;

import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.util.Calendar;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class s extends j {
    private char g;
    private int h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(char c, int i, int i2, int i3, int i4) {
        super(null, i2, i3, G.NOT_NEGATIVE, i4);
        this.g = c;
        this.h = i;
    }

    private j g(Locale locale) {
        j$.time.temporal.o i;
        G g;
        TemporalUnit temporalUnit = j$.time.temporal.t.h;
        Objects.requireNonNull(locale, "locale");
        Calendar calendar = Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry()));
        j$.time.temporal.t g2 = j$.time.temporal.t.g(j$.time.d.SUNDAY.e0(calendar.getFirstDayOfWeek() - 1), calendar.getMinimalDaysInFirstWeek());
        char c = this.g;
        if (c != 'W') {
            if (c != 'Y') {
                if (c != 'c' && c != 'e') {
                    if (c == 'w') {
                        i = g2.j();
                    } else {
                        throw new IllegalStateException("unreachable");
                    }
                } else {
                    i = g2.d();
                }
            } else {
                j$.time.temporal.o h = g2.h();
                int i2 = this.h;
                if (i2 == 2) {
                    return new p(h, p.h, this.e);
                }
                if (i2 < 4) {
                    g = G.NORMAL;
                } else {
                    g = G.EXCEEDS_PAD;
                }
                return new j(h, i2, 19, g, this.e);
            }
        } else {
            i = g2.i();
        }
        return new j(i, this.b, this.c, G.NOT_NEGATIVE, this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.format.j
    public final j e() {
        if (this.e == -1) {
            return this;
        }
        return new s(this.g, this.h, this.b, this.c, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.format.j
    public final j f(int i) {
        int i2 = this.b;
        int i3 = this.c;
        return new s(this.g, this.h, i2, i3, this.e + i);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        return g(zVar.c()).o(zVar, sb);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        return g(wVar.i()).r(wVar, charSequence, i);
    }

    @Override // j$.time.format.j
    public final String toString() {
        G g;
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        int i = this.h;
        char c = this.g;
        if (c == 'Y') {
            if (i == 1) {
                sb.append("WeekBasedYear");
            } else if (i == 2) {
                sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
            } else {
                sb.append("WeekBasedYear,");
                sb.append(i);
                sb.append(",19,");
                if (i < 4) {
                    g = G.NORMAL;
                } else {
                    g = G.EXCEEDS_PAD;
                }
                sb.append(g);
            }
        } else {
            if (c != 'W') {
                if (c != 'c' && c != 'e') {
                    if (c == 'w') {
                        sb.append("WeekOfWeekBasedYear");
                    }
                } else {
                    sb.append("DayOfWeek");
                }
            } else {
                sb.append("WeekOfMonth");
            }
            sb.append(",");
            sb.append(i);
        }
        sb.append(")");
        return sb.toString();
    }
}
