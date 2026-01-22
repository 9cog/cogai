package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.as.R;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: gei  reason: default package */
/* loaded from: classes.dex */
public final class gei implements gcb {
    private static final lph a = flx.a;
    private final Context b;
    private final geh c;
    private final gep d;
    private final egz e;
    private final egr f;
    private final hdy g;

    public gei(Context context, bpq bpqVar, nvp nvpVar, gep gepVar, egz egzVar, egr egrVar, hdy hdyVar) {
        this.b = context;
        this.d = gepVar;
        this.c = new geh(bpqVar, nvpVar);
        this.e = egzVar;
        this.f = egrVar;
        this.g = hdyVar;
    }

    @Override // defpackage.gcb
    public final gcc a() {
        return new gcc(null, msg.SCREENSHOT_INTELLIGENCE_BOARDING_PASS_CLASSIFY_SELECTIONS);
    }

    @Override // defpackage.gcb
    public final String b() {
        return "BoardingPassScreenProcessor";
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        int i = lgq.d;
        return lmc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:338:0x0934 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07d6 A[SYNTHETIC] */
    @Override // defpackage.gcb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lgq f(nzn nznVar, fnq fnqVar, gca gcaVar, foo fooVar) {
        gex gexVar;
        Intent a2;
        String string;
        Drawable drawable;
        mlx c;
        lgq lgqVar;
        int i;
        geh gehVar;
        String str;
        mhj mhjVar;
        ArrayList arrayList;
        String str2;
        int i2;
        bpv bpvVar;
        ZoneId zoneId;
        LocalDate localDate;
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Bitmap bitmap = gcaVar.a;
        String str3 = "classifySelections";
        String str4 = "com/google/android/apps/miphone/aiai/screenshot/boardingpass/BoardingPassScreenProcessor";
        String str5 = "BoardingPassScreenProcessor.java";
        if (bitmap == null) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BoardingPassScreenProcessor", "classifySelections", 80, "BoardingPassScreenProcessor.java")).s("--BoardingPassScreenProcessor.classifySelections: input bitmap is null.");
            int i9 = lgq.d;
            return lmc.a;
        } else if (nznVar.A(gdz.a) == null) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BoardingPassScreenProcessor", "classifySelections", 86, "BoardingPassScreenProcessor.java")).s("--BoardingPassScreenProcessor.classifySelections: Cannot find barcode.");
            int i10 = lgq.d;
            return lmc.a;
        } else {
            dyx dyxVar = (dyx) nznVar.A(gef.b);
            if (dyxVar == null) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BoardingPassScreenProcessor", "classifySelections", 95, "BoardingPassScreenProcessor.java")).s("--BoardingPassScreenProcessor.classifySelections: Cannot find app to resolve boarding pass intent.");
                int i11 = lgq.d;
                return lmc.a;
            }
            ArrayList arrayList2 = new ArrayList();
            gdz gdzVar = (gdz) nznVar.A(gdz.a);
            if (gdzVar != null) {
                arrayList2.addAll(gdzVar.b);
            }
            mns createBuilder = mgx.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mgx mgxVar = (mgx) createBuilder.b;
            moo mooVar = mgxVar.b;
            if (!mooVar.c()) {
                mgxVar.b = mnz.mutableCopy(mooVar);
            }
            mmh.addAll(arrayList2, mgxVar.b);
            mgx mgxVar2 = (mgx) createBuilder.m();
            geh gehVar2 = this.c;
            mns createBuilder2 = mhg.a.createBuilder();
            mns createBuilder3 = mhh.a.createBuilder();
            Iterator it = fnqVar.e.iterator();
            while (it.hasNext()) {
                fnp fnpVar = (fnp) it.next();
                String b = gbr.b(fnpVar);
                kyt kytVar = kys.b;
                Iterator it2 = it;
                String charSequence = b.toString();
                dyx dyxVar2 = dyxVar;
                int c2 = kytVar.c(charSequence, 0);
                if (c2 != -1) {
                    char[] charArray = charSequence.toCharArray();
                    int i12 = c2;
                    int i13 = 1;
                    while (true) {
                        i8 = i12 + 1;
                        while (i8 != charArray.length) {
                            if (kytVar.b(charArray[i8])) {
                                break;
                            }
                            charArray[i8 - i13] = charArray[i8];
                            i8++;
                        }
                        i13++;
                        i12 = i8;
                    }
                    charSequence = new String(charArray, 0, i8 - i13);
                }
                if (!charSequence.isEmpty()) {
                    mns createBuilder4 = mhf.a.createBuilder();
                    Iterator it3 = fnpVar.c.iterator();
                    int i14 = 0;
                    int i15 = -1;
                    while (it3.hasNext()) {
                        fow fowVar = (fow) it3.next();
                        Iterator it4 = it3;
                        String a3 = gbr.a(fowVar);
                        if (!a3.isEmpty()) {
                            String str6 = str3;
                            if (i15 != -1 && i15 != fowVar.f) {
                                i14++;
                            }
                            int i16 = fowVar.f;
                            mns createBuilder5 = mgy.a.createBuilder();
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            mgy mgyVar = (mgy) createBuilder5.b;
                            a3.getClass();
                            String str7 = str4;
                            mgyVar.b |= 1;
                            mgyVar.c = a3;
                            mns createBuilder6 = mgz.a.createBuilder();
                            fpg fpgVar = fowVar.c;
                            if (fpgVar == null) {
                                fpgVar = fpg.a;
                            }
                            int i17 = (int) fpgVar.c;
                            String str8 = str5;
                            if (!createBuilder6.b.isMutable()) {
                                createBuilder6.o();
                            }
                            mnz mnzVar = createBuilder6.b;
                            mgx mgxVar3 = mgxVar2;
                            mgz mgzVar = (mgz) mnzVar;
                            Bitmap bitmap2 = bitmap;
                            mgzVar.b |= 1;
                            mgzVar.c = i17;
                            fpg fpgVar2 = fowVar.c;
                            if (fpgVar2 == null) {
                                fpgVar2 = fpg.a;
                            }
                            int i18 = (int) fpgVar2.d;
                            if (!mnzVar.isMutable()) {
                                createBuilder6.o();
                            }
                            mnz mnzVar2 = createBuilder6.b;
                            mgz mgzVar2 = (mgz) mnzVar2;
                            mgzVar2.b |= 2;
                            mgzVar2.d = i18;
                            fpg fpgVar3 = fowVar.c;
                            if (fpgVar3 == null) {
                                fpgVar3 = fpg.a;
                            }
                            int i19 = (int) fpgVar3.e;
                            if (!mnzVar2.isMutable()) {
                                createBuilder6.o();
                            }
                            mnz mnzVar3 = createBuilder6.b;
                            mgz mgzVar3 = (mgz) mnzVar3;
                            mgzVar3.b |= 4;
                            mgzVar3.e = i19;
                            fpg fpgVar4 = fowVar.c;
                            if (fpgVar4 == null) {
                                fpgVar4 = fpg.a;
                            }
                            int i20 = (int) fpgVar4.f;
                            if (!mnzVar3.isMutable()) {
                                createBuilder6.o();
                            }
                            mgz mgzVar4 = (mgz) createBuilder6.b;
                            mgzVar4.b |= 8;
                            mgzVar4.f = i20;
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            mgy mgyVar2 = (mgy) createBuilder5.b;
                            mgz mgzVar5 = (mgz) createBuilder6.m();
                            mgzVar5.getClass();
                            mgyVar2.h = mgzVar5;
                            mgyVar2.b |= 32;
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            mgy mgyVar3 = (mgy) createBuilder5.b;
                            mgyVar3.b |= 2;
                            mgyVar3.d = i14;
                            int length = a3.length() + i14;
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            mnz mnzVar4 = createBuilder5.b;
                            mgy mgyVar4 = (mgy) mnzVar4;
                            mgyVar4.b |= 4;
                            mgyVar4.e = length;
                            int i21 = fowVar.f;
                            if (!mnzVar4.isMutable()) {
                                createBuilder5.o();
                            }
                            mnz mnzVar5 = createBuilder5.b;
                            mgy mgyVar5 = (mgy) mnzVar5;
                            mgyVar5.b |= 8;
                            mgyVar5.f = i21;
                            int i22 = fowVar.h;
                            if (!mnzVar5.isMutable()) {
                                createBuilder5.o();
                            }
                            mgy mgyVar6 = (mgy) createBuilder5.b;
                            mgyVar6.b |= 16;
                            mgyVar6.g = i22;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            mhf mhfVar = (mhf) createBuilder4.b;
                            mgy mgyVar7 = (mgy) createBuilder5.m();
                            mgyVar7.getClass();
                            moo mooVar2 = mhfVar.d;
                            if (!mooVar2.c()) {
                                mhfVar.d = mnz.mutableCopy(mooVar2);
                            }
                            mhfVar.d.add(mgyVar7);
                            i14 += a3.length();
                            it3 = it4;
                            str3 = str6;
                            i15 = i16;
                            str4 = str7;
                            str5 = str8;
                            mgxVar2 = mgxVar3;
                            bitmap = bitmap2;
                        } else {
                            it3 = it4;
                        }
                    }
                    mgx mgxVar4 = mgxVar2;
                    Bitmap bitmap3 = bitmap;
                    String str9 = str3;
                    String str10 = str4;
                    String str11 = str5;
                    String b2 = gbr.b(fnpVar);
                    if (!createBuilder4.b.isMutable()) {
                        createBuilder4.o();
                    }
                    mhf mhfVar2 = (mhf) createBuilder4.b;
                    mhfVar2.b |= 1;
                    mhfVar2.c = b2;
                    mhf mhfVar3 = (mhf) createBuilder4.m();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mhg mhgVar = (mhg) createBuilder2.b;
                    mhfVar3.getClass();
                    moo mooVar3 = mhgVar.b;
                    if (!mooVar3.c()) {
                        mhgVar.b = mnz.mutableCopy(mooVar3);
                    }
                    mhgVar.b.add(mhfVar3);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("is-serialized-entity-data-enabled", true);
                    lgq j2 = lgq.j(gehVar2.b.d(bpx.c(b, bpj.a(geh.a), bundle), true).b);
                    mns createBuilder7 = mhk.a.createBuilder();
                    int size = j2.size();
                    int i23 = 0;
                    while (i23 < size) {
                        bpv bpvVar2 = (bpv) j2.get(i23);
                        mns createBuilder8 = mhj.a.createBuilder();
                        int i24 = bpvVar2.a;
                        if (!createBuilder8.b.isMutable()) {
                            createBuilder8.o();
                        }
                        mnz mnzVar6 = createBuilder8.b;
                        mhj mhjVar2 = (mhj) mnzVar6;
                        mhjVar2.b |= 1;
                        mhjVar2.c = i24;
                        int i25 = bpvVar2.b;
                        if (!mnzVar6.isMutable()) {
                            createBuilder8.o();
                        }
                        mhj mhjVar3 = (mhj) createBuilder8.b;
                        mhjVar3.b |= 2;
                        mhjVar3.d = i25;
                        ArrayList parcelableArrayList = bpvVar2.d.getParcelableArrayList("gms.textclassifier.entities");
                        if (bpvVar2.c.isEmpty()) {
                            mhjVar = (mhj) createBuilder8.m();
                            lgqVar = j2;
                            i = size;
                            gehVar = gehVar2;
                            str = b;
                        } else {
                            ZoneId systemDefault = ZoneId.systemDefault();
                            LocalDate now = LocalDate.now(systemDefault);
                            String substring = b.substring(bpvVar2.a, bpvVar2.b);
                            int size2 = parcelableArrayList.size();
                            lgqVar = j2;
                            int i26 = 0;
                            while (i26 < size2) {
                                int i27 = size;
                                Bundle bundle2 = (Bundle) parcelableArrayList.get(i26);
                                geh gehVar3 = gehVar2;
                                final String string2 = bundle2.getString("entity-type");
                                if (string2 == null) {
                                    bpvVar = bpvVar2;
                                    arrayList = parcelableArrayList;
                                    zoneId = systemDefault;
                                    str2 = b;
                                    i2 = size2;
                                    localDate = now;
                                } else {
                                    arrayList = parcelableArrayList;
                                    mns createBuilder9 = mhi.a.createBuilder();
                                    str2 = b;
                                    if (!createBuilder9.b.isMutable()) {
                                        createBuilder9.o();
                                    }
                                    mhi mhiVar = (mhi) createBuilder9.b;
                                    i2 = size2;
                                    mhiVar.b |= 1;
                                    mhiVar.c = string2;
                                    bpvVar = bpvVar2;
                                    float floatValue = ((Float) Collection.EL.stream(bpvVar2.c).filter(new Predicate() { // from class: geu
                                        public final /* synthetic */ Predicate and(Predicate predicate) {
                                            return Predicate$CC.$default$and(this, predicate);
                                        }

                                        public final /* synthetic */ Predicate negate() {
                                            return Predicate$CC.$default$negate(this);
                                        }

                                        public final /* synthetic */ Predicate or(Predicate predicate) {
                                            return Predicate$CC.$default$or(this, predicate);
                                        }

                                        @Override // java.util.function.Predicate
                                        public final boolean test(Object obj) {
                                            return ((bpg) obj).a.equals(string2);
                                        }
                                    }).findFirst().map(new Function() { // from class: gev
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            return Float.valueOf(((bpg) obj).b);
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).orElse(Float.valueOf(((bpg) bpvVar2.c.get(0)).b))).floatValue();
                                    if (!createBuilder9.b.isMutable()) {
                                        createBuilder9.o();
                                    }
                                    mhi mhiVar2 = (mhi) createBuilder9.b;
                                    mhiVar2.b |= 2;
                                    mhiVar2.d = floatValue;
                                    byte[] byteArray = bundle2.getByteArray("textclassifier.extras.EXTRA_SERIALIZED_ENTITY_DATA");
                                    if (byteArray != null) {
                                        ByteBuffer wrap = ByteBuffer.wrap(byteArray);
                                        nui nuiVar = new nui();
                                        wrap.order(ByteOrder.LITTLE_ENDIAN);
                                        nuiVar.i(wrap.getInt(wrap.position()) + wrap.position(), wrap);
                                        if (nuiVar.j() != null) {
                                            nui j3 = nuiVar.j();
                                            int h = j3.h(4);
                                            if (h != 0) {
                                                j = ((ByteBuffer) j3.c).getLong(h + j3.b);
                                            } else {
                                                j = 0;
                                            }
                                            LocalDateTime O = Instant.ofEpochMilli(j).atZone(systemDefault).O();
                                            if (O.c().equals(now)) {
                                                if ("date".equals(string2)) {
                                                    i3 = O.getMonthValue();
                                                    i4 = O.getDayOfMonth();
                                                } else {
                                                    i3 = 1;
                                                    i4 = 1;
                                                }
                                                if (substring.contains(String.valueOf(now.getYear()))) {
                                                    i7 = O.getYear();
                                                    i5 = O.getMonthValue();
                                                    i6 = O.getDayOfMonth();
                                                } else {
                                                    i5 = i3;
                                                    i6 = i4;
                                                    i7 = 1970;
                                                }
                                                O = LocalDateTime.of(i7, i5, i6, O.getHour(), O.getMinute(), O.getSecond(), O.getNano());
                                            } else if (O.getYear() == now.getYear() && !substring.contains(String.valueOf(now.getYear()))) {
                                                O = LocalDateTime.of(1970, O.getMonthValue(), O.getDayOfMonth(), O.getHour(), O.getMinute(), O.getSecond(), O.getNano());
                                            }
                                            zoneId = systemDefault;
                                            localDate = now;
                                            long epochMilli = O.q(ZoneOffset.UTC).toInstant().toEpochMilli();
                                            if (!createBuilder9.b.isMutable()) {
                                                createBuilder9.o();
                                            }
                                            mhi mhiVar3 = (mhi) createBuilder9.b;
                                            mhiVar3.b |= 4;
                                            mhiVar3.e = epochMilli;
                                        } else {
                                            zoneId = systemDefault;
                                            localDate = now;
                                        }
                                        mmy q = mmy.q(byteArray);
                                        if (!createBuilder9.b.isMutable()) {
                                            createBuilder9.o();
                                        }
                                        mhi mhiVar4 = (mhi) createBuilder9.b;
                                        mhiVar4.b |= 8;
                                        mhiVar4.f = q;
                                    } else {
                                        zoneId = systemDefault;
                                        localDate = now;
                                    }
                                    if (!createBuilder8.b.isMutable()) {
                                        createBuilder8.o();
                                    }
                                    mhj mhjVar4 = (mhj) createBuilder8.b;
                                    mhi mhiVar5 = (mhi) createBuilder9.m();
                                    mhiVar5.getClass();
                                    moo mooVar4 = mhjVar4.e;
                                    if (!mooVar4.c()) {
                                        mhjVar4.e = mnz.mutableCopy(mooVar4);
                                    }
                                    mhjVar4.e.add(mhiVar5);
                                }
                                i26++;
                                systemDefault = zoneId;
                                now = localDate;
                                gehVar2 = gehVar3;
                                size = i27;
                                b = str2;
                                parcelableArrayList = arrayList;
                                size2 = i2;
                                bpvVar2 = bpvVar;
                            }
                            i = size;
                            gehVar = gehVar2;
                            str = b;
                            mhjVar = (mhj) createBuilder8.m();
                        }
                        if (!createBuilder7.b.isMutable()) {
                            createBuilder7.o();
                        }
                        mhk mhkVar = (mhk) createBuilder7.b;
                        mhjVar.getClass();
                        moo mooVar5 = mhkVar.b;
                        if (!mooVar5.c()) {
                            mhkVar.b = mnz.mutableCopy(mooVar5);
                        }
                        mhkVar.b.add(mhjVar);
                        i23++;
                        j2 = lgqVar;
                        gehVar2 = gehVar;
                        size = i;
                        b = str;
                    }
                    geh gehVar4 = gehVar2;
                    mhk mhkVar2 = (mhk) createBuilder7.m();
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mhh mhhVar = (mhh) createBuilder3.b;
                    mhkVar2.getClass();
                    moo mooVar6 = mhhVar.b;
                    if (!mooVar6.c()) {
                        mhhVar.b = mnz.mutableCopy(mooVar6);
                    }
                    mhhVar.b.add(mhkVar2);
                    it = it2;
                    dyxVar = dyxVar2;
                    gehVar2 = gehVar4;
                    str3 = str9;
                    str4 = str10;
                    str5 = str11;
                    mgxVar2 = mgxVar4;
                    bitmap = bitmap3;
                } else {
                    it = it2;
                    dyxVar = dyxVar2;
                }
            }
            mgx mgxVar5 = mgxVar2;
            Bitmap bitmap4 = bitmap;
            String str12 = str3;
            String str13 = str4;
            String str14 = str5;
            dyx dyxVar3 = dyxVar;
            geg gegVar = new geg((mhg) createBuilder2.m(), (mhh) createBuilder3.m());
            geh gehVar5 = this.c;
            mns createBuilder10 = mhc.a.createBuilder();
            int width = bitmap4.getWidth();
            int height = bitmap4.getHeight();
            mns createBuilder11 = mha.a.createBuilder();
            if (!createBuilder11.b.isMutable()) {
                createBuilder11.o();
            }
            mnz mnzVar7 = createBuilder11.b;
            mha mhaVar = (mha) mnzVar7;
            mhaVar.b |= 4;
            mhaVar.c = width;
            if (!mnzVar7.isMutable()) {
                createBuilder11.o();
            }
            mnz mnzVar8 = createBuilder11.b;
            mha mhaVar2 = (mha) mnzVar8;
            mhaVar2.b |= 8;
            mhaVar2.d = height;
            if (!mnzVar8.isMutable()) {
                createBuilder11.o();
            }
            mha mhaVar3 = (mha) createBuilder11.b;
            mhaVar3.b |= 16;
            mhaVar3.e = 3;
            mha mhaVar4 = (mha) createBuilder11.m();
            if (!createBuilder10.b.isMutable()) {
                createBuilder10.o();
            }
            mnz mnzVar9 = createBuilder10.b;
            mhc mhcVar = (mhc) mnzVar9;
            mhaVar4.getClass();
            mhcVar.c = mhaVar4;
            mhcVar.b |= 1;
            mhg mhgVar2 = gegVar.a;
            if (!mnzVar9.isMutable()) {
                createBuilder10.o();
            }
            mnz mnzVar10 = createBuilder10.b;
            mhc mhcVar2 = (mhc) mnzVar10;
            mhcVar2.d = mhgVar2;
            mhcVar2.b |= 2;
            if (!mnzVar10.isMutable()) {
                createBuilder10.o();
            }
            mnz mnzVar11 = createBuilder10.b;
            mhc mhcVar3 = (mhc) mnzVar11;
            mgxVar5.getClass();
            mhcVar3.e = mgxVar5;
            mhcVar3.b |= 8;
            mhh mhhVar2 = gegVar.b;
            if (!mnzVar11.isMutable()) {
                createBuilder10.o();
            }
            mhc mhcVar4 = (mhc) createBuilder10.b;
            mhcVar4.f = mhhVar2;
            mhcVar4.b |= 16;
            mhd e = gehVar5.c.e((mhc) createBuilder10.m());
            ((lpe) a.l().j(str13, str12, 112, str14)).t("--BoardingPassScreenProcessor.classifySelections: %d items in intent result.", e.c.size());
            if (e.c.isEmpty()) {
                int i28 = lgq.d;
                return lmc.a;
            }
            new egy(this.e, msg.SCREENSHOT_INTELLIGENCE_REQUEST_SMART_ACTIONS, null).e();
            egr egrVar = this.f;
            mns createBuilder12 = bgt.a.createBuilder();
            if (!createBuilder12.b.isMutable()) {
                createBuilder12.o();
            }
            bgt bgtVar = (bgt) createBuilder12.b;
            bgtVar.e = 5;
            bgtVar.b |= 4;
            egrVar.w((bgt) createBuilder12.m());
            Context context = this.b;
            int ac = dor.ac(fooVar.n);
            if (ac == 0) {
                ac = 1;
            }
            gep gepVar = this.d;
            String str15 = dyxVar3.a;
            hdy hdyVar = this.g;
            lph lphVar = gew.a;
            mns createBuilder13 = foy.a.createBuilder();
            String ab = dor.ab("ent_group_");
            if (!createBuilder13.b.isMutable()) {
                createBuilder13.o();
            }
            foy foyVar = (foy) createBuilder13.b;
            foyVar.b |= 1;
            foyVar.c = ab;
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            for (mhe mheVar : e.c) {
                if ((mheVar.b & 1) != 0) {
                    mgw mgwVar = mheVar.c;
                    if (mgwVar == null) {
                        mgwVar = mgw.a;
                    }
                    if (((gem) hdyVar.f()).j) {
                        Pattern pattern = geq.a;
                        mlw mlwVar = mgwVar.c;
                        if (mlwVar == null) {
                            mlwVar = mlw.a;
                        }
                        if (!mlwVar.c.isEmpty() && !mgwVar.m && (c = gbr.c(mgwVar)) != null && !c.c.isEmpty() && !c.d.isEmpty() && !c.e.isEmpty() && !c.f.isEmpty()) {
                            if (!geq.a.matcher(c.g).replaceFirst("").isEmpty()) {
                                try {
                                    a2 = new Intent("android.intent.action.VIEW");
                                    a2.addFlags(268435456);
                                    mci mciVar = new mci();
                                    mciVar.b("category_hint", "flight_boarding_pass");
                                    mciVar.b("barcode_raw_value", mgwVar.e);
                                    mciVar.b("barcode_type", mgwVar.d);
                                    mci mciVar2 = new mci();
                                    mciVar2.a("barcode", mciVar);
                                    a2.setDataAndType(Uri.parse("walletable-resource://" + Base64.encodeToString(mciVar2.toString().getBytes(StandardCharsets.UTF_8), 0)), "application/vnd.google.wallet.walletable-resource+barcode");
                                } catch (ClassCastException unused) {
                                }
                            }
                        }
                        a2 = null;
                    } else {
                        a2 = gepVar.a(hnd.K().toEpochMilli(), mgwVar);
                    }
                    if (((gem) hdyVar.f()).g) {
                        string = context.getString(R.string.add_to_wallet_intent_title);
                    } else {
                        string = context.getString(R.string.boarding_pass_intent_title);
                    }
                    if (a2 != null) {
                        a2.setPackage(str15);
                        PendingIntent a4 = jkf.a(context, gew.b.nextInt(), a2, 201326592);
                        if (((gem) hdyVar.f()).g) {
                            drawable = context.getDrawable(R.drawable.product_logo_wallet_color_36);
                        } else {
                            drawable = context.getDrawable(R.drawable.product_logo_googleg_color_36);
                        }
                        if (string != null) {
                            if (a4 != null) {
                                if (drawable != null) {
                                    gexVar = new gex(string, a4, drawable);
                                    if (gexVar == null) {
                                        mns createBuilder14 = foz.a.createBuilder();
                                        String ab2 = dor.ab("ent_");
                                        if (!createBuilder14.b.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mnz mnzVar12 = createBuilder14.b;
                                        foz fozVar = (foz) mnzVar12;
                                        fozVar.b |= 1;
                                        fozVar.c = ab2;
                                        if (!mnzVar12.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mnz mnzVar13 = createBuilder14.b;
                                        foz fozVar2 = (foz) mnzVar13;
                                        fozVar2.b |= 2;
                                        fozVar2.f = "Save Boarding Pass";
                                        if (!mnzVar13.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mnz mnzVar14 = createBuilder14.b;
                                        foz fozVar3 = (foz) mnzVar14;
                                        fozVar3.s = ac - 1;
                                        fozVar3.b |= 16384;
                                        if (!mnzVar14.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mnz mnzVar15 = createBuilder14.b;
                                        foz fozVar4 = (foz) mnzVar15;
                                        fozVar4.b |= 8;
                                        fozVar4.h = "GENERIC";
                                        if (!mnzVar15.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        foz fozVar5 = (foz) createBuilder14.b;
                                        fozVar5.b |= 4;
                                        fozVar5.g = "UNKNOWN_ANNOTATION_TYPE";
                                        String name = mfa.UNKNOWN_VERTICAL_TYPE.name();
                                        if (!createBuilder14.b.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        foz fozVar6 = (foz) createBuilder14.b;
                                        name.getClass();
                                        fozVar6.b |= 16;
                                        fozVar6.i = name;
                                        oto otoVar = new oto(null, null, null, null);
                                        otoVar.k(gexVar.b);
                                        otoVar.i(gexVar.c);
                                        fpk.e(createBuilder14, lgq.m(new fpm(gexVar.a, lgq.m(otoVar.h()), false)), hashMap, hashMap2);
                                        createBuilder13.ak(createBuilder14);
                                    }
                                } else {
                                    throw new NullPointerException("Null icon");
                                }
                            } else {
                                throw new NullPointerException("Null pendingIntent");
                            }
                        } else {
                            throw new NullPointerException("Null title");
                        }
                    }
                } else {
                    ((lpe) gew.a.l().j("com/google/android/apps/miphone/aiai/screenshot/intent/IntentResultUtils", "createIntentWrapper", 203, "IntentResultUtils.java")).s("Cannot handle recognition result.");
                }
                gexVar = null;
                if (gexVar == null) {
                }
            }
            boolean z = false;
            mns createBuilder15 = fpc.a.createBuilder();
            boolean z2 = !hashMap.isEmpty();
            if (!createBuilder15.b.isMutable()) {
                createBuilder15.o();
            }
            fpc fpcVar = (fpc) createBuilder15.b;
            fpcVar.b |= 2;
            fpcVar.d = z2;
            boolean z3 = !hashMap2.isEmpty();
            if (!createBuilder15.b.isMutable()) {
                createBuilder15.o();
            }
            fpc fpcVar2 = (fpc) createBuilder15.b;
            fpcVar2.b |= 1;
            fpcVar2.c = z3;
            fpc fpcVar3 = (fpc) createBuilder15.m();
            if (!createBuilder13.b.isMutable()) {
                createBuilder13.o();
            }
            foy foyVar2 = (foy) createBuilder13.b;
            fpcVar3.getClass();
            foyVar2.h = fpcVar3;
            foyVar2.b |= 16;
            if (foyVar2.e.size() > 0) {
                z = true;
            }
            if (!createBuilder13.b.isMutable()) {
                createBuilder13.o();
            }
            foy foyVar3 = (foy) createBuilder13.b;
            foyVar3.b |= 2;
            foyVar3.d = z;
            return lgq.m(new gbx(new fnv((foy) createBuilder13.m(), hashMap, hashMap2)));
        }
    }

    @Override // defpackage.gcb
    public final /* synthetic */ void c(egz egzVar, foc focVar) {
    }
}
