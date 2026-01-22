package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: hat  reason: default package */
/* loaded from: classes.dex */
public final class hat implements efv {
    public final hdy a;
    public final String b;
    public har c;
    public String d = "";
    public Optional e = Optional.empty();
    public final hmg f;
    private final efw g;

    public hat(hmg hmgVar, efw efwVar, hdy hdyVar, Optional optional) {
        this.f = hmgVar;
        this.g = efwVar;
        this.a = hdyVar;
        this.b = (String) optional.orElse("aiai_vkp");
        efwVar.c(this);
    }

    @Override // defpackage.efv
    public final void a(efu efuVar) {
        if (!((fte) this.a.f()).f) {
            return;
        }
        d();
    }

    public final Optional c() {
        kgs kgsVar;
        efw efwVar;
        if (((fte) this.a.f()).f && (efwVar = this.g) != null && efwVar.b() != null && efwVar.b().a.equals(efx.a)) {
            String str = this.d;
            lph lphVar = haq.a;
            mns createBuilder = kgh.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            kgh kghVar = (kgh) mnzVar;
            kghVar.b = 1 | kghVar.b;
            kghVar.c = "chinese";
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            kgh kghVar2 = (kgh) mnzVar2;
            kghVar2.b |= 2;
            kghVar2.d = "zh";
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            kgh kghVar3 = (kgh) createBuilder.b;
            kghVar3.b |= 4;
            kghVar3.e = "japanese";
            ((lpe) ((lpe) haq.a.f()).j("com/google/android/apps/miphone/aiai/vision/visionkit/VkpConfigHelpers", "getJapaneseOcrPipelineConfig", 60, "VkpConfigHelpers.java")).v("Using OCR label for AiAi OcrEngine: %s", "latin_and_japanese_script_tflite");
            kgsVar = (kgs) haq.a(haq.b(str, "latin_and_japanese_script_tflite", false, createBuilder)).m();
        } else {
            String str2 = this.d;
            lph lphVar2 = haq.a;
            kgsVar = (kgs) haq.a(haq.b(str2, "latin_script_scriptid_tflite", true, kgh.a.createBuilder())).m();
        }
        return Optional.of(new kgn(kgsVar, "aiai_vkp"));
    }

    public final void d() {
        Optional c = c();
        if (!this.e.equals(c)) {
            this.e = c;
            har harVar = this.c;
            if (harVar != null) {
                synchronized (((haw) harVar).b) {
                    man manVar = ((haw) harVar).c;
                    if (manVar != null) {
                        manVar.cancel(true);
                        ((haw) harVar).d.cancel(true);
                    }
                    ((haw) harVar).f = gsc.f(((haw) harVar).e);
                    ((haw) harVar).g = haw.e(((haw) harVar).f);
                }
            }
        }
    }

    @Override // defpackage.efv
    public final /* synthetic */ void b() {
    }
}
