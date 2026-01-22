package defpackage;

import android.content.Context;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cor  reason: default package */
/* loaded from: classes.dex */
public final class cor implements cnt {
    public static final lph a = flc.a;
    public final nco b;
    public final ehd c;
    public final cpc d;
    public final cpd e;
    public final Context f;
    public final egq g;
    public final lgy h;
    public final fqf i;
    private final cji j;

    public cor(Context context, nco ncoVar, ehd ehdVar, cji cjiVar, cpc cpcVar, cpd cpdVar, fqf fqfVar, egq egqVar) {
        this.f = context;
        this.b = ncoVar;
        this.c = ehdVar;
        this.j = cjiVar;
        this.d = cpcVar;
        this.e = cpdVar;
        this.i = fqfVar;
        this.g = egqVar;
        lgu lguVar = new lgu();
        lguVar.h(context.getString(R.string.captions_settings_lang_id_switch_key), mry.SUGGEST_DETECTED_LANGUAGES);
        lguVar.h(context.getString(R.string.captions_settings_profanity_switch_key), mry.PROFANITY);
        lguVar.h(context.getString(R.string.captions_settings_sound_labels_switch_key), mry.SOUND_LABELS);
        lguVar.h(context.getString(R.string.captions_settings_icon_in_volume_switch_key), mry.VOLUME_CONTROL);
        lguVar.h(context.getString(R.string.captions_settings_enable_for_calls_key), mry.CAPTION_CALLS);
        lguVar.h(context.getString(R.string.captions_settings_enable_typed_input_for_calls_key), mry.TYPE_RESPONSES_DURING_CALLS);
        lguVar.h(context.getString(R.string.captions_settings_typing_voice_chooser_key), mry.VOICE_FOR_TYPED_RESPONSES);
        lguVar.h(context.getString(R.string.captions_settings_ec_effects_switch_key), mry.EXPRESSIVE_EFFECTS);
        lguVar.h(context.getString(R.string.captions_settings_emotion_intensity_switch_key), mry.EMOTION_INTENSITY);
        this.h = lguVar.b();
    }

    public static mns E(mry mryVar, int i) {
        mns createBuilder = bhy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bhy bhyVar = (bhy) mnzVar;
        bhyVar.c = mryVar.m;
        bhyVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bhy bhyVar2 = (bhy) createBuilder.b;
        bhyVar2.b |= 2;
        bhyVar2.d = i;
        return createBuilder;
    }

    public static mns G(int i, int i2) {
        mns createBuilder = bhv.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bhv bhvVar = (bhv) mnzVar;
        bhvVar.c = i - 1;
        bhvVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bhv bhvVar2 = (bhv) createBuilder.b;
        bhvVar2.d = i2 - 1;
        bhvVar2.b |= 2;
        return createBuilder;
    }

    public static mns H(int i) {
        mns createBuilder = bhw.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhw bhwVar = (bhw) createBuilder.b;
        bhwVar.c = i - 1;
        bhwVar.b |= 1;
        return createBuilder;
    }

    public static mns I(int i) {
        mns createBuilder = bih.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bih bihVar = (bih) createBuilder.b;
        bihVar.d = i - 1;
        bihVar.b |= 1;
        return createBuilder;
    }

