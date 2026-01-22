package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.text.BreakIterator;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: djp  reason: default package */
/* loaded from: classes.dex */
public final class djp {
    public final Context a;
    public final djl b;
    private final dhx g;
    private final String i;
    private int j;
    public int e = 1;
    public boolean d = true;
    public int f = 1;
    public final ArrayDeque c = new ArrayDeque();
    private final BreakIterator h = BreakIterator.getWordInstance();

    public djp(Context context, djl djlVar, dhx dhxVar) {
        this.a = context;
        this.b = djlVar;
        this.g = dhxVar;
        this.i = context.getResources().getString(R.string.split_asr_caption_continuation);
    }

    public static String d(Context context) {
        return context.getString(R.string.call_prefix_ending);
    }

    public static String e(Context context) {
        return context.getString(R.string.call_prefix_beginning);
    }

    public static String f(Context context, chq chqVar, Optional optional) {
        int ordinal = chqVar.ordinal();
        if (ordinal != 3) {
            if (ordinal != 4) {
                return "";
            }
            return ws.t(context, (Locale) optional.orElse(Locale.US), R.string.call_user_typed_input_prefix);
        }
        return ws.t(context, (Locale) optional.orElse(Locale.US), R.string.call_system_message_prefix);
    }

    private static int i(BreakIterator breakIterator, String str) {
        int current = breakIterator.current();
        while (current != -1) {
            if (current >= str.length() || Character.isWhitespace(str.codePointAt(current))) {
                current = breakIterator.next();
            } else {
                return current;
            }
        }
        return -1;
    }

    private static int j(BreakIterator breakIterator, String str) {
        int next = breakIterator.next();
        while (next != -1 && next < str.length() && !Character.isWhitespace(str.codePointAt(next)) && !Character.isLetterOrDigit(str.codePointAt(next))) {
            next = breakIterator.next();
        }
        return next;
    }

    private final SpannableStringBuilder k() {
        return a(this.a.getString(R.string.call_turn_indicator_text));
    }

    private final chp l(chp chpVar) {
        return m(chpVar, "", false, false);
    }

