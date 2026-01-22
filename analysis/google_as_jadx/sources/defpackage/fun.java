package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.google.android.as.R;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fun  reason: default package */
/* loaded from: classes.dex */
public final class fun implements fuk {
    private static final lph a = flo.a;
    private static final fnv b = new fnv(foy.a, new HashMap(), new HashMap());
    private static final Locale c = efx.a("EN");
    private final Context d;
    private final fus e;
    private final fuj f;
    private final Set g;
    private final efw h;
    private final hdy i;
    private final gcr j;
    private ful k = null;
    private final ftc l;
    private final ftc m;
    private final nzn n;

    public fun(Context context, ftc ftcVar, fus fusVar, fuj fujVar, nzn nznVar, ftc ftcVar2, Set set, efw efwVar, hdy hdyVar, gcr gcrVar) {
        this.d = context;
        this.l = ftcVar;
        this.e = fusVar;
        this.n = nznVar;
        this.m = ftcVar2;
        this.f = fujVar;
        this.g = set;
        this.h = efwVar;
        this.i = hdyVar;
        this.j = gcrVar;
    }

    private final foz c(Map map, Map map2, int i, fow fowVar, gcs gcsVar) {
        fpt a2 = this.j.a(gcsVar);
        mns createBuilder = foz.a.createBuilder();
        fpk.e(createBuilder, lgq.m(a2), map, map2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        foz fozVar = (foz) mnzVar;
        fozVar.b |= 64;
        fozVar.k = i;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        foz fozVar2 = (foz) mnzVar2;
        fozVar2.s = 3;
        fozVar2.b |= 16384;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        foz fozVar3 = (foz) createBuilder.b;
        fozVar3.b |= 512;
        fozVar3.n = 2;
        String d = this.j.d(gcsVar);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        foz fozVar4 = (foz) createBuilder.b;
        d.getClass();
        fozVar4.b = 2 | fozVar4.b;
        fozVar4.f = d;
        mns createBuilder2 = fpa.a.createBuilder();
        createBuilder2.I(fowVar);
        createBuilder2.H(0);
        createBuilder.al(createBuilder2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        foz fozVar5 = (foz) mnzVar3;
        fozVar5.b |= 2048;
        fozVar5.p = 0;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        foz fozVar6 = (foz) createBuilder.b;
        fozVar6.b |= 4096;
        fozVar6.q = 0;
        return (foz) createBuilder.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x07f2, code lost:
        if (defpackage.fpu.b.contains(((defpackage.fpt) r1.get(0)).a.toUpperCase(java.util.Locale.ENGLISH)) == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x07fc, code lost:
        if (defpackage.fpu.a.contains(r3.f) != false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x07ff, code lost:
        r22 = r0;
        r21 = r13;
        r23 = r14;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0808, code lost:
        r1 = r3.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x080e, code lost:
        if (r1.isEmpty() == false) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0811, code lost:
        r1 = ((defpackage.fpt) r1.get(0)).b;
        r4 = ((defpackage.lmc) r1).c;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0820, code lost:
        if (r5 >= r4) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0822, code lost:
        r6 = ((defpackage.fps) r1.get(r5)).c.isPresent();
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0830, code lost:
        if (r6 == false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0838, code lost:
        if (r3.e.isEmpty() == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x083a, code lost:
        r22 = r0;
        r21 = r13;
        r23 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0841, code lost:
        r1 = r3.c;
        r4 = r3.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0845, code lost:
        if (r4 == null) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x084d, code lost:
        if (defpackage.knj.u("Translate_DISABLED", r4) == false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x084f, code lost:
        r37 = "Translate_DISABLED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0852, code lost:
        r37 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0858, code lost:
        if (android.text.TextUtils.isEmpty(r37) == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x085b, code lost:
        r23 = r14;
        r21 = r13;
        r22 = r0;
        r3 = defpackage.fpx.a(r3.a, r3.b, r37, r3.d, r3.e, r3.l, r3.f, r3.h, r3.j, r3.k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x088e, code lost:
        if (r3 == null) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x089a, code lost:
        if (r51.getPackageName().equals(r3.j) != false) goto L262;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x08bd  */
    @Override // defpackage.fuk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fnv a(ComponentName componentName, Bitmap bitmap, fnk fnkVar, boolean z) {
        String str;
        String str2;
        long j;
        nzn nznVar;
        fnk fnkVar2;
        String str3;
        String str4;
        String str5;
        String str6;
        long j2;
        mns mnsVar;
        List list;
        boolean z2;
        fun funVar;
        String b2;
        Locale locale;
        boolean z3;
        int i;
        fnp fnpVar;
        String str7;
        fnp fnpVar2;
        String str8;
        String str9;
        fpy fpyVar;
        boolean z4;
        boolean z5;
        fpx c2;
        List list2;
        fnp fnpVar3;
        String str10;
        int i2;
        fpw fpwVar;
        boolean z6;
        mns mnsVar2;
        String str11;
        String str12;
        String str13;
        String str14;
        int B;
        boolean z7;
        int i3;
        fow fowVar;
        int ac;
        lph lphVar = a;
        String str15 = "matchEntities";
        String str16 = "ImageScreenMatcher.java";
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher", "matchEntities", 146, "ImageScreenMatcher.java")).s("Matchmaking entities - begin.");
        fnq fnqVar = fnkVar.a;
        String str17 = fnqVar.c;
        long j3 = fnqVar.d;
        if (fnqVar.e.size() == 0) {
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher", "matchEntities", 150, "ImageScreenMatcher.java")).v("No content data found for session-id = %s", str17);
            mns createBuilder = fmz.a.createBuilder();
            ftc ftcVar = this.m;
            fnv fnvVar = b;
            fne d = ftcVar.d(fnvVar.a);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmz fmzVar = (fmz) createBuilder.b;
            d.getClass();
            fmzVar.d = d;
            fmzVar.c = 6;
            String packageName = componentName.getPackageName();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            fmz fmzVar2 = (fmz) mnzVar;
            packageName.getClass();
            fmzVar2.b |= 8;
            fmzVar2.g = packageName;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            fmz fmzVar3 = (fmz) mnzVar2;
            str17.getClass();
            fmzVar3.b |= 2;
            fmzVar3.e = str17;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            fmz fmzVar4 = (fmz) createBuilder.b;
            fmzVar4.b |= 4;
            fmzVar4.f = j3;
            fmz fmzVar5 = (fmz) createBuilder.m();
            if (!this.g.isEmpty()) {
                nzn nznVar2 = new nzn(foy.a.createBuilder(), (Map) new HashMap(), (Map) new HashMap());
                lnq it = ((lmi) this.g).iterator();
                while (it.hasNext()) {
                    ((boz) it.next()).b();
                }
                return nznVar2.T();
            }
            return fnvVar;
        }
        fnq fnqVar2 = fnkVar.a;
        componentName.getPackageName();
        this.e.d();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        mns createBuilder2 = foy.a.createBuilder();
        int i4 = 0;
        while (true) {
            if (i4 >= fnqVar2.e.size()) {
                str = "com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher";
                str2 = str17;
                j = j3;
                nznVar = null;
                break;
            }
            fnp fnpVar4 = (fnp) fnqVar2.e.get(i4);
            moo mooVar = fnpVar4.c;
            fnq fnqVar3 = fnqVar2;
            int i5 = 0;
            while (i5 < fnpVar4.d.size()) {
                fnt fntVar = (fnt) fnpVar4.d.get(i5);
                fnp fnpVar5 = fnpVar4;
                Iterator it2 = fntVar.c.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = it2;
                    int intValue = ((Integer) it2.next()).intValue();
                    if (intValue >= 0 && intValue < mooVar.size()) {
                        fowVar = (fow) mooVar.get(intValue);
                        int B2 = dor.B(fowVar.e);
                        if (B2 != 0) {
                            moo mooVar2 = mooVar;
                            if (B2 == 3 && (fowVar.b & 1) != 0 && ((ac = dor.ac(fntVar.h)) == 0 || ac != 4)) {
                                i3 = intValue;
                                break;
                            }
                            it2 = it3;
                            mooVar = mooVar2;
                        }
                    }
                    it2 = it3;
                }
                i5++;
                fnpVar4 = fnpVar5;
            }
            i3 = -1;
            fowVar = null;
            if (fowVar != null) {
                String ab = dor.ab("sel_");
                String ab2 = dor.ab("ent_group_");
                j = j3;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar3 = createBuilder2.b;
                foy foyVar = (foy) mnzVar3;
                str2 = str17;
                foyVar.b |= 1;
                foyVar.c = ab2;
                if (!mnzVar3.isMutable()) {
                    createBuilder2.o();
                }
                foy foyVar2 = (foy) createBuilder2.b;
                foyVar2.b |= 2;
                foyVar2.d = true;
                mns createBuilder3 = foz.a.createBuilder();
                String ab3 = dor.ab("ent_");
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar4 = createBuilder3.b;
                foz fozVar = (foz) mnzVar4;
                str = "com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher";
                fozVar.b |= 1;
                fozVar.c = ab3;
                if (!mnzVar4.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar5 = createBuilder3.b;
                foz fozVar2 = (foz) mnzVar5;
                fozVar2.b |= 2;
                fozVar2.f = "";
                if (!mnzVar5.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar6 = createBuilder3.b;
                foz fozVar3 = (foz) mnzVar6;
                fozVar3.b |= 8;
                fozVar3.h = "IMAGE_CLASSIFIER";
                if (!mnzVar6.isMutable()) {
                    createBuilder3.o();
                }
                foz fozVar4 = (foz) createBuilder3.b;
                fozVar4.b |= 4;
                fozVar4.g = "UNKNOWN_ANNOTATION_TYPE";
                String name = mfa.UNKNOWN_VERTICAL_TYPE.name();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar7 = createBuilder3.b;
                foz fozVar5 = (foz) mnzVar7;
                name.getClass();
                fozVar5.b |= 16;
                fozVar5.i = name;
                if (!mnzVar7.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar8 = createBuilder3.b;
                foz fozVar6 = (foz) mnzVar8;
                fozVar6.b |= 64;
                fozVar6.k = i4;
                if (!mnzVar8.isMutable()) {
                    createBuilder3.o();
                }
                foz fozVar7 = (foz) createBuilder3.b;
                fozVar7.b |= 128;
                fozVar7.l = i5;
                mns createBuilder4 = fpa.a.createBuilder();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                fpa fpaVar = (fpa) createBuilder4.b;
                fpaVar.b |= 1;
                fpaVar.d = ab;
                createBuilder4.I(fowVar);
                createBuilder4.H(i3);
                createBuilder3.al(createBuilder4);
                Rect rect = new Rect();
                fpg fpgVar = fowVar.c;
                if (fpgVar == null) {
                    fpgVar = fpg.a;
                }
                float f = fpgVar.c;
                float f2 = fpgVar.d;
                rect.set((int) f, (int) f2, (int) (f + fpgVar.e), (int) (f2 + fpgVar.f));
                Context context = this.d;
                gcr gcrVar = this.j;
                boolean z8 = ((fte) this.i.f()).k;
                lgl lglVar = new lgl();
                if (z8) {
                    Drawable drawable = context.getDrawable(R.drawable.image_search_icon);
                    Intent className = new Intent().setFlags(268435456).setClassName("com.google.android.as", "com.google.android.apps.miphone.aiai.matchmaker.searchImageIntentReceiver");
                    String string = context.getString(R.string.search_image);
                    oto otoVar = new oto(null, null, null, null);
                    otoVar.j(className);
                    otoVar.i(drawable);
                    lglVar.h(new fpm(string, lgq.m(otoVar.h()), false));
                } else if (z) {
                    lglVar.h(gcrVar.a(gcs.OVERVIEW_VISUAL_SEARCH_CHIP));
                }
                lglVar.h(dor.T(context.getString(R.string.share), new Intent().setFlags(268435456).setClassName("com.google.android.as", "com.google.android.apps.miphone.aiai.matchmaker.ImageIntentReceiver")));
                fpk.e(createBuilder3, lglVar.f(), hashMap, hashMap2);
                createBuilder2.ak(createBuilder3);
                mns createBuilder5 = fpc.a.createBuilder();
                boolean z9 = !hashMap.isEmpty();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                fpc fpcVar = (fpc) createBuilder5.b;
                fpcVar.b |= 2;
                fpcVar.d = z9;
                boolean z10 = !hashMap2.isEmpty();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                fpc fpcVar2 = (fpc) createBuilder5.b;
                fpcVar2.b |= 1;
                fpcVar2.c = z10;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                foy foyVar3 = (foy) createBuilder2.b;
                fpc fpcVar3 = (fpc) createBuilder5.m();
                fpcVar3.getClass();
                foyVar3.h = fpcVar3;
                foyVar3.b |= 16;
                for (Map.Entry entry : hashMap2.entrySet()) {
                    this.n.H((String) entry.getKey(), (PendingIntent) entry.getValue());
                }
                nznVar = new nzn(createBuilder2, (Map) hashMap, (Map) hashMap2);
            } else {
                i4++;
                fnqVar2 = fnqVar3;
            }
        }
        if (nznVar != null) {
            lnq it4 = ((lmi) this.g).iterator();
            while (it4.hasNext()) {
                ((boz) it4.next()).b();
            }
            fnv T = nznVar.T();
            String str18 = str2;
            ((lpe) a.l().j(str, "matchEntities", 182, "ImageScreenMatcher.java")).v("Matchmaking entities - found image based entities session-id = %s", str18);
            mns createBuilder6 = fmz.a.createBuilder();
            fne d2 = this.m.d(T.a);
            if (!createBuilder6.b.isMutable()) {
                createBuilder6.o();
            }
            fmz fmzVar6 = (fmz) createBuilder6.b;
            d2.getClass();
            fmzVar6.d = d2;
            fmzVar6.c = 6;
            String packageName2 = componentName.getPackageName();
            if (!createBuilder6.b.isMutable()) {
                createBuilder6.o();
            }
            mnz mnzVar9 = createBuilder6.b;
            fmz fmzVar7 = (fmz) mnzVar9;
            packageName2.getClass();
            fmzVar7.b |= 8;
            fmzVar7.g = packageName2;
            if (!mnzVar9.isMutable()) {
                createBuilder6.o();
            }
            mnz mnzVar10 = createBuilder6.b;
            fmz fmzVar8 = (fmz) mnzVar10;
            str18.getClass();
            fmzVar8.b |= 2;
            fmzVar8.e = str18;
            if (!mnzVar10.isMutable()) {
                createBuilder6.o();
            }
            fmz fmzVar9 = (fmz) createBuilder6.b;
            fmzVar9.b |= 4;
            fmzVar9.f = j;
            fmz fmzVar10 = (fmz) createBuilder6.m();
            return T;
        }
        long j4 = j;
        String str19 = str2;
        String str20 = str;
        mns createBuilder7 = foy.a.createBuilder();
        String ab4 = dor.ab("ent_group_");
        if (!createBuilder7.b.isMutable()) {
            createBuilder7.o();
        }
        mnz mnzVar11 = createBuilder7.b;
        foy foyVar4 = (foy) mnzVar11;
        foyVar4.b |= 1;
        foyVar4.c = ab4;
        if (!mnzVar11.isMutable()) {
            createBuilder7.o();
        }
        foy foyVar5 = (foy) createBuilder7.b;
        foyVar5.b |= 2;
        foyVar5.d = true;
        ful fulVar = this.k;
        if (fulVar != null && fulVar.a.equals(str19)) {
            list = this.k.d;
            fnkVar2 = fnkVar;
            if (fnkVar2.a.e.size() == ((lmc) list).c) {
                str3 = str20;
                str4 = "matchEntities";
                str5 = "ImageScreenMatcher.java";
                str6 = str19;
                j2 = j4;
                mnsVar = createBuilder7;
            } else {
                throw new AssertionError("Did not find a 1:1 mapping of contentsData.contents to screenTexts.");
            }
        } else {
            fnkVar2 = fnkVar;
            fnq fnqVar4 = fnkVar2.a;
            int i6 = fpk.a;
            ArrayList arrayList = new ArrayList(fnqVar4.e.size());
            Iterator it5 = fnqVar4.e.iterator();
            while (it5.hasNext()) {
                fnp fnpVar6 = (fnp) it5.next();
                int i7 = lgq.d;
                lgl lglVar2 = new lgl();
                Iterator it6 = fnpVar6.c.iterator();
                while (it6.hasNext()) {
                    fow fowVar2 = (fow) it6.next();
                    fpg fpgVar2 = fowVar2.c;
                    if (fpgVar2 == null) {
                        fpgVar2 = fpg.a;
                    }
                    Iterator it7 = it5;
                    String str21 = fowVar2.d;
                    Iterator it8 = it6;
                    int i8 = fowVar2.i;
                    long j5 = j4;
                    int i9 = fowVar2.j;
                    int i10 = fowVar2.f;
                    int i11 = fowVar2.h;
                    String str22 = str19;
                    float f3 = fpgVar2.c;
                    String str23 = str20;
                    float f4 = fpgVar2.d;
                    lglVar2.h(new fpo(str21, new Rect((int) f3, (int) f4, (int) (f3 + fpgVar2.e), (int) (f4 + fpgVar2.f)), i8, i9, i10, i11));
                    it5 = it7;
                    it6 = it8;
                    j4 = j5;
                    createBuilder7 = createBuilder7;
                    str19 = str22;
                    str20 = str23;
                    str15 = str15;
                    str16 = str16;
                }
                arrayList.add(new fpn(fnpVar6.e, lglVar2.f()));
                it5 = it5;
            }
            str3 = str20;
            str4 = str15;
            str5 = str16;
            str6 = str19;
            j2 = j4;
            mnsVar = createBuilder7;
            list = arrayList;
        }
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        moo<fnp> mooVar3 = fnkVar2.a.e;
        int i12 = fpr.a;
        loop6: for (fnp fnpVar7 : mooVar3) {
            for (int i13 = 0; i13 < fnpVar7.d.size(); i13++) {
                int ac2 = dor.ac(((fnt) fnpVar7.d.get(i13)).h);
                if (ac2 == 0) {
                    ac2 = 1;
                }
                if (ac2 == 4 || ac2 == 5) {
                    z2 = true;
                    break loop6;
                }
            }
        }
        z2 = false;
        int i14 = 0;
        fnp fnpVar8 = null;
        fnp fnpVar9 = null;
        while (i14 < list.size()) {
            fnp fnpVar10 = (fnp) fnkVar2.a.e.get(i14);
            if (z) {
                if (z2) {
                    if (bitmap != null && fnpVar10.d.size() > 0) {
                        int ac3 = dor.ac(((fnt) fnpVar10.d.get(0)).h);
                        if (ac3 == 0) {
                            ac3 = 1;
                        }
                        if (fpr.a(ac3) && fnpVar10.c.size() == 1 && (B = dor.B(((fow) fnpVar10.c.get(0)).e)) != 0 && B == 3) {
                            String str24 = ((fow) fnpVar10.c.get(0)).d;
                            int hashCode = str24.hashCode();
                            if (hashCode != 190235184) {
                                if (hashCode == 549229808 && str24.equals("Image_Chip")) {
                                    z7 = true;
                                    if (!z7) {
                                        if (z7) {
                                            list2 = list;
                                            z6 = z2;
                                            mnsVar2 = mnsVar;
                                            str10 = str6;
                                            str12 = str4;
                                            str14 = str5;
                                            fnpVar10 = fnpVar8;
                                            str11 = str3;
                                            fnpVar2 = fnpVar10;
                                        }
                                        list2 = list;
                                        z6 = z2;
                                        fnpVar3 = fnpVar8;
                                        mnsVar2 = mnsVar;
                                        str10 = str6;
                                        str11 = str3;
                                        str12 = str4;
                                        fnpVar2 = fnpVar9;
                                        str14 = str5;
                                    } else {
                                        list2 = list;
                                        z6 = z2;
                                        mnsVar2 = mnsVar;
                                        str10 = str6;
                                        str11 = str3;
                                        str12 = str4;
                                        fnpVar2 = fnpVar9;
                                        str14 = str5;
                                    }
                                    i14++;
                                    fnkVar2 = fnkVar;
                                    mnsVar = mnsVar2;
                                    str4 = str12;
                                    str5 = str14;
                                    list = list2;
                                    str6 = str10;
                                    z2 = z6;
                                    fnpVar9 = fnpVar2;
                                    str3 = str11;
                                    fnpVar8 = fnpVar10;
                                }
                                z7 = true;
                                if (!z7) {
                                }
                                i14++;
                                fnkVar2 = fnkVar;
                                mnsVar = mnsVar2;
                                str4 = str12;
                                str5 = str14;
                                list = list2;
                                str6 = str10;
                                z2 = z6;
                                fnpVar9 = fnpVar2;
                                str3 = str11;
                                fnpVar8 = fnpVar10;
                            } else {
                                if (str24.equals("FullScreen_Chip")) {
                                    z7 = false;
                                    if (!z7) {
                                    }
                                    i14++;
                                    fnkVar2 = fnkVar;
                                    mnsVar = mnsVar2;
                                    str4 = str12;
                                    str5 = str14;
                                    list = list2;
                                    str6 = str10;
                                    z2 = z6;
                                    fnpVar9 = fnpVar2;
                                    str3 = str11;
                                    fnpVar8 = fnpVar10;
                                }
                                z7 = true;
                                if (!z7) {
                                }
                                i14++;
                                fnkVar2 = fnkVar;
                                mnsVar = mnsVar2;
                                str4 = str12;
                                str5 = str14;
                                list = list2;
                                str6 = str10;
                                z2 = z6;
                                fnpVar9 = fnpVar2;
                                str3 = str11;
                                fnpVar8 = fnpVar10;
                            }
                            fnpVar10 = fnpVar3;
                            i14++;
                            fnkVar2 = fnkVar;
                            mnsVar = mnsVar2;
                            str4 = str12;
                            str5 = str14;
                            list = list2;
                            str6 = str10;
                            z2 = z6;
                            fnpVar9 = fnpVar2;
                            str3 = str11;
                            fnpVar8 = fnpVar10;
                        }
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = z2;
            }
            fpw fpwVar2 = (fpw) list.get(i14);
            int i15 = 0;
            while (i15 < fnpVar10.d.size()) {
                fnt fntVar2 = (fnt) fnpVar10.d.get(i15);
                int ac4 = dor.ac(fntVar2.h);
                if (ac4 == 0) {
                    i = 1;
                } else {
                    i = ac4;
                }
                fpy b3 = fpk.b(fpwVar2, fntVar2.c);
                if (b3 == null) {
                    if (z3) {
                        String str25 = str3;
                        String str26 = str4;
                        String str27 = str5;
                        ((lpe) a.l().j(str25, str26, 248, str27)).s(" --- Chips - no screen text span!");
                        list2 = list;
                        i2 = i15;
                        fpwVar = fpwVar2;
                        z6 = z2;
                        fnpVar3 = fnpVar8;
                        fnpVar2 = fnpVar9;
                        fnpVar = fnpVar10;
                        str10 = str6;
                        str12 = str26;
                        str11 = str25;
                        str14 = str27;
                        mnsVar2 = mnsVar;
                    } else {
                        list2 = list;
                        i2 = i15;
                        fpwVar = fpwVar2;
                        z6 = z2;
                        fnpVar3 = fnpVar8;
                        fnpVar = fnpVar10;
                        mnsVar2 = mnsVar;
                        str10 = str6;
                        str11 = str3;
                        str12 = str4;
                        fnpVar2 = fnpVar9;
                        str14 = str5;
                    }
                } else {
                    fnpVar = fnpVar10;
                    String str28 = str3;
                    String str29 = str4;
                    String str30 = str5;
                    ful fulVar2 = this.k;
                    if (fulVar2 != null) {
                        str7 = str29;
                        fnpVar2 = fnpVar9;
                        str8 = str6;
                        if (fulVar2.a.equals(str8)) {
                            fpy fpyVar2 = fulVar2.b;
                            str9 = str28;
                            str5 = str30;
                            if (fpyVar2.b == b3.b && fpyVar2.c == b3.c) {
                                fpyVar = fulVar2.c;
                                if (!z3) {
                                    if (fpr.a(i)) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    z5 = true;
                                } else {
                                    z4 = false;
                                    z5 = false;
                                }
                                c2 = this.e.c(fpwVar2.b(), fpyVar, b3, z4, componentName.getPackageName());
                                if (!z4) {
                                    lgq lgqVar = c2.e;
                                    lhz lhzVar = fpu.a;
                                    if (!lgqVar.isEmpty()) {
                                    }
                                } else {
                                    list2 = list;
                                    fnpVar3 = fnpVar8;
                                    str10 = str8;
                                }
                                str13 = fntVar2.d;
                                if (str13.isEmpty()) {
                                    str13 = dor.ab("sel_");
                                }
                                if (fpk.c(fpwVar2, c2.b).equals(fntVar2.c)) {
                                    z6 = z2;
                                    String str31 = str13;
                                    str12 = str7;
                                    str11 = str9;
                                    str14 = str5;
                                    i2 = i15;
                                    fpwVar = fpwVar2;
                                    mnsVar2 = mnsVar;
                                    mnsVar2.E(fpk.d(fpwVar2, new fpp(c2.a, c2.b, c2.c, i15, c2.e, c2.l, c2.f, c2.g, c2.h, c2.i, c2.j, c2.k), i14, hashMap3, hashMap4, i, str31));
                                    if (((foy) mnsVar2.b).e.size() > 0 && z5) {
                                        break;
                                    }
                                }
                                i2 = i15;
                                fpwVar = fpwVar2;
                                z6 = z2;
                                mnsVar2 = mnsVar;
                                str11 = str9;
                                str12 = str7;
                                str14 = str5;
                            }
                        } else {
                            str9 = str28;
                            str5 = str30;
                        }
                    } else {
                        str7 = str29;
                        str5 = str30;
                        fnpVar2 = fnpVar9;
                        str8 = str6;
                        str9 = str28;
                    }
                    fpyVar = b3;
                    if (!z3) {
                    }
                    c2 = this.e.c(fpwVar2.b(), fpyVar, b3, z4, componentName.getPackageName());
                    if (!z4) {
                    }
                    str13 = fntVar2.d;
                    if (str13.isEmpty()) {
                    }
                    if (fpk.c(fpwVar2, c2.b).equals(fntVar2.c)) {
                    }
                    i2 = i15;
                    fpwVar = fpwVar2;
                    z6 = z2;
                    mnsVar2 = mnsVar;
                    str11 = str9;
                    str12 = str7;
                    str14 = str5;
                }
                i15 = i2 + 1;
                fpwVar2 = fpwVar;
                mnsVar = mnsVar2;
                str4 = str12;
                str5 = str14;
                list = list2;
                str6 = str10;
                z2 = z6;
                fnpVar10 = fnpVar;
                fnpVar9 = fnpVar2;
                str3 = str11;
                fnpVar8 = fnpVar3;
            }
            list2 = list;
            z6 = z2;
            fnpVar3 = fnpVar8;
            mnsVar2 = mnsVar;
            str10 = str6;
            str11 = str3;
            str12 = str4;
            fnpVar2 = fnpVar9;
            str14 = str5;
            fnpVar10 = fnpVar3;
            i14++;
            fnkVar2 = fnkVar;
            mnsVar = mnsVar2;
            str4 = str12;
            str5 = str14;
            list = list2;
            str6 = str10;
            z2 = z6;
            fnpVar9 = fnpVar2;
            str3 = str11;
            fnpVar8 = fnpVar10;
        }
        List list3 = list;
        boolean z11 = z2;
        fnp fnpVar11 = fnpVar8;
        mns mnsVar3 = mnsVar;
        String str32 = str6;
        String str33 = str3;
        String str34 = str4;
        fnp fnpVar12 = fnpVar9;
        String str35 = str5;
        if (z11) {
            if (list3.isEmpty()) {
                b2 = null;
            } else {
                b2 = ((fpw) list3.get(0)).b();
            }
            ArrayList arrayList2 = new ArrayList();
            for (foz fozVar8 : DesugarCollections.unmodifiableList(((foy) mnsVar3.b).e)) {
                if (!fozVar8.c.isEmpty()) {
                    mns builder = fozVar8.toBuilder();
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    foz fozVar9 = (foz) builder.b;
                    fozVar9.s = 3;
                    fozVar9.b |= 16384;
                    fov fovVar = (fov) fozVar8.d.get(0);
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    foz fozVar10 = (foz) builder.b;
                    fovVar.getClass();
                    fozVar10.a();
                    fozVar10.d.set(0, fovVar);
                    arrayList2.add((foz) builder.m());
                }
            }
            if (arrayList2.isEmpty() && !componentName.getPackageName().equals("com.google.android.googlequicksearchbox")) {
                if (fnpVar11 != null && !TextUtils.isEmpty(b2)) {
                    funVar = this;
                    String b4 = funVar.e.b(b2);
                    if (!TextUtils.isEmpty(b4)) {
                        efw efwVar = funVar.h;
                        if (efwVar != null && efwVar.b() != null && !TextUtils.isEmpty(efwVar.b().a)) {
                            locale = efx.a(funVar.h.b().a);
                        } else {
                            locale = c;
                        }
                        if (!efx.a(b4).equals(locale)) {
                            fow fowVar3 = (fow) fnpVar11.c.get(0);
                            ((lpe) a.m().j(str33, "postProcessChipsEntities", 481, str35)).G("Chip --- Added Translate Chip for language : %s / %s", b4, locale);
                            arrayList2.add(c(hashMap3, hashMap4, fowVar3.h, fowVar3, gcs.OVERVIEW_TRANSLATE));
                        }
                    }
                } else {
                    funVar = this;
                }
                if (arrayList2.isEmpty() && fnpVar12 != null) {
                    ((lpe) a.m().j(str33, "postProcessChipsEntities", 497, str35)).s("Adding lens chip");
                    fow fowVar4 = (fow) fnpVar12.c.get(0);
                    arrayList2.add(c(hashMap3, hashMap4, fowVar4.h, fowVar4, gcs.OVERVIEW_VISUAL_SEARCH_CHIP));
                }
            } else {
                funVar = this;
            }
            if (!mnsVar3.b.isMutable()) {
                mnsVar3.o();
            }
            ((foy) mnsVar3.b).e = foy.emptyProtobufList();
            if (!arrayList2.isEmpty()) {
                foz fozVar11 = (foz) arrayList2.get(0);
                mns builder2 = fozVar11.toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                foz fozVar12 = (foz) builder2.b;
                fozVar12.s = 3;
                fozVar12.b |= 16384;
                builder2.F((fov) fozVar11.d.get(0));
                mnsVar3.E((foz) builder2.m());
            }
            boolean z12 = ((fte) funVar.i.f()).i;
            ((lpe) a.l().j(str33, "postProcessChipsEntities", 532, str35)).t("-- Proactive hints, total %d hints", ((foy) mnsVar3.b).e.size());
        } else {
            funVar = this;
        }
        ((lpe) a.l().j(str33, str34, 326, str35)).s("Matchmaking entities - end.");
        mns createBuilder8 = fpc.a.createBuilder();
        if (!createBuilder8.b.isMutable()) {
            createBuilder8.o();
        }
        mnz mnzVar12 = createBuilder8.b;
        fpc fpcVar4 = (fpc) mnzVar12;
        fpcVar4.b |= 2;
        fpcVar4.d = true;
        if (!mnzVar12.isMutable()) {
            createBuilder8.o();
        }
        fpc fpcVar5 = (fpc) createBuilder8.b;
        fpcVar5.b |= 1;
        fpcVar5.c = true;
        if (!mnsVar3.b.isMutable()) {
            mnsVar3.o();
        }
        foy foyVar6 = (foy) mnsVar3.b;
        fpc fpcVar6 = (fpc) createBuilder8.m();
        fpcVar6.getClass();
        foyVar6.h = fpcVar6;
        foyVar6.b |= 16;
        foy foyVar7 = (foy) mnsVar3.m();
        for (Map.Entry entry2 : hashMap4.entrySet()) {
            funVar.n.H((String) entry2.getKey(), (PendingIntent) entry2.getValue());
        }
        mns createBuilder9 = fmz.a.createBuilder();
        String packageName3 = componentName.getPackageName();
        if (!createBuilder9.b.isMutable()) {
            createBuilder9.o();
        }
        mnz mnzVar13 = createBuilder9.b;
        fmz fmzVar11 = (fmz) mnzVar13;
        packageName3.getClass();
        fmzVar11.b |= 8;
        fmzVar11.g = packageName3;
        if (!mnzVar13.isMutable()) {
            createBuilder9.o();
        }
        mnz mnzVar14 = createBuilder9.b;
        fmz fmzVar12 = (fmz) mnzVar14;
        str32.getClass();
        fmzVar12.b |= 2;
        fmzVar12.e = str32;
        if (!mnzVar14.isMutable()) {
            createBuilder9.o();
        }
        fmz fmzVar13 = (fmz) createBuilder9.b;
        fmzVar13.b |= 4;
        fmzVar13.f = j2;
        fne d3 = funVar.m.d(foyVar7);
        if (!createBuilder9.b.isMutable()) {
            createBuilder9.o();
        }
        fmz fmzVar14 = (fmz) createBuilder9.b;
        d3.getClass();
        fmzVar14.d = d3;
        fmzVar14.c = 6;
        fmz fmzVar15 = (fmz) createBuilder9.m();
        nzn nznVar3 = new nzn(foyVar7.toBuilder(), (Map) hashMap3, (Map) hashMap4);
        lnq it9 = ((lmi) funVar.g).iterator();
        while (it9.hasNext()) {
            ((boz) it9.next()).b();
        }
        return nznVar3.T();
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x05d4, code lost:
        if (r5.a.equals(r6) == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02d5, code lost:
        if (java.lang.Double.compare((r14 * r14) + (r11 * r11), (r0 * r0) + (r5 * r5)) == 1) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x058d  */
    @Override // defpackage.fuk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fnk b(ComponentName componentName, Bitmap bitmap, fon fonVar, String str, boolean z) {
        mns mnsVar;
        String str2;
        String str3;
        String str4;
        fnq fnqVar;
        int i;
        fpy fpqVar;
        fpy a2;
        List singletonList;
        mns createBuilder;
        int i2;
        int i3;
        int i4;
        String str5;
        List list;
        fpw fpwVar;
        List list2;
        nzn nznVar;
        ArrayList arrayList;
        fpw fpwVar2;
        String str6;
        RectF rectF;
        fpy fpyVar;
        fpv fpvVar;
        double d;
        fun funVar = this;
        String str7 = str;
        foo fooVar = fonVar.a;
        nzn nznVar2 = new nzn(fooVar);
        long j = fooVar.c;
        lph lphVar = a;
        String str8 = "com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher";
        String str9 = "extractContent";
        String str10 = "ImageScreenMatcher.java";
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher", "extractContent", 371, "ImageScreenMatcher.java")).v("Extracting content - begin has focus rect? %s", Boolean.valueOf((fooVar.b & 2) != 0));
        mns createBuilder2 = fnq.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        fnq fnqVar2 = (fnq) mnzVar;
        fnqVar2.b |= 1;
        fnqVar2.c = str7;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        fnq fnqVar3 = (fnq) createBuilder2.b;
        fnqVar3.b |= 2;
        fnqVar3.d = j;
        Rect a3 = z ? funVar.f.a(bitmap, nznVar2) : null;
        String str11 = "sel_";
        if (a3 != null) {
            ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher", "extractContent", 384, "ImageScreenMatcher.java")).v("Image selection found @ %s", a3.toShortString());
            mns createBuilder3 = fnp.a.createBuilder();
            mns createBuilder4 = fow.a.createBuilder();
            fpg X = dor.X(a3);
            if (!createBuilder4.b.isMutable()) {
                createBuilder4.o();
            }
            mnz mnzVar2 = createBuilder4.b;
            fow fowVar = (fow) mnzVar2;
            X.getClass();
            fowVar.c = X;
            fowVar.b |= 1;
            if (!mnzVar2.isMutable()) {
                createBuilder4.o();
            }
            mnz mnzVar3 = createBuilder4.b;
            fow fowVar2 = (fow) mnzVar3;
            fowVar2.b |= 2;
            fowVar2.d = "";
            if (!mnzVar3.isMutable()) {
                createBuilder4.o();
            }
            mnz mnzVar4 = createBuilder4.b;
            fow fowVar3 = (fow) mnzVar4;
            fowVar3.e = 2;
            fowVar3.b |= 4;
            if (!mnzVar4.isMutable()) {
                createBuilder4.o();
            }
            fow fowVar4 = (fow) createBuilder4.b;
            fowVar4.b |= 32;
            fowVar4.h = 0;
            fow fowVar5 = (fow) createBuilder4.m();
            mns createBuilder5 = fnt.a.createBuilder();
            String ab = dor.ab("sel_");
            if (!createBuilder5.b.isMutable()) {
                createBuilder5.o();
            }
            mnz mnzVar5 = createBuilder5.b;
            fnt fntVar = (fnt) mnzVar5;
            fntVar.b |= 1;
            fntVar.d = ab;
            if (!mnzVar5.isMutable()) {
                createBuilder5.o();
            }
            fnt fntVar2 = (fnt) createBuilder5.b;
            fntVar2.a();
            fntVar2.c.g(0);
            createBuilder3.aj(createBuilder5);
            createBuilder3.u(fowVar5);
            createBuilder2.w((fnp) createBuilder3.m());
            fnqVar = (fnq) createBuilder2.m();
            mns createBuilder6 = fmz.a.createBuilder();
            fnd h = ftc.h(fnqVar);
            if (!createBuilder6.b.isMutable()) {
                createBuilder6.o();
            }
            fmz fmzVar = (fmz) createBuilder6.b;
            h.getClass();
            fmzVar.d = h;
            fmzVar.c = 4;
            String packageName = componentName.getPackageName();
            if (!createBuilder6.b.isMutable()) {
                createBuilder6.o();
            }
            mnz mnzVar6 = createBuilder6.b;
            fmz fmzVar2 = (fmz) mnzVar6;
            packageName.getClass();
            fmzVar2.b |= 8;
            fmzVar2.g = packageName;
            if (!mnzVar6.isMutable()) {
                createBuilder6.o();
            }
            mnz mnzVar7 = createBuilder6.b;
            fmz fmzVar3 = (fmz) mnzVar7;
            fmzVar3.b |= 2;
            fmzVar3.e = str7;
            if (!mnzVar7.isMutable()) {
                createBuilder6.o();
            }
            fmz fmzVar4 = (fmz) createBuilder6.b;
            fmzVar4.b |= 4;
            fmzVar4.f = j;
            fmz fmzVar5 = (fmz) createBuilder6.m();
            if (!funVar.g.isEmpty()) {
                mns builder = fnqVar.toBuilder();
                lnq it = ((lmi) funVar.g).iterator();
                while (it.hasNext()) {
                    ((boz) it.next()).a();
                }
                return wq.l(builder);
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            List b2 = funVar.l.a().b(bitmap, fonVar);
            lnr listIterator = ((lgq) b2).listIterator();
            int i5 = 0;
            while (true) {
                double d2 = 0.0d;
                if (!listIterator.hasNext()) {
                    break;
                }
                fpw fpwVar3 = (fpw) listIterator.next();
                fpy fpyVar2 = fpy.a;
                RectF rectF2 = new RectF();
                lnr lnrVar = listIterator;
                lgq a4 = fpwVar3.a();
                long j2 = j;
                int i6 = ((lmc) a4).c;
                String str12 = str8;
                int i7 = 0;
                fpv fpvVar2 = null;
                mns mnsVar2 = createBuilder2;
                fpy fpyVar3 = fpyVar2;
                while (i7 < i6) {
                    lgq lgqVar = a4;
                    fpv fpvVar3 = (fpv) a4.get(i7);
                    int i8 = i6;
                    String str13 = fpvVar3.a;
                    String str14 = str9;
                    String str15 = str10;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= str13.length()) {
                            list2 = b2;
                            nznVar = nznVar2;
                            arrayList = arrayList2;
                            fpwVar2 = fpwVar3;
                            str6 = str11;
                            rectF = rectF2;
                            break;
                        } else if (dor.S(str13.charAt(i9))) {
                            rectF2.set(fpvVar3.b);
                            if (nznVar2.J()) {
                                double I = nznVar2.I(rectF2);
                                int i10 = (I > d2 ? 1 : (I == d2 ? 0 : -1));
                                if (i10 > 0) {
                                    list2 = b2;
                                    nznVar = nznVar2;
                                    arrayList = arrayList2;
                                    fpwVar2 = fpwVar3;
                                    d = I;
                                    str6 = str11;
                                    rectF = rectF2;
                                } else if (i10 == 0 && fpvVar2 != null) {
                                    fpg fpgVar = ((foo) nznVar2.c).d;
                                    if (fpgVar == null) {
                                        fpgVar = fpg.a;
                                    }
                                    d = I;
                                    Object obj = nznVar2.c;
                                    float f = fpgVar.c;
                                    fpg fpgVar2 = ((foo) obj).d;
                                    float f2 = f + ((fpgVar2 == null ? fpg.a : fpgVar2).e / 2.0f);
                                    float f3 = (fpgVar2 == null ? fpg.a : fpgVar2).d;
                                    if (fpgVar2 == null) {
                                        fpgVar2 = fpg.a;
                                    }
                                    nznVar = nznVar2;
                                    double d3 = f2;
                                    float f4 = f3 + (fpgVar2.f / 2.0f);
                                    str6 = str11;
                                    rectF = rectF2;
                                    double centerX = fpvVar2.b.centerX();
                                    fpvVar = fpvVar2;
                                    double centerY = fpvVar2.b.centerY();
                                    list2 = b2;
                                    fpyVar = fpyVar3;
                                    arrayList = arrayList2;
                                    fpwVar2 = fpwVar3;
                                    double d4 = f4;
                                    double centerY2 = fpvVar3.b.centerY() - d4;
                                    double centerX2 = fpvVar3.b.centerX() - d3;
                                    double d5 = centerY - d4;
                                    double d6 = centerX - d3;
                                }
                                fpyVar3 = new fpq(fpvVar3.c, fpvVar3.d, false, 0);
                                fpvVar2 = fpvVar3;
                                d2 = d;
                            }
                            list2 = b2;
                            nznVar = nznVar2;
                            fpyVar = fpyVar3;
                            arrayList = arrayList2;
                            fpwVar2 = fpwVar3;
                            fpvVar = fpvVar2;
                            str6 = str11;
                            rectF = rectF2;
                            fpvVar2 = fpvVar;
                            fpyVar3 = fpyVar;
                        } else {
                            i9++;
                        }
                    }
                    i7++;
                    i6 = i8;
                    a4 = lgqVar;
                    str9 = str14;
                    str10 = str15;
                    str11 = str6;
                    nznVar2 = nznVar;
                    rectF2 = rectF;
                    b2 = list2;
                    arrayList2 = arrayList;
                    fpwVar3 = fpwVar2;
                }
                List list3 = b2;
                nzn nznVar3 = nznVar2;
                ArrayList arrayList3 = arrayList2;
                fpw fpwVar4 = fpwVar3;
                String str16 = str9;
                String str17 = str10;
                String str18 = str11;
                String b3 = fpwVar4.b();
                int i11 = fpyVar3.b;
                if (i11 != 0 || fpyVar3.c != 0) {
                    while (i11 < b3.length() && i11 != fpyVar3.c && !dor.S(b3.charAt(i11))) {
                        i11++;
                    }
                    fpq fpqVar2 = new fpq(i11, fpyVar3.c, false, 0);
                    int i12 = fpqVar2.c;
                    while (i12 > 0 && i12 != fpqVar2.b) {
                        int i13 = i12 - 1;
                        if (dor.S(b3.charAt(i13))) {
                            break;
                        }
                        i12 = i13;
                    }
                    fpy Q = dor.Q(dor.Q(new fpq(fpqVar2.b, i12, false, 0), b3, false), b3, true);
                    int i14 = Q.b;
                    if (i14 != -1 && (i = Q.c) != -1) {
                        fpqVar = new fpq(i14, i, fpyVar3.d, fpyVar3.e);
                        funVar = this;
                        a2 = funVar.e.a(fpwVar4.b(), fpqVar);
                        if (!a2.b()) {
                            singletonList = Collections.emptyList();
                        } else {
                            singletonList = Collections.singletonList(a2);
                        }
                        int i15 = fpk.a;
                        createBuilder = fnp.a.createBuilder();
                        lgq a5 = fpwVar4.a();
                        i2 = ((lmc) a5).c;
                        for (i3 = 0; i3 < i2; i3++) {
                            fpv fpvVar4 = (fpv) a5.get(i3);
                            mns createBuilder7 = fow.a.createBuilder();
                            mns createBuilder8 = fpg.a.createBuilder();
                            float f5 = fpvVar4.b.left;
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            fpg fpgVar3 = (fpg) createBuilder8.b;
                            fpgVar3.b |= 1;
                            fpgVar3.c = f5;
                            float f6 = fpvVar4.b.top;
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            fpg fpgVar4 = (fpg) createBuilder8.b;
                            fpgVar4.b |= 2;
                            fpgVar4.d = f6;
                            float width = fpvVar4.b.width();
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            fpg fpgVar5 = (fpg) createBuilder8.b;
                            fpgVar5.b |= 4;
                            fpgVar5.e = width;
                            float height = fpvVar4.b.height();
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            fpg fpgVar6 = (fpg) createBuilder8.b;
                            fpgVar6.b |= 8;
                            fpgVar6.f = height;
                            fpg fpgVar7 = (fpg) createBuilder8.m();
                            if (!createBuilder7.b.isMutable()) {
                                createBuilder7.o();
                            }
                            mnz mnzVar8 = createBuilder7.b;
                            fow fowVar6 = (fow) mnzVar8;
                            fpgVar7.getClass();
                            fowVar6.c = fpgVar7;
                            fowVar6.b |= 1;
                            String str19 = fpvVar4.a;
                            if (!mnzVar8.isMutable()) {
                                createBuilder7.o();
                            }
                            mnz mnzVar9 = createBuilder7.b;
                            fow fowVar7 = (fow) mnzVar9;
                            fowVar7.b |= 2;
                            fowVar7.d = str19;
                            int i16 = fpvVar4.e;
                            if (!mnzVar9.isMutable()) {
                                createBuilder7.o();
                            }
                            mnz mnzVar10 = createBuilder7.b;
                            fow fowVar8 = (fow) mnzVar10;
                            fowVar8.b |= 8;
                            fowVar8.f = i16;
                            if (!mnzVar10.isMutable()) {
                                createBuilder7.o();
                            }
                            mnz mnzVar11 = createBuilder7.b;
                            fow fowVar9 = (fow) mnzVar11;
                            fowVar9.b |= 32;
                            fowVar9.h = i5;
                            if (!mnzVar11.isMutable()) {
                                createBuilder7.o();
                            }
                            fow fowVar10 = (fow) createBuilder7.b;
                            fowVar10.e = 1;
                            fowVar10.b |= 4;
                            createBuilder.u((fow) createBuilder7.m());
                        }
                        i4 = 0;
                        while (i4 < singletonList.size()) {
                            fpy fpyVar4 = (fpy) singletonList.get(i4);
                            if (fpyVar4.b()) {
                                fpwVar = fpwVar4;
                            } else {
                                fpwVar = fpwVar4;
                                List c2 = fpk.c(fpwVar, fpyVar4);
                                mns createBuilder9 = fnt.a.createBuilder();
                                String ab2 = dor.ab(str18);
                                if (!createBuilder9.b.isMutable()) {
                                    createBuilder9.o();
                                }
                                fnt fntVar3 = (fnt) createBuilder9.b;
                                fntVar3.b |= 1;
                                fntVar3.d = ab2;
                                createBuilder9.x(c2);
                                boolean z2 = fpyVar4.d;
                                if (!createBuilder9.b.isMutable()) {
                                    createBuilder9.o();
                                }
                                mnz mnzVar12 = createBuilder9.b;
                                fnt fntVar4 = (fnt) mnzVar12;
                                fntVar4.b |= 2;
                                fntVar4.e = z2;
                                int i17 = fpyVar4.e;
                                if (!mnzVar12.isMutable()) {
                                    createBuilder9.o();
                                }
                                fnt fntVar5 = (fnt) createBuilder9.b;
                                fntVar5.b |= 4;
                                fntVar5.f = i17;
                                createBuilder.aj(createBuilder9);
                            }
                            i4++;
                            fpwVar4 = fpwVar;
                        }
                        fpw fpwVar5 = fpwVar4;
                        String b4 = fpwVar5.b();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        fnp fnpVar = (fnp) createBuilder.b;
                        fnpVar.b |= 1;
                        fnpVar.e = b4;
                        arrayList3.add(createBuilder);
                        if (fpyVar3.b != fpyVar3.c || ((fnp) createBuilder.b).d.size() <= 0) {
                            str5 = str;
                            list = list3;
                        } else {
                            fpy b5 = fpk.b(fpwVar5, ((fnt) ((fnp) createBuilder.b).d.get(0)).c);
                            if (b5 != null) {
                                ful fulVar = funVar.k;
                                if (fulVar != null) {
                                    str5 = str;
                                } else {
                                    str5 = str;
                                }
                                list = list3;
                                funVar.k = new ful(str5, b5, a2, list);
                            } else {
                                str5 = str;
                            }
                            list = list3;
                        }
                        i5++;
                        listIterator = lnrVar;
                        str7 = str5;
                        b2 = list;
                        createBuilder2 = mnsVar2;
                        j = j2;
                        str8 = str12;
                        str9 = str16;
                        str10 = str17;
                        str11 = str18;
                        arrayList2 = arrayList3;
                        nznVar2 = nznVar3;
                    }
                }
                funVar = this;
                fpqVar = fpyVar3;
                a2 = funVar.e.a(fpwVar4.b(), fpqVar);
                if (!a2.b()) {
                }
                int i152 = fpk.a;
                createBuilder = fnp.a.createBuilder();
                lgq a52 = fpwVar4.a();
                i2 = ((lmc) a52).c;
                while (i3 < i2) {
                }
                i4 = 0;
                while (i4 < singletonList.size()) {
                }
                fpw fpwVar52 = fpwVar4;
                String b42 = fpwVar52.b();
                if (!createBuilder.b.isMutable()) {
                }
                fnp fnpVar2 = (fnp) createBuilder.b;
                fnpVar2.b |= 1;
                fnpVar2.e = b42;
                arrayList3.add(createBuilder);
                if (fpyVar3.b != fpyVar3.c) {
                }
                str5 = str;
                list = list3;
                i5++;
                listIterator = lnrVar;
                str7 = str5;
                b2 = list;
                createBuilder2 = mnsVar2;
                j = j2;
                str8 = str12;
                str9 = str16;
                str10 = str17;
                str11 = str18;
                arrayList2 = arrayList3;
                nznVar2 = nznVar3;
            }
            nzn nznVar4 = nznVar2;
            mns mnsVar3 = createBuilder2;
            long j3 = j;
            ArrayList arrayList4 = arrayList2;
            String str20 = str8;
            String str21 = str9;
            String str22 = str10;
            int i18 = -1;
            String str23 = str7;
            if (arrayList4.isEmpty()) {
                mnsVar = mnsVar3;
                str2 = str20;
                str3 = str21;
                str4 = str22;
            } else {
                str2 = str20;
                str3 = str21;
                str4 = str22;
                ((lpe) a.m().j(str2, str3, 412, str4)).t("Found %d text selections.", arrayList4.size());
                if (nznVar4.J()) {
                    int i19 = fpk.a;
                    int i20 = 0;
                    double d7 = 0.0d;
                    while (i20 < arrayList4.size()) {
                        mns mnsVar4 = (mns) arrayList4.get(i20);
                        Iterator it2 = DesugarCollections.unmodifiableList(((fnp) mnsVar4.b).d).iterator();
                        double d8 = 0.0d;
                        while (it2.hasNext()) {
                            fnt fntVar6 = (fnt) it2.next();
                            List unmodifiableList = DesugarCollections.unmodifiableList(((fnp) mnsVar4.b).c);
                            double d9 = -1.0d;
                            mns mnsVar5 = mnsVar4;
                            if (nznVar4.J()) {
                                RectF rectF3 = new RectF();
                                for (Integer num : fntVar6.c) {
                                    Iterator it3 = it2;
                                    fpg fpgVar8 = ((fow) unmodifiableList.get(num.intValue())).c;
                                    if (fpgVar8 == null) {
                                        fpgVar8 = fpg.a;
                                    }
                                    dor.Y(fpgVar8, rectF3);
                                    nzn nznVar5 = nznVar4;
                                    double I2 = nznVar5.I(rectF3);
                                    if (I2 >= 0.0d && I2 > d9) {
                                        d9 = I2;
                                    }
                                    nznVar4 = nznVar5;
                                    it2 = it3;
                                }
                            }
                            Iterator it4 = it2;
                            nzn nznVar6 = nznVar4;
                            if (d9 > d8) {
                                d8 = d9;
                            }
                            mnsVar4 = mnsVar5;
                            nznVar4 = nznVar6;
                            it2 = it4;
                        }
                        nzn nznVar7 = nznVar4;
                        if (d8 > 0.0d && d8 > d7) {
                            i18 = i20;
                            d7 = d8;
                        }
                        i20++;
                        nznVar4 = nznVar7;
                    }
                    if (i18 >= 0) {
                        for (int i21 = 0; i21 < arrayList4.size(); i21++) {
                            mns mnsVar6 = (mns) arrayList4.get(i21);
                            if (i18 != i21) {
                                if (!mnsVar6.b.isMutable()) {
                                    mnsVar6.o();
                                }
                                fnp fnpVar3 = fnp.a;
                                ((fnp) mnsVar6.b).d = fnp.emptyProtobufList();
                            }
                        }
                    }
                }
                mnsVar = mnsVar3;
                mnsVar.v(hie.S(arrayList4, new kza() { // from class: fum
                    @Override // defpackage.kza
                    public final Object a(Object obj2) {
                        return (fnp) ((mns) obj2).m();
                    }
                }));
            }
            ((lpe) a.l().j(str2, str3, 422, str4)).s("Extracted content - end.");
            fnqVar = (fnq) mnsVar.m();
            mns createBuilder10 = fmz.a.createBuilder();
            fnd h2 = ftc.h(fnqVar);
            if (!createBuilder10.b.isMutable()) {
                createBuilder10.o();
            }
            fmz fmzVar6 = (fmz) createBuilder10.b;
            h2.getClass();
            fmzVar6.d = h2;
            fmzVar6.c = 4;
            String packageName2 = componentName.getPackageName();
            if (!createBuilder10.b.isMutable()) {
                createBuilder10.o();
            }
            mnz mnzVar13 = createBuilder10.b;
            fmz fmzVar7 = (fmz) mnzVar13;
            packageName2.getClass();
            fmzVar7.b |= 8;
            fmzVar7.g = packageName2;
            if (!mnzVar13.isMutable()) {
                createBuilder10.o();
            }
            mnz mnzVar14 = createBuilder10.b;
            fmz fmzVar8 = (fmz) mnzVar14;
            fmzVar8.b |= 2;
            fmzVar8.e = str23;
            if (!mnzVar14.isMutable()) {
                createBuilder10.o();
            }
            fmz fmzVar9 = (fmz) createBuilder10.b;
            fmzVar9.b |= 4;
            fmzVar9.f = j3;
            fmz fmzVar10 = (fmz) createBuilder10.m();
            if (!funVar.g.isEmpty()) {
                mns builder2 = fnqVar.toBuilder();
                lnq it5 = ((lmi) funVar.g).iterator();
                while (it5.hasNext()) {
                    ((boz) it5.next()).a();
                }
                return wq.l(builder2);
            }
        }
        return new fnk(fnqVar);
    }
}
