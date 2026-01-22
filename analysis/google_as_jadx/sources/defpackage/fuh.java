package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: fuh  reason: default package */
/* loaded from: classes.dex */
public final class fuh {
    private static final lph b = flr.a;
    private final ekz c;
    private final hdy d;
    private final fra e;
    private final hap f;
    private final fhq i;
    public boolean a = false;
    private boolean g = false;
    private String h = "";

    public fuh(hap hapVar, ekz ekzVar, hdy hdyVar, fra fraVar, fhq fhqVar) {
        this.f = hapVar;
        this.c = ekzVar;
        this.d = hdyVar;
        this.e = fraVar;
        this.i = fhqVar;
    }

    public static mlk a(mlk mlkVar, Bitmap bitmap) {
        mns createBuilder = mlk.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        mlk mlkVar2 = (mlk) mnzVar;
        mlkVar2.b |= 1;
        mlkVar2.c = 0;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        mlk mlkVar3 = (mlk) mnzVar2;
        mlkVar3.b |= 2;
        mlkVar3.d = 0;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        mlk mlkVar4 = (mlk) mnzVar3;
        mlkVar4.b |= 4;
        mlkVar4.e = 0;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        mlk mlkVar5 = (mlk) mnzVar4;
        mlkVar5.b |= 8;
        mlkVar5.f = 0;
        if (mlkVar == null) {
            if (!mnzVar4.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar5 = createBuilder.b;
            mlk mlkVar6 = (mlk) mnzVar5;
            mlkVar6.b |= 1;
            mlkVar6.c = 0;
            if (!mnzVar5.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar7 = (mlk) createBuilder.b;
            mlkVar7.b |= 2;
            mlkVar7.d = 0;
            int width = bitmap.getWidth();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar8 = (mlk) createBuilder.b;
            mlkVar8.b |= 4;
            mlkVar8.e = width;
            int height = bitmap.getHeight();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar9 = (mlk) createBuilder.b;
            mlkVar9.b |= 8;
            mlkVar9.f = height;
            return (mlk) createBuilder.m();
        }
        int i = mlkVar.c;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        mlk mlkVar10 = (mlk) mnzVar6;
        mlkVar10.b |= 1;
        mlkVar10.c = i;
        int i2 = mlkVar.d;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        mlk mlkVar11 = (mlk) mnzVar7;
        mlkVar11.b |= 2;
        mlkVar11.d = i2;
        int i3 = mlkVar.e;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        mlk mlkVar12 = (mlk) mnzVar8;
        mlkVar12.b |= 4;
        mlkVar12.e = i3;
        int i4 = mlkVar.f;
        if (!mnzVar8.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar9 = createBuilder.b;
        mlk mlkVar13 = (mlk) mnzVar9;
        mlkVar13.b |= 8;
        mlkVar13.f = i4;
        if (mlkVar13.c < 0) {
            if (!mnzVar9.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar14 = (mlk) createBuilder.b;
            mlkVar14.b |= 1;
            mlkVar14.c = 0;
        }
        mnz mnzVar10 = createBuilder.b;
        if (((mlk) mnzVar10).d < 0) {
            if (!mnzVar10.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar15 = (mlk) createBuilder.b;
            mlkVar15.b |= 2;
            mlkVar15.d = 0;
        }
        mlk mlkVar16 = (mlk) createBuilder.b;
        if (mlkVar16.e + mlkVar16.c > bitmap.getWidth()) {
            int width2 = bitmap.getWidth();
            mnz mnzVar11 = createBuilder.b;
            int i5 = width2 - ((mlk) mnzVar11).c;
            if (!mnzVar11.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar17 = (mlk) createBuilder.b;
            mlkVar17.b |= 4;
            mlkVar17.e = i5;
        }
        mlk mlkVar18 = (mlk) createBuilder.b;
        if (mlkVar18.f + mlkVar18.d > bitmap.getHeight()) {
            int height2 = bitmap.getHeight();
            mnz mnzVar12 = createBuilder.b;
            int i6 = height2 - ((mlk) mnzVar12).d;
            if (!mnzVar12.isMutable()) {
                createBuilder.o();
            }
            mlk mlkVar19 = (mlk) createBuilder.b;
            mlkVar19.b |= 8;
            mlkVar19.f = i6;
        }
        return (mlk) createBuilder.m();
    }

    private static String d(mlk mlkVar) {
        return String.format("(%d,%d)=>(%d,%d)", Integer.valueOf(mlkVar.c), Integer.valueOf(mlkVar.d), Integer.valueOf(mlkVar.e), Integer.valueOf(mlkVar.f));
    }

    private final String e() {
        if (this.h.isEmpty()) {
            try {
                kgw kgwVar = this.f.a().e;
                if (kgwVar == null) {
                    kgwVar = kgw.a;
                }
                kha khaVar = kgwVar.c;
                if (khaVar == null) {
                    khaVar = kha.a;
                }
                kgi kgiVar = khaVar.c;
                if (kgiVar == null) {
                    kgiVar = kgi.a;
                }
                this.h = kgiVar.d;
            } catch (IllegalStateException unused) {
                this.h = "";
            }
        }
        return this.h;
    }

    public final mls b(Bitmap bitmap, fqz fqzVar) {
        mlk a;
        mlk mlkVar;
        int i;
        int i2;
        float floatValue;
        mlk mlkVar2;
        mlk mlkVar3;
        mlk mlkVar4;
        int i3;
        mlk mlkVar5;
        int i4;
        mlk mlkVar6;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        mlk mlkVar7 = fqzVar.b;
        if (mlkVar7 != null) {
            a = a(mlkVar7, bitmap);
        } else {
            a = a(fqzVar.a, bitmap);
        }
        mlk mlkVar8 = a;
        lph lphVar = b;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 144, "VkpOcrEngine.java")).v("OCR recognize with constraint box %s", d(mlkVar8));
        mns createBuilder = mlk.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        mlk mlkVar9 = (mlk) mnzVar;
        mlkVar9.b |= 1;
        mlkVar9.c = 0;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mlk mlkVar10 = (mlk) createBuilder.b;
        mlkVar10.b |= 2;
        mlkVar10.d = 0;
        int width = bitmap.getWidth();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mlk mlkVar11 = (mlk) createBuilder.b;
        mlkVar11.b |= 4;
        mlkVar11.e = width;
        int height = bitmap.getHeight();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mlk mlkVar12 = (mlk) createBuilder.b;
        mlkVar12.b |= 8;
        mlkVar12.f = height;
        mlk mlkVar13 = (mlk) createBuilder.m();
        fhq fhqVar = this.i;
        Instant now = Instant.now();
        eil a2 = fhqVar.a("VKP_OCR_DETECT");
        a2.e();
        mns builder = this.f.b(bitmap, mlkVar13, TimeUnit.MICROSECONDS.convert(SystemClock.elapsedRealtimeNanos(), TimeUnit.NANOSECONDS)).toBuilder();
        a2.f();
        this.e.a(Duration.between(now, Instant.now()), 2, this.g, e());
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 175, "VkpOcrEngine.java")).t("OCR lib: detect returned %d boxes", ((mlm) builder.b).b.size());
        if (lphVar.m().S()) {
            for (int i5 = 0; i5 < ((mlm) builder.b).b.size(); i5++) {
                lpe lpeVar = (lpe) b.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 180, "VkpOcrEngine.java");
                mlk mlkVar14 = ((mll) DesugarCollections.unmodifiableList(((mlm) builder.b).b).get(i5)).b;
                if (mlkVar14 == null) {
                    mlkVar14 = mlk.a;
                }
                lpeVar.z("OCR lib: box[%d]: %s", i5, d(mlkVar14));
            }
        }
        if (((fuq) this.c.d()).b && !((fte) this.d.f()).h) {
            mlk mlkVar15 = fqzVar.a;
            Float f = fqzVar.c;
            if (f != null && f.floatValue() > 0.0f) {
                int size = ((mlm) builder.b).b.size();
                fug[] fugVarArr = new fug[size];
                Integer num = fqzVar.d;
                if (num != null && num.intValue() > 0) {
                    i2 = fqzVar.d.intValue();
                } else {
                    i2 = 1;
                }
                int i6 = 0;
                while (i6 < size) {
                    mll ac = builder.ac(i6);
                    fug fugVar = new fug();
                    fugVarArr[i6] = fugVar;
                    fugVar.a = i6;
                    mlk mlkVar16 = ac.b;
                    if (mlkVar16 == null) {
                        mlkVar2 = mlkVar13;
                        mlkVar3 = mlk.a;
                    } else {
                        mlkVar2 = mlkVar13;
                        mlkVar3 = mlkVar16;
                    }
                    if (mlkVar3.f < i2) {
                        fugVar.b = Integer.MAX_VALUE;
                        mlkVar5 = mlkVar15;
                        i3 = i2;
                    } else {
                        int i7 = i2 * 100;
                        if (mlkVar16 == null) {
                            mlkVar4 = mlk.a;
                        } else {
                            mlkVar4 = mlkVar16;
                        }
                        int i8 = i7 / mlkVar4.f;
                        if (mlkVar16 == null) {
                            mlkVar16 = mlk.a;
                        }
                        i3 = i2;
                        int abs = Math.abs((mlkVar15.d + (mlkVar15.f / 2)) - (mlkVar16.d + (mlkVar16.f / 2)));
                        int i9 = mlkVar15.d;
                        int i10 = mlkVar15.f + i9;
                        mlkVar5 = mlkVar15;
                        int i11 = mlkVar16.d;
                        int i12 = mlkVar16.f + i11;
                        if (i9 > i12) {
                            i4 = i9 - i12;
                        } else if (i11 > i10) {
                            i4 = i11 - i10;
                        } else {
                            i4 = 0;
                        }
                        int i13 = (i4 * 4) + abs;
                        fug fugVar2 = fugVarArr[i6];
                        fugVar2.b = i13 + i8;
                        fugVar = fugVar2;
                    }
                    mlk mlkVar17 = ac.b;
                    if (mlkVar17 == null) {
                        mlkVar6 = mlk.a;
                    } else {
                        mlkVar6 = mlkVar17;
                    }
                    float f2 = mlkVar6.e;
                    if (mlkVar17 == null) {
                        mlkVar17 = mlk.a;
                    }
                    fugVar.c = f2 / mlkVar17.f;
                    i6++;
                    mlkVar13 = mlkVar2;
                    i2 = i3;
                    mlkVar15 = mlkVar5;
                }
                mlkVar = mlkVar13;
                Arrays.sort(fugVarArr);
                ArrayList arrayList = new ArrayList();
                Float f3 = fqzVar.c;
                if (f3 == null) {
                    floatValue = 0.0f;
                } else {
                    floatValue = f3.floatValue();
                }
                Rect W = dor.W(mlkVar8);
                Rect rect = new Rect();
                int i14 = 0;
                float f4 = 0.0f;
                while (i14 < size && (floatValue <= 0.0f || fugVarArr[i14].c + f4 <= floatValue)) {
                    mll ac2 = builder.ac(fugVarArr[i14].a);
                    mlk mlkVar18 = ac2.b;
                    if (mlkVar18 == null) {
                        mlkVar18 = mlk.a;
                    }
                    rect.left = mlkVar18.c;
                    rect.top = mlkVar18.d;
                    float f5 = floatValue;
                    rect.right = mlkVar18.c + mlkVar18.e;
                    rect.bottom = mlkVar18.d + mlkVar18.f;
                    if (Rect.intersects(rect, W)) {
                        f4 += fugVarArr[i14].c;
                        arrayList.add(ac2);
                    }
                    i14++;
                    floatValue = f5;
                }
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "filterDetectionBoxes", 382, "VkpOcrEngine.java")).w("OCR totalAspectRatio %g, filtered box count %d", f4, arrayList.size());
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                ((mlm) builder.b).b = mlm.emptyProtobufList();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                mlm mlmVar = (mlm) builder.b;
                moo mooVar = mlmVar.b;
                if (!mooVar.c()) {
                    mlmVar.b = mnz.mutableCopy(mooVar);
                }
                mmh.addAll(arrayList, mlmVar.b);
            } else {
                mlkVar = mlkVar13;
            }
        } else {
            mlkVar = mlkVar13;
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 188, "VkpOcrEngine.java")).s("OCR: Filtering disabled.");
        }
        lph lphVar2 = b;
        ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 193, "VkpOcrEngine.java")).u("OCR time: detection & filtering: %d ms", SystemClock.elapsedRealtime() - elapsedRealtime);
        mns createBuilder2 = mls.a.createBuilder();
        mmy mmyVar = mmy.b;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mls mlsVar = (mls) createBuilder2.b;
        mmyVar.getClass();
        mlsVar.b |= 1;
        mlsVar.c = mmyVar;
        mns createBuilder3 = mlq.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mlq mlqVar = (mlq) createBuilder3.b;
        mlqVar.b |= 2;
        mlqVar.c = true;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mls mlsVar2 = (mls) createBuilder2.b;
        mlq mlqVar2 = (mlq) createBuilder3.m();
        mlqVar2.getClass();
        mlsVar2.e = mlqVar2;
        mlsVar2.b |= 32;
        mls mlsVar3 = (mls) createBuilder2.m();
        fhq fhqVar2 = this.i;
        Instant now2 = Instant.now();
        eil a3 = fhqVar2.a("VKP_OCR_RECOGNIZE");
        a3.e();
        mls c = this.f.c(bitmap, mlkVar, (mlm) builder.m(), mlsVar3, TimeUnit.MICROSECONDS.convert(SystemClock.elapsedRealtimeNanos(), TimeUnit.NANOSECONDS));
        a3.f();
        this.e.a(Duration.between(now2, Instant.now()), 3, this.g, e());
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        this.g = false;
        ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 227, "VkpOcrEngine.java")).L("OCR time: recognize: %d ms (box = %dx%d, lines = %d)", Long.valueOf(elapsedRealtime2), Integer.valueOf(mlkVar8.e), Integer.valueOf(mlkVar8.f), Integer.valueOf(c.d.size()));
        ((lpe) ((lpe) lphVar2.f()).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 230, "VkpOcrEngine.java")).u("Running VKP OCR solution, total latency: %d ms", elapsedRealtime2);
        String str = null;
        if (c != null && (c.b & 64) != 0) {
            mlp mlpVar = c.f;
            if (mlpVar == null) {
                mlpVar = mlp.a;
            }
            if (!mlpVar.b.isEmpty()) {
                mlp mlpVar2 = c.f;
                if (mlpVar2 == null) {
                    mlpVar2 = mlp.a;
                }
                str = mlpVar2.b;
            }
        }
        if (str != null) {
            lpe lpeVar2 = (lpe) ((lpe) lphVar2.h()).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 233, "VkpOcrEngine.java");
            mlp mlpVar3 = c.f;
            if (mlpVar3 == null) {
                mlpVar3 = mlp.a;
            }
            lpeVar2.v("OCR Error: %s", mlpVar3.b);
        }
        ((lpe) lphVar2.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 235, "VkpOcrEngine.java")).t("OCR lib: recognize returned %d lines", c.d.size());
        if (lphVar2.m().S()) {
            for (int i15 = 0; i15 < c.d.size(); i15++) {
                if ((((mlo) c.d.get(i15)).b & 4) != 0) {
                    lpe lpeVar3 = (lpe) b.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/VkpOcrEngine", "recognize", 243, "VkpOcrEngine.java");
                    Integer valueOf = Integer.valueOf(i15);
                    if ((((mlo) c.d.get(i15)).b & 8192) != 0) {
                        i = ((mlo) c.d.get(i15)).g;
                    } else {
                        i = 0;
                    }
                    Integer valueOf2 = Integer.valueOf(i);
                    mlk mlkVar19 = ((mlo) c.d.get(i15)).e;
                    if (mlkVar19 == null) {
                        mlkVar19 = mlk.a;
                    }
                    lpeVar3.L("OCR lib: lines[%d]: block %d %s: %s", valueOf, valueOf2, d(mlkVar19), ((mlo) c.d.get(i15)).f);
                }
            }
        }
        return c;
    }

    public final synchronized void c() {
        this.f.d();
        this.a = true;
        this.g = true;
    }
}