    private final chp m(chp chpVar, String str, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(this.i);
            sb.append(' ');
        }
        sb.append(str);
        if (z2) {
            if (!laa.a(str)) {
                char charAt = str.charAt(str.length() - 1);
                if (!Character.isLetterOrDigit((int) charAt) && !Character.isWhitespace((int) charAt)) {
                    sb.append(' ');
                }
            }
            sb.append(this.i);
        }
        int i = chpVar.b;
        cho h = chu.h();
        h.f(i);
        h.d(chpVar.c);
        h.e(sb.toString());
        return h.b();
    }

    private static int n(chu chuVar) {
        int ordinal = chuVar.j().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return 3;
        }
        if (ordinal == 3) {
            return 5;
        }
        if (ordinal == 4) {
            return 2;
        }
        if (ordinal != 5) {
            return 1;
        }
        return 4;
    }

    public final SpannableStringBuilder a(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ws.n(this.b.g)), 0, str.length(), 33);
        return spannableStringBuilder;
    }

    public final chu b(chu chuVar) {
        chp l;
        boolean z;
        if (chuVar.j() == chq.TRANSCRIPTION) {
            chp chpVar = (chp) chuVar;
            if (chpVar.b == this.j && !this.c.isEmpty()) {
                String str = chpVar.a;
                this.h.setText(str);
                BreakIterator breakIterator = this.h;
                ArrayDeque arrayDeque = this.c;
                int first = breakIterator.first();
                Iterator it = arrayDeque.iterator();
                int i = 0;
                boolean z2 = false;
                int i2 = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    djo djoVar = (djo) it.next();
                    while (i3 < djoVar.a && first != -1) {
                        i2 = j(this.h, str);
                        first = i(this.h, str);
                        i3++;
                    }
                    if (i2 > i && i != -1) {
                        String substring = str.substring(i, i2);
                        if (first != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        l = m(chpVar, substring, z2, z);
                    } else {
                        l = l(chpVar);
                    }
                    this.b.v(djoVar.b, c(l, false));
                    i = first;
                    z2 = true;
                }
                if (i == -1) {
                    return l(chpVar);
                }
                return m(chpVar, str.substring(i), z2, false);
            }
        }
        return chuVar;
    }

    public final djh c(chu chuVar, boolean z) {
        boolean z2;
        SpannableStringBuilder spannableStringBuilder;
        chq j = chuVar.j();
        final Optional empty = Optional.empty();
        chq chqVar = chq.SYSTEM_MESSAGE;
        if (j == chqVar) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (j == chqVar || j == chq.USER_INPUT) {
            empty = Optional.of(((chb) chuVar).b());
        }
        if (j == chq.LOCAL_CALL_TURN_INDICATOR) {
            spannableStringBuilder = k();
        } else {
            boolean z3 = z & z2;
            String f = f(this.a, j, empty);
            if (z3 && !laa.a(f)) {
                spannableStringBuilder = new SpannableStringBuilder();
                String e = e(this.a);
                spannableStringBuilder.append((CharSequence) e);
                spannableStringBuilder.append((CharSequence) f);
                spannableStringBuilder.append((CharSequence) d(this.a));
                int length = e.length();
                spannableStringBuilder.setSpan(new StyleSpan(1), length, f.length() + length, 33);
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
        }
        spannableStringBuilder.append((CharSequence) this.g.b(chuVar));
        Optional empty2 = Optional.empty();
        if (j == chq.SYSTEM_MESSAGE || j == chq.USER_INPUT) {
            empty2 = Optional.of(((chb) chuVar).a());
        }
        final djg a = djh.a();
        a.a = spannableStringBuilder;
        if (j == chq.SYSTEM_MESSAGE) {
            empty.ifPresent(new Consumer() { // from class: djm
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Locale locale = (Locale) obj;
                    djg.this.b(empty);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        int ordinal = j.ordinal();
        if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
            if (ordinal != 3 && ordinal != 4) {
                if (ordinal == 5) {
                    a.d(17);
                } else {
                    throw new IllegalStateException(String.format(Locale.US, "Tried to create display component for unexpected type: %s", j));
                }
            } else {
                a.c(Optional.of(0));
                if (empty2 != null) {
                    a.b = empty2;
                    a.d(8388627);
                } else {
                    throw new NullPointerException("Null timestamp");
                }
            }
        } else {
            a.d(8388627);
        }
        return a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(chu chuVar) {
        boolean z;
        if (chuVar.j() != chq.CONTEXT_SWITCH) {
            if (this.e == 2 && chuVar.j() == chq.LOCAL_CALL_TURN_INDICATOR) {
                return;
            }
            if (this.f != n(chuVar)) {
                z = true;
            } else {
                z = false;
            }
            this.f = n(chuVar);
            djh c = c(b(chuVar), z);
            if (this.e == 2 && !this.d && z) {
                djl djlVar = this.b;
                djg a = djh.a();
                a.a = k();
                a.d(17);
                djlVar.f(a.a());
            }
            int f = this.b.f(c);
            if (chuVar.j() == chq.TRANSCRIPTION) {
                h((chp) chuVar, f);
            }
            this.d = false;
        }
    }

    public final void h(chp chpVar, int i) {
        if (chpVar.b != this.j) {
            this.c.clear();
            this.j = chpVar.b;
        }
        ArrayDeque arrayDeque = this.c;
        String str = chpVar.a;
        this.h.setText(str);
        int first = this.h.first();
        int i2 = 0;
        while (first != -1) {
            j(this.h, str);
            first = i(this.h, str);
            i2++;
        }
        arrayDeque.add(new djo(i2, i));
    }
}