    public static final int J(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return 6;
        }
        return 5;
    }

    private final void K(final Consumer consumer) {
        dwy.e(new Runnable() { // from class: cop
            @Override // java.lang.Runnable
            public final void run() {
                consumer.accept((egr) cor.this.b.a());
            }
        });
    }

    private static int L(crh crhVar) {
        chv chvVar = chv.AUDIO_SOURCE_MEDIA;
        int ordinal = crhVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return 2;
            }
            return 4;
        }
        return 3;
    }

    private final void M(int i) {
        K(new col(i, 0));
    }

    private static mns N(mrw mrwVar) {
        mns createBuilder = bib.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bib bibVar = (bib) createBuilder.b;
        bibVar.c = mrwVar.i;
        bibVar.b |= 1;
        return createBuilder;
    }

    private final void O(mns mnsVar) {
        K(new coo(mnsVar, 0));
    }

    @Override // defpackage.cnt
    public final void A() {
        dwy.e(new coq(this, 1));
    }

    @Override // defpackage.cnt
    public final void B(final int i, final boolean z) {
        K(new Consumer() { // from class: com
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i2;
                egr egrVar = (egr) obj;
                lph lphVar = cor.a;
                mns createBuilder = bhx.a.createBuilder();
                chv chvVar = chv.AUDIO_SOURCE_MEDIA;
                int i3 = i;
                if (i3 != 0) {
                    int i4 = 4;
                    switch (i3 - 1) {
                        case 1:
                            i2 = 2;
                            break;
                        case 2:
                            i2 = 3;
                            break;
                        case 3:
                            i2 = 4;
                            break;
                        case 4:
                            i2 = 5;
                            break;
                        case Barcode.PRODUCT /* 5 */:
                            i2 = 6;
                            break;
                        case Barcode.SMS /* 6 */:
                            i2 = 7;
                            break;
                        case Barcode.TEXT /* 7 */:
                            i2 = 8;
                            break;
                        case 8:
                            i2 = 9;
                            break;
                        case Barcode.WIFI /* 9 */:
                            i2 = 10;
                            break;
                        case Barcode.GEO /* 10 */:
                            i2 = 11;
                            break;
                        case Barcode.CALENDAR_EVENT /* 11 */:
                            i2 = 12;
                            break;
                        case Barcode.DRIVER_LICENSE /* 12 */:
                            i2 = 13;
                            break;
                        case Barcode.BOARDING_PASS /* 13 */:
                            i2 = 14;
                            break;
                        case 14:
                            i2 = 15;
                            break;
                        case 15:
                            i2 = 16;
                            break;
                        case 16:
                            i2 = 17;
                            break;
                        case 17:
                            i2 = 18;
                            break;
                        case 18:
                            i2 = 25;
                            break;
                        case 19:
                            i2 = 26;
                            break;
                        case 20:
                            i2 = 19;
                            break;
                        case 21:
                            i2 = 27;
                            break;
                        case 22:
                            i2 = 28;
                            break;
                        case 23:
                            i2 = 29;
                            break;
                        case 24:
                            i2 = 30;
                            break;
                        case 25:
                            i2 = 31;
                            break;
                        case 26:
                            i2 = 32;
                            break;
                        case 27:
                            i2 = 33;
                            break;
                        case 28:
                            i2 = 34;
                            break;
                        case 29:
                            i2 = 35;
                            break;
                        case 30:
                            i2 = 20;
                            break;
                        case 31:
                            i2 = 21;
                            break;
                        case 32:
                            i2 = 22;
                            break;
                        case 33:
                            i2 = 23;
                            break;
                        case 34:
                            i2 = 24;
                            break;
                        default:
                            i2 = 1;
                            break;
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    boolean z2 = z;
                    mnz mnzVar = createBuilder.b;
                    bhx bhxVar = (bhx) mnzVar;
                    bhxVar.d = i2 - 1;
                    bhxVar.b |= 2;
                    if (true != z2) {
                        i4 = 2;
                    }
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    bhx bhxVar2 = (bhx) createBuilder.b;
                    bhxVar2.c = i4 - 1;
                    bhxVar2.b |= 1;
                    egrVar.h((bhx) createBuilder.m());
                    return;
                }
                throw null;
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.cnt
    public final void C(final String str) {
        K(new Consumer() { // from class: coh
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                fqf fqfVar = cor.this.i;
                String str2 = str;
                egr egrVar = (egr) obj;
                mns G = cor.G(4, cor.J(4));
                String c = cnw.c(fqfVar, str2);
                if (!G.b.isMutable()) {
                    G.o();
                }
                bhv bhvVar = (bhv) G.b;
                bhv bhvVar2 = bhv.a;
                c.getClass();
                bhvVar.b = 4 | bhvVar.b;
                bhvVar.e = c;
                egrVar.f((bhv) G.m());
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    public final void D(int i) {
        K(new col(i, 3));
    }

    public final void F(mns mnsVar) {
        K(new coo(mnsVar, 1));
    }

    @Override // defpackage.cnt
    public final void a() {
        M(4);
    }

    @Override // defpackage.cnt
    public final void b(int i) {
        K(new col(i, 4));
    }

    @Override // defpackage.cnt
    public final void c(int i) {
        K(new col(i, 2));
    }

    @Override // defpackage.cnt
    public final void d() {
        D(8);
    }

    @Override // defpackage.cnt
    public final void e() {
        M(11);
        this.c.a(ehc.LIVE_CAPTION, false);
    }

    @Override // defpackage.cnt
    public final void f() {
        M(10);
        this.c.a(ehc.LIVE_CAPTION, true);
    }

    @Override // defpackage.cnt
    public final void g() {
        M(5);
    }

    @Override // defpackage.cnt
    public final void h(int i) {
        K(new col(i, 1));
    }

    @Override // defpackage.cnt
    public final void i() {
        D(10);
    }

    @Override // defpackage.cnt
    public final void j(cnr cnrVar) {
        mns N = N((mrw) cnrVar.e.map(new con(1)).orElse(mrw.COMPLETED));
        if (cnrVar.a.isPresent()) {
            int w = dor.w(((Long) cnrVar.a.get()).longValue());
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar = (bib) N.b;
            bib bibVar2 = bib.a;
            bibVar.d = w - 1;
            bibVar.b |= 2;
        }
        if (cnrVar.b.isPresent()) {
            Object obj = cnrVar.b.get();
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar3 = (bib) N.b;
            bib bibVar4 = bib.a;
            bibVar3.b |= 4;
            bibVar3.e = (String) obj;
        }
        if (cnrVar.d.isPresent()) {
            int L = L((crh) cnrVar.d.get());
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar5 = (bib) N.b;
            bib bibVar6 = bib.a;
            bibVar5.f = L - 1;
            bibVar5.b |= 8;
        }
        O(N);
    }

    @Override // defpackage.cnt
    public final void k(cnr cnrVar) {
        mns N = N((mrw) cnrVar.e.map(new con(0)).orElse(mrw.FAILED));
        int i = 2;
        if (cnrVar.a.isPresent()) {
            int w = dor.w(((Long) cnrVar.a.get()).longValue());
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar = (bib) N.b;
            bib bibVar2 = bib.a;
            bibVar.d = w - 1;
            bibVar.b |= 2;
        }
        if (cnrVar.b.isPresent()) {
            Object obj = cnrVar.b.get();
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar3 = (bib) N.b;
            bib bibVar4 = bib.a;
            bibVar3.b |= 4;
            bibVar3.e = (String) obj;
        }
        if (cnrVar.c.isPresent()) {
            Object obj2 = cnrVar.c.get();
            chv chvVar = chv.AUDIO_SOURCE_MEDIA;
            switch (((crg) obj2).ordinal()) {
                case 1:
                    break;
                case 2:
                    i = 3;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i = 6;
                    break;
                case Barcode.SMS /* 6 */:
                    i = 7;
                    break;
                case Barcode.TEXT /* 7 */:
                    i = 8;
                    break;
                case 8:
                    i = 9;
                    break;
                default:
                    i = 1;
                    break;
            }
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar5 = (bib) N.b;
            bib bibVar6 = bib.a;
            bibVar5.g = i - 1;
            bibVar5.b |= 16;
        } else {
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar7 = (bib) N.b;
            bib bibVar8 = bib.a;
            bibVar7.g = 0;
            bibVar7.b |= 16;
        }
        if (cnrVar.d.isPresent()) {
            int L = L((crh) cnrVar.d.get());
            if (!N.b.isMutable()) {
                N.o();
            }
            bib bibVar9 = (bib) N.b;
            bibVar9.f = L - 1;
            bibVar9.b |= 8;
        }
        O(N);
    }

    @Override // defpackage.cnt
    public final void l() {
        K(new coj(5));
    }

    @Override // defpackage.cnt
    public final void m() {
        K(new coj(1));
    }

    @Override // defpackage.cnt
    public final void n() {
        K(new coj(2));
    }

    @Override // defpackage.cnt
    public final void o() {
        K(new coj(3));
    }

    @Override // defpackage.cnt
    public final void p() {
        K(new coj(4));
    }

    @Override // defpackage.cnt
    public final void q() {
        K(new coj(0));
    }

    @Override // defpackage.cnt
    public final void r(String str) {
        K(new coo(str, 2));
    }

    @Override // defpackage.cnt
    public final void s() {
        D(11);
    }

    @Override // defpackage.cnt
    public final void t() {
        D(7);
    }

    @Override // defpackage.cnt
    public final void u(final cns cnsVar) {
        dwy.e(new Runnable() { // from class: cok
            /* JADX WARN: Removed duplicated region for block: B:116:0x03e3  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x04b6  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x04e1  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x04eb  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0517  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x0543  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0570  */
            /* JADX WARN: Removed duplicated region for block: B:168:0x0588  */
            /* JADX WARN: Removed duplicated region for block: B:171:0x05a0  */
            /* JADX WARN: Removed duplicated region for block: B:174:0x05b8  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x05d0  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x05e6  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x0643  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x013a  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0175  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x018f  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01ad  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01c9  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01e3  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01f8  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0219  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0236  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x023d  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x024b  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x026c  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x0288  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0319  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0331  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                int i;
                int i2;
                mnz mnzVar;
                mnz mnzVar2;
                mnz mnzVar3;
                String languageTag;
                String languageTag2;
                mnz mnzVar4;
                cor corVar;
                mnz mnzVar5;
                mnz mnzVar6;
                mnz mnzVar7;
                mnz mnzVar8;
                int i3;
                cor corVar2 = cor.this;
                if (!corVar2.d.y()) {
                    ((lpe) ((lpe) cor.a.f()).j("com/google/android/apps/miphone/aiai/captions/logging/impl/WestworldCaptionsEventLogger", "logCaptionsSessionEnded", 236, "WestworldCaptionsEventLogger.java")).s("logCaptionsSessionEnded(): threshold reached, will not log.");
                    return;
                }
                cns cnsVar2 = cnsVar;
                corVar2.d.l();
                long j = cnsVar2.a;
                mns I = cor.I(9);
                int w = dor.w(j);
                if (!I.b.isMutable()) {
                    I.o();
                }
                bih bihVar = (bih) I.b;
                bih bihVar2 = bih.a;
                bihVar.f = w - 1;
                bihVar.b |= 4;
                int i4 = cnsVar2.b;
                if (!I.b.isMutable()) {
                    I.o();
                }
                mnz mnzVar9 = I.b;
                bih bihVar3 = (bih) mnzVar9;
                bihVar3.b |= 128;
                bihVar3.k = i4;
                int i5 = cnsVar2.c;
                if (!mnzVar9.isMutable()) {
                    I.o();
                }
                mnz mnzVar10 = I.b;
                bih bihVar4 = (bih) mnzVar10;
                bihVar4.b |= 16;
                bihVar4.h = i5;
                if (!mnzVar10.isMutable()) {
                    I.o();
                }
                mnz mnzVar11 = I.b;
                bih bihVar5 = (bih) mnzVar11;
                bihVar5.b |= 4096;
                bihVar5.p = 0;
                int i6 = cnsVar2.e;
                if (!mnzVar11.isMutable()) {
                    I.o();
                }
                bih bihVar6 = (bih) I.b;
                bihVar6.b |= 8;
                bihVar6.g = i6;
                int i7 = cnsVar2.G;
                chv chvVar = chv.AUDIO_SOURCE_MEDIA;
                int i8 = i7 - 1;
                if (i7 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            i = 1;
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 2;
                    }
                    if (!I.b.isMutable()) {
                        I.o();
                    }
                    bih bihVar7 = (bih) I.b;
                    bihVar7.l = i - 1;
                    bihVar7.b |= 256;
                    int ordinal = cnsVar2.f.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal == 2) {
                                i2 = 3;
                            }
                        } else {
                            i2 = 2;
                        }
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar8 = (bih) I.b;
                        bihVar8.m = i2 - 1;
                        bihVar8.b |= 512;
                        long a2 = cnw.a(corVar2.g, cnsVar2.g);
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar9 = (bih) I.b;
                        bihVar9.b |= 2048;
                        bihVar9.o = a2;
                        String languageTag3 = cnsVar2.h.toLanguageTag();
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar10 = (bih) I.b;
                        languageTag3.getClass();
                        bihVar10.b |= 8192;
                        bihVar10.q = languageTag3;
                        String languageTag4 = cnsVar2.i.toLanguageTag();
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        mnzVar = I.b;
                        bih bihVar11 = (bih) mnzVar;
                        languageTag4.getClass();
                        bihVar11.b |= 16384;
                        bihVar11.r = languageTag4;
                        int i9 = cnsVar2.j;
                        if (!mnzVar.isMutable()) {
                            I.o();
                        }
                        mnzVar2 = I.b;
                        bih bihVar12 = (bih) mnzVar2;
                        bihVar12.b |= 32768;
                        bihVar12.s = i9;
                        int i10 = cnsVar2.k;
                        if (!mnzVar2.isMutable()) {
                            I.o();
                        }
                        bih bihVar13 = (bih) I.b;
                        bihVar13.b |= 65536;
                        bihVar13.t = i10;
                        String languageTag5 = cnsVar2.l.toLanguageTag();
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        mnzVar3 = I.b;
                        bih bihVar14 = (bih) mnzVar3;
                        languageTag5.getClass();
                        bihVar14.b |= 131072;
                        bihVar14.u = languageTag5;
                        boolean z = cnsVar2.m;
                        if (!mnzVar3.isMutable()) {
                            I.o();
                        }
                        bih bihVar15 = (bih) I.b;
                        bihVar15.b |= 262144;
                        bihVar15.v = z;
                        if (!Locale.ROOT.equals(cnsVar2.n)) {
                            languageTag = cnsVar2.h.toLanguageTag();
                        } else {
                            languageTag = cnsVar2.n.toLanguageTag();
                        }
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar16 = (bih) I.b;
                        languageTag.getClass();
                        bihVar16.b |= 524288;
                        bihVar16.w = languageTag;
                        String languageTag6 = cnsVar2.o.toLanguageTag();
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar17 = (bih) I.b;
                        languageTag6.getClass();
                        bihVar17.b |= 1048576;
                        bihVar17.x = languageTag6;
                        if (!Locale.ROOT.equals(cnsVar2.n)) {
                            languageTag2 = cnsVar2.i.toLanguageTag();
                        } else {
                            languageTag2 = cnsVar2.p.toLanguageTag();
                        }
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar18 = (bih) I.b;
                        languageTag2.getClass();
                        bihVar18.b |= 2097152;
                        bihVar18.y = languageTag2;
                        String languageTag7 = cnsVar2.q.toLanguageTag();
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        mnzVar4 = I.b;
                        bih bihVar19 = (bih) mnzVar4;
                        languageTag7.getClass();
                        bihVar19.b |= 4194304;
                        bihVar19.z = languageTag7;
                        int i11 = cnsVar2.t;
                        if (!mnzVar4.isMutable()) {
                            I.o();
                        }
                        bih bihVar20 = (bih) I.b;
                        bihVar20.b |= 33554432;
                        bihVar20.C = i11;
                        cuk cukVar = cnsVar2.u;
                        cuk cukVar2 = cuk.ENABLED;
                        mrx mrxVar = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ENABLED;
                        cuk cukVar3 = cuk.UNSUPPORTED_MEDIA_TYPE;
                        mrx mrxVar2 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSUPPORTED_MEDIA_TYPE;
                        cuk cukVar4 = cuk.DISABLED_BY_FLAG;
                        mrx mrxVar3 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_DISABLED_BY_FLAG;
                        cuk cukVar5 = cuk.ASR_NOT_STARTED;
                        mrx mrxVar4 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ASR_NOT_STARTED;
                        cuk cukVar6 = cuk.SERVICE_FAILED_TO_CONNECT;
                        mrx mrxVar5 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_FAILED_TO_CONNECT;
                        cuk cukVar7 = cuk.SERVICE_RETURNED_ERROR;
                        mrx mrxVar6 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_RETURNED_ERROR;
                        cuk cukVar8 = cuk.SERVICE_TIMED_OUT;
                        mrx mrxVar7 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_TIMED_OUT;
                        hgz.Q(cukVar2, mrxVar);
                        hgz.Q(cukVar3, mrxVar2);
                        hgz.Q(cukVar4, mrxVar3);
                        hgz.Q(cukVar5, mrxVar4);
                        hgz.Q(cukVar6, mrxVar5);
                        hgz.Q(cukVar7, mrxVar6);
                        hgz.Q(cukVar8, mrxVar7);
                        mrx mrxVar8 = (mrx) lmh.a(7, new Object[]{cukVar2, mrxVar, cukVar3, mrxVar2, cukVar4, mrxVar3, cukVar5, mrxVar4, cukVar6, mrxVar5, cukVar7, mrxVar6, cukVar8, mrxVar7}).getOrDefault(cukVar, mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSPECIFIED);
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar21 = (bih) I.b;
                        bihVar21.F = mrxVar8.i;
                        bihVar21.b |= 268435456;
                        int min = Math.min(cnsVar2.v, 5);
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        bih bihVar22 = (bih) I.b;
                        bihVar22.b |= 536870912;
                        bihVar22.G = min;
                        if (!cnsVar2.r.isEmpty()) {
                            mns createBuilder = bie.a.createBuilder();
                            lgq lgqVar = cnsVar2.r;
                            int i12 = ((lmc) lgqVar).c;
                            for (int i13 = 0; i13 < i12; i13++) {
                                cty ctyVar = (cty) lgqVar.get(i13);
                                mns createBuilder2 = bid.a.createBuilder();
                                String languageTag8 = ctyVar.a.toLanguageTag();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bid bidVar = (bid) createBuilder2.b;
                                languageTag8.getClass();
                                bidVar.b |= 1;
                                bidVar.c = languageTag8;
                                int w2 = dor.w(ctyVar.b);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bid bidVar2 = (bid) createBuilder2.b;
                                bidVar2.d = w2 - 1;
                                bidVar2.b |= 4;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                bie bieVar = (bie) createBuilder.b;
                                bid bidVar3 = (bid) createBuilder2.m();
                                bidVar3.getClass();
                                moo mooVar = bieVar.b;
                                if (!mooVar.c()) {
                                    bieVar.b = mnz.mutableCopy(mooVar);
                                }
                                bieVar.b.add(bidVar3);
                            }
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar23 = (bih) I.b;
                            bie bieVar2 = (bie) createBuilder.m();
                            bieVar2.getClass();
                            bihVar23.A = bieVar2;
                            bihVar23.b |= 8388608;
                        }
                        if (!cnsVar2.s.isEmpty()) {
                            mns createBuilder3 = big.a.createBuilder();
                            lgq lgqVar2 = cnsVar2.s;
                            int i14 = ((lmc) lgqVar2).c;
                            for (int i15 = 0; i15 < i14; i15++) {
                                cum cumVar = (cum) lgqVar2.get(i15);
                                mns createBuilder4 = bif.a.createBuilder();
                                String languageTag9 = cumVar.a.toLanguageTag();
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                bif bifVar = (bif) createBuilder4.b;
                                languageTag9.getClass();
                                bifVar.b |= 1;
                                bifVar.c = languageTag9;
                                String languageTag10 = cumVar.b.toLanguageTag();
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                bif bifVar2 = (bif) createBuilder4.b;
                                languageTag10.getClass();
                                bifVar2.b |= 2;
                                bifVar2.d = languageTag10;
                                int w3 = dor.w(cumVar.c);
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                bif bifVar3 = (bif) createBuilder4.b;
                                bifVar3.e = w3 - 1;
                                bifVar3.b |= 8;
                                if (!createBuilder3.b.isMutable()) {
                                    createBuilder3.o();
                                }
                                big bigVar = (big) createBuilder3.b;
                                bif bifVar4 = (bif) createBuilder4.m();
                                bifVar4.getClass();
                                moo mooVar2 = bigVar.b;
                                if (!mooVar2.c()) {
                                    bigVar.b = mnz.mutableCopy(mooVar2);
                                }
                                bigVar.b.add(bifVar4);
                            }
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar24 = (bih) I.b;
                            big bigVar2 = (big) createBuilder3.m();
                            bigVar2.getClass();
                            bihVar24.B = bigVar2;
                            bihVar24.b |= 16777216;
                        }
                        if (!cnsVar2.d.isPresent()) {
                            corVar = corVar2;
                            String c = cnw.c(corVar.i, (String) cnsVar2.d.get());
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar25 = (bih) I.b;
                            c.getClass();
                            bihVar25.b |= 2;
                            bihVar25.e = c;
                        } else {
                            corVar = corVar2;
                        }
                        if (cnsVar2.w.isPresent()) {
                            int intValue = ((Integer) cnsVar2.w.get()).intValue();
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar26 = (bih) I.b;
                            bihVar26.b |= 1073741824;
                            bihVar26.H = intValue;
                        }
                        if (cnsVar2.x.isPresent()) {
                            int intValue2 = ((Integer) cnsVar2.x.get()).intValue();
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar27 = (bih) I.b;
                            bihVar27.b |= Integer.MIN_VALUE;
                            bihVar27.I = intValue2;
                        }
                        if (cnsVar2.y.isPresent()) {
                            int intValue3 = ((Integer) cnsVar2.y.get()).intValue();
                            if (!I.b.isMutable()) {
                                I.o();
                            }
                            bih bihVar28 = (bih) I.b;
                            bihVar28.c |= 1;
                            bihVar28.J = intValue3;
                        }
                        boolean z2 = cnsVar2.z;
                        if (!I.b.isMutable()) {
                            I.o();
                        }
                        mnzVar5 = I.b;
                        bih bihVar29 = (bih) mnzVar5;
                        bihVar29.c |= 2;
                        bihVar29.K = z2;
                        int i16 = cnsVar2.A;
                        if (!mnzVar5.isMutable()) {
                            I.o();
                        }
                        mnzVar6 = I.b;
                        bih bihVar30 = (bih) mnzVar6;
                        bihVar30.c |= 4;
                        bihVar30.L = i16;
                        boolean z3 = cnsVar2.B;
                        if (!mnzVar6.isMutable()) {
                            I.o();
                        }
                        mnzVar7 = I.b;
                        bih bihVar31 = (bih) mnzVar7;
                        bihVar31.c |= 8;
                        bihVar31.M = z3;
                        int i17 = cnsVar2.C;
                        if (!mnzVar7.isMutable()) {
                            I.o();
                        }
                        mnzVar8 = I.b;
                        bih bihVar32 = (bih) mnzVar8;
                        bihVar32.c |= 16;
                        bihVar32.N = i17;
                        int i18 = cnsVar2.D;
                        if (!mnzVar8.isMutable()) {
                            I.o();
                        }
                        mnz mnzVar12 = I.b;
                        bih bihVar33 = (bih) mnzVar12;
                        bihVar33.c |= 32;
                        bihVar33.O = i18;
                        i3 = cnsVar2.H;
                        int i19 = i3 - 1;
                        if (i3 == 0) {
                            int i20 = 1;
                            if (i19 != 1) {
                                if (i19 == 2) {
                                    i20 = 3;
                                }
                            } else {
                                i20 = 2;
                            }
                            if (!mnzVar12.isMutable()) {
                                I.o();
                            }
                            mnz mnzVar13 = I.b;
                            bih bihVar34 = (bih) mnzVar13;
                            bihVar34.P = i20 - 1;
                            bihVar34.c |= 64;
                            boolean z4 = cnsVar2.E;
                            if (!mnzVar13.isMutable()) {
                                I.o();
                            }
                            mnz mnzVar14 = I.b;
                            bih bihVar35 = (bih) mnzVar14;
                            bihVar35.c |= 128;
                            bihVar35.Q = z4;
                            boolean z5 = cnsVar2.F;
                            if (!mnzVar14.isMutable()) {
                                I.o();
                            }
                            bih bihVar36 = (bih) I.b;
                            bihVar36.c |= 256;
                            bihVar36.R = z5;
                            corVar.F(I);
                            corVar.c.b(ehc.LIVE_CAPTION);
                            return;
                        }
                        throw null;
                    }
                    i2 = 1;
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar82 = (bih) I.b;
                    bihVar82.m = i2 - 1;
                    bihVar82.b |= 512;
                    long a22 = cnw.a(corVar2.g, cnsVar2.g);
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar92 = (bih) I.b;
                    bihVar92.b |= 2048;
                    bihVar92.o = a22;
                    String languageTag32 = cnsVar2.h.toLanguageTag();
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar102 = (bih) I.b;
                    languageTag32.getClass();
                    bihVar102.b |= 8192;
                    bihVar102.q = languageTag32;
                    String languageTag42 = cnsVar2.i.toLanguageTag();
                    if (!I.b.isMutable()) {
                    }
                    mnzVar = I.b;
                    bih bihVar112 = (bih) mnzVar;
                    languageTag42.getClass();
                    bihVar112.b |= 16384;
                    bihVar112.r = languageTag42;
                    int i92 = cnsVar2.j;
                    if (!mnzVar.isMutable()) {
                    }
                    mnzVar2 = I.b;
                    bih bihVar122 = (bih) mnzVar2;
                    bihVar122.b |= 32768;
                    bihVar122.s = i92;
                    int i102 = cnsVar2.k;
                    if (!mnzVar2.isMutable()) {
                    }
                    bih bihVar132 = (bih) I.b;
                    bihVar132.b |= 65536;
                    bihVar132.t = i102;
                    String languageTag52 = cnsVar2.l.toLanguageTag();
                    if (!I.b.isMutable()) {
                    }
                    mnzVar3 = I.b;
                    bih bihVar142 = (bih) mnzVar3;
                    languageTag52.getClass();
                    bihVar142.b |= 131072;
                    bihVar142.u = languageTag52;
                    boolean z6 = cnsVar2.m;
                    if (!mnzVar3.isMutable()) {
                    }
                    bih bihVar152 = (bih) I.b;
                    bihVar152.b |= 262144;
                    bihVar152.v = z6;
                    if (!Locale.ROOT.equals(cnsVar2.n)) {
                    }
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar162 = (bih) I.b;
                    languageTag.getClass();
                    bihVar162.b |= 524288;
                    bihVar162.w = languageTag;
                    String languageTag62 = cnsVar2.o.toLanguageTag();
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar172 = (bih) I.b;
                    languageTag62.getClass();
                    bihVar172.b |= 1048576;
                    bihVar172.x = languageTag62;
                    if (!Locale.ROOT.equals(cnsVar2.n)) {
                    }
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar182 = (bih) I.b;
                    languageTag2.getClass();
                    bihVar182.b |= 2097152;
                    bihVar182.y = languageTag2;
                    String languageTag72 = cnsVar2.q.toLanguageTag();
                    if (!I.b.isMutable()) {
                    }
                    mnzVar4 = I.b;
                    bih bihVar192 = (bih) mnzVar4;
                    languageTag72.getClass();
                    bihVar192.b |= 4194304;
                    bihVar192.z = languageTag72;
                    int i112 = cnsVar2.t;
                    if (!mnzVar4.isMutable()) {
                    }
                    bih bihVar202 = (bih) I.b;
                    bihVar202.b |= 33554432;
                    bihVar202.C = i112;
                    cuk cukVar9 = cnsVar2.u;
                    cuk cukVar22 = cuk.ENABLED;
                    mrx mrxVar9 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ENABLED;
                    cuk cukVar32 = cuk.UNSUPPORTED_MEDIA_TYPE;
                    mrx mrxVar22 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSUPPORTED_MEDIA_TYPE;
                    cuk cukVar42 = cuk.DISABLED_BY_FLAG;
                    mrx mrxVar32 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_DISABLED_BY_FLAG;
                    cuk cukVar52 = cuk.ASR_NOT_STARTED;
                    mrx mrxVar42 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ASR_NOT_STARTED;
                    cuk cukVar62 = cuk.SERVICE_FAILED_TO_CONNECT;
                    mrx mrxVar52 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_FAILED_TO_CONNECT;
                    cuk cukVar72 = cuk.SERVICE_RETURNED_ERROR;
                    mrx mrxVar62 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_RETURNED_ERROR;
                    cuk cukVar82 = cuk.SERVICE_TIMED_OUT;
                    mrx mrxVar72 = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_TIMED_OUT;
                    hgz.Q(cukVar22, mrxVar9);
                    hgz.Q(cukVar32, mrxVar22);
                    hgz.Q(cukVar42, mrxVar32);
                    hgz.Q(cukVar52, mrxVar42);
                    hgz.Q(cukVar62, mrxVar52);
                    hgz.Q(cukVar72, mrxVar62);
                    hgz.Q(cukVar82, mrxVar72);
                    mrx mrxVar82 = (mrx) lmh.a(7, new Object[]{cukVar22, mrxVar9, cukVar32, mrxVar22, cukVar42, mrxVar32, cukVar52, mrxVar42, cukVar62, mrxVar52, cukVar72, mrxVar62, cukVar82, mrxVar72}).getOrDefault(cukVar9, mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSPECIFIED);
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar212 = (bih) I.b;
                    bihVar212.F = mrxVar82.i;
                    bihVar212.b |= 268435456;
                    int min2 = Math.min(cnsVar2.v, 5);
                    if (!I.b.isMutable()) {
                    }
                    bih bihVar222 = (bih) I.b;
                    bihVar222.b |= 536870912;
                    bihVar222.G = min2;
                    if (!cnsVar2.r.isEmpty()) {
                    }
                    if (!cnsVar2.s.isEmpty()) {
                    }
                    if (!cnsVar2.d.isPresent()) {
                    }
                    if (cnsVar2.w.isPresent()) {
                    }
                    if (cnsVar2.x.isPresent()) {
                    }
                    if (cnsVar2.y.isPresent()) {
                    }
                    boolean z22 = cnsVar2.z;
                    if (!I.b.isMutable()) {
                    }
                    mnzVar5 = I.b;
                    bih bihVar292 = (bih) mnzVar5;
                    bihVar292.c |= 2;
                    bihVar292.K = z22;
                    int i162 = cnsVar2.A;
                    if (!mnzVar5.isMutable()) {
                    }
                    mnzVar6 = I.b;
                    bih bihVar302 = (bih) mnzVar6;
                    bihVar302.c |= 4;
                    bihVar302.L = i162;
                    boolean z32 = cnsVar2.B;
                    if (!mnzVar6.isMutable()) {
                    }
                    mnzVar7 = I.b;
                    bih bihVar312 = (bih) mnzVar7;
                    bihVar312.c |= 8;
                    bihVar312.M = z32;
                    int i172 = cnsVar2.C;
                    if (!mnzVar7.isMutable()) {
                    }
                    mnzVar8 = I.b;
                    bih bihVar322 = (bih) mnzVar8;
                    bihVar322.c |= 16;
                    bihVar322.N = i172;
                    int i182 = cnsVar2.D;
                    if (!mnzVar8.isMutable()) {
                    }
                    mnz mnzVar122 = I.b;
                    bih bihVar332 = (bih) mnzVar122;
                    bihVar332.c |= 32;
                    bihVar332.O = i182;
                    i3 = cnsVar2.H;
                    int i192 = i3 - 1;
                    if (i3 == 0) {
                    }
                } else {
                    throw null;
                }
            }
        });
    }

    @Override // defpackage.cnt
    public final void v() {
        D(6);
    }

    @Override // defpackage.cnt
    public final void w(final String str, final int i) {
        K(new Consumer() { // from class: coi
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((egr) obj).i((bhy) cor.E((mry) cor.this.h.getOrDefault(str, mry.CAPTIONS_SETTINGS_ACTION_UNSPECIFIED), i).m());
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.cnt
    public final void x(String str) {
        if (this.j.ad()) {
            fqf fqfVar = this.i;
            mns I = I(8);
            String c = cnw.c(fqfVar, str);
            if (!I.b.isMutable()) {
                I.o();
            }
            bih bihVar = (bih) I.b;
            bih bihVar2 = bih.a;
            c.getClass();
            bihVar.b |= 2;
            bihVar.e = c;
            F(I);
        }
    }

    @Override // defpackage.cnt
    public final void y() {
        M(6);
    }

    @Override // defpackage.cnt
    public final void z() {
        dwy.e(new coq(this, 0));
    }
}
