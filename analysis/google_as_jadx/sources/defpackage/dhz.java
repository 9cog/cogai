package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.EnumMap;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dhz  reason: default package */
/* loaded from: classes.dex */
public final class dhz implements dhx {
    private static final lph b = flc.a;
    public final osh a;
    private final Context c;

    public dhz(Context context, osh oshVar) {
        this.a = oshVar;
        this.c = context;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.dhx
    public final String a(chu chuVar, boolean z, boolean z2) {
        int ordinal = chuVar.j().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                return b(chuVar);
            }
            if (z2) {
                chj chjVar = (chj) chuVar;
                osh oshVar = this.a;
                chz chzVar = chjVar.a;
                Optional optional = chjVar.c;
                Locale locale = chjVar.b;
                String l = oshVar.l((EnumMap) oshVar.a, chzVar, locale);
                if (optional.isPresent()) {
                    return String.format(ws.t((Context) oshVar.e, locale, R.string.captions_ambient_sound_format_multiple), l, oshVar.l((EnumMap) oshVar.a, (chz) optional.get(), locale));
                }
                return String.format(((Context) oshVar.e).getString(R.string.captions_ambient_sound_format_single), l);
            }
            return "";
        }
        chp chpVar = (chp) chuVar;
        final StringBuilder sb = new StringBuilder(chpVar.a);
        final Locale locale2 = (Locale) chpVar.f.orElse(Locale.US);
        if (chpVar.f.isEmpty()) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/captions/ui/formatter/impl/CaptionsFormatterImpl", "expressiveCaptionFormat", 81, "CaptionsFormatterImpl.java")).s("expressiveCaptionFormat(): fallback locale to en-US");
        }
        if (z && chpVar.d.isPresent()) {
            ?? r9 = chpVar.d.get();
            int i = ((lmc) r9).c;
            for (int i2 = 0; i2 < i; i2++) {
                chd chdVar = (chd) r9.get(i2);
                if (chdVar.c == 2) {
                    int i3 = chdVar.a;
                    int i4 = chdVar.b;
                    sb.replace(i3, i4, sb.substring(i3, i4).toUpperCase(locale2));
                }
            }
        }
        if (z2) {
            chpVar.e.ifPresent(new Consumer() { // from class: dhy
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    String str;
                    lgq lgqVar = (lgq) obj;
                    int size = lgqVar.size() - 1;
                    while (size >= 0) {
                        dhz dhzVar = dhz.this;
                        Locale locale3 = locale2;
                        cht chtVar = (cht) lgqVar.get(size);
                        chz chzVar2 = chtVar.a;
                        boolean z3 = chtVar.c;
                        osh oshVar2 = dhzVar.a;
                        StringBuilder sb2 = new StringBuilder(oshVar2.m(chzVar2, locale3, z3));
                        while (true) {
                            size--;
                            if (size < 0 || ((cht) lgqVar.get(size)).b != chtVar.b) {
                                break;
                            }
                            sb2.insert(0, oshVar2.m(((cht) lgqVar.get(size)).a, locale3, ((cht) lgqVar.get(size)).c));
                        }
                        StringBuilder sb3 = sb;
                        int i5 = chtVar.b;
                        String str2 = " ";
                        if (i5 > 0 && sb3.charAt(i5 - 1) != ' ') {
                            str = " ";
                        } else {
                            str = "";
                        }
                        int i6 = chtVar.b;
                        int length = sb3.length();
                        int i7 = chtVar.b;
                        String obj2 = sb2.toString();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str);
                        sb4.append(obj2);
                        if (i6 == length) {
                            str2 = "";
                        }
                        sb4.append(str2);
                        sb3.insert(i7, sb4.toString());
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        return sb.toString();
    }

    @Override // defpackage.dhx
    public final String b(chu chuVar) {
        int ordinal = chuVar.j().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            return "";
                        }
                        return ((chs) chuVar).a;
                    }
                    return ((chl) chuVar).a;
                }
                chh chhVar = (chh) chuVar;
                if (chhVar.b().isPresent()) {
                    return ws.u(this.c, chhVar.e(), R.string.captions_recognition_full_format, chhVar.d(), chhVar.b().get());
                }
                return this.c.getResources().getString(R.string.captions_recognition_partial_format, chhVar.d());
            }
            chj chjVar = (chj) chuVar;
            osh oshVar = this.a;
            return oshVar.l((EnumMap) oshVar.d, chjVar.a, chjVar.b);
        }
        return ((chp) chuVar).a;
    }
}
