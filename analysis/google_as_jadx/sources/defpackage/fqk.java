package defpackage;

import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Map;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: fqk  reason: default package */
/* loaded from: classes.dex */
public final class fqk implements fqb {
    public static final /* synthetic */ int b = 0;
    private static final Map c = lgy.m("CONCAT", "", "HYPHEN", "", "NEWLINE", "\n", "SPACE", " ");
    private static final Pattern d = Pattern.compile("https?://\\S*$");
    private static final Pattern e = Pattern.compile("\\S*");
    private final float[][] f;
    private final fqm h;
    private final paq j;
    final lpf a = flr.a;
    private boolean i = false;
    private final Object g = new Object();

    public fqk(paq paqVar, fqm fqmVar) {
        this.h = fqmVar;
        this.j = paqVar;
        this.f = (float[][]) Array.newInstance(Float.TYPE, 1, ((lmc) fqmVar.d).c);
    }

    private static boolean b(List list, int i) {
        if (i < 0) {
            return false;
        }
        mlo mloVar = (mlo) list.get(i);
        if (d.matcher(mloVar.f).find()) {
            return true;
        }
        if (!e.matcher(mloVar.f).matches()) {
            return false;
        }
        return b(list, i - 1);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:27|28|29|(1:31)|32|(6:36|(1:38)(1:125)|39|(1:41)(1:124)|42|(30:44|45|(1:47)(1:123)|48|(1:50)(1:122)|51|(1:53)|54|(1:56)|57|(1:59)|60|(6:64|(1:66)(1:120)|67|(1:69)(1:119)|70|(17:72|73|(1:75)(1:118)|76|(4:79|(3:81|82|83)(1:85)|84|77)|86|87|(1:89)|90|91|(4:93|(1:95)|(2:97|98)(1:100)|99)|101|102|104|105|106|107))|121|73|(0)(0)|76|(1:77)|86|87|(0)|90|91|(0)|101|102|104|105|106|107))|126|45|(0)(0)|48|(0)(0)|51|(0)|54|(0)|57|(0)|60|(7:62|64|(0)(0)|67|(0)(0)|70|(0))|121|73|(0)(0)|76|(1:77)|86|87|(0)|90|91|(0)|101|102|104|105|106|107) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x033e, code lost:
        r15 = r0;
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0343, code lost:
        ((defpackage.lpe) ((defpackage.lpe) ((defpackage.lpe) r18.a.g()).i(r15)).j("com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/ModeledLineJoiner", "getLineJoiningString", ']', "ModeledLineJoiner.java")).s("TF-Lite LineJoiner failure");
        r18.i = true;
        r0 = r8;
        r17 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x033d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f8 A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x020a A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0213 A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0230 A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x023e A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a1 A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d2 A[Catch: all -> 0x0341, LOOP:1: B:86:0x02d0->B:87:0x02d2, LOOP_END, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030a A[Catch: all -> 0x0341, TryCatch #1 {all -> 0x0341, blocks: (B:23:0x009e, B:25:0x00d8, B:26:0x00da, B:28:0x013f, B:30:0x0143, B:32:0x0149, B:34:0x0151, B:36:0x0157, B:38:0x015f, B:42:0x0169, B:46:0x01b5, B:50:0x01d0, B:52:0x01f8, B:53:0x01fa, B:55:0x020a, B:56:0x020c, B:58:0x0213, B:59:0x0215, B:61:0x0226, B:63:0x022a, B:65:0x0230, B:67:0x0238, B:69:0x023e, B:71:0x0246, B:75:0x0250, B:79:0x0282, B:80:0x029b, B:82:0x02a1, B:84:0x02c2, B:87:0x02d2, B:88:0x02f9, B:90:0x030a, B:95:0x0314, B:96:0x0319), top: B:118:0x009e }] */
    @Override // defpackage.fqb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(List list, mlo mloVar, mlo mloVar2) {
        Optional empty;
        Object obj;
        float f;
        float f2;
        paq paqVar;
        mlt mltVar;
        HashMap hashMap;
        final mlt mltVar2;
        Function function;
        float f3;
        float f4;
        float f5;
        mlk mlkVar;
        mlk mlkVar2;
        mlk mlkVar3;
        float f6;
        float f7;
        int i;
        int i2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str;
        if (mloVar == null) {
            obj = "CONCAT";
            f = -1.0f;
        } else {
            if (b(list, list.indexOf(mloVar)) && mloVar.c.size() > 0 && mloVar2.c.size() > 0) {
                int i3 = ((mlt) mloVar.c.get(mloVar.c.size() - 1)).i;
                int i4 = ((mlt) mloVar2.c.get(0)).i;
                int i5 = i3 >> 24;
                int i6 = i4 >> 24;
                int i7 = ((i3 >> 8) & 255) - ((i4 >> 8) & 255);
                int i8 = ((i3 >> 16) & 255) - ((i4 >> 16) & 255);
                int i9 = (i5 & 255) - (i6 & 255);
                if (Math.sqrt(((i9 + i9) * i9) + (i8 * 4 * i8) + (i7 * 3 * i7)) < 180.0d) {
                    empty = Optional.of("CONCAT");
                    if (!empty.isPresent()) {
                        obj = empty.get();
                        f = 1.0f;
                    } else {
                        Object obj2 = "SPACE";
                        if (this.i) {
                            obj = "SPACE";
                            f = 0.0f;
                        } else {
                            synchronized (this.g) {
                                try {
                                    paqVar = this.j;
                                    mltVar = (mlt) mloVar.c.get(mloVar.c.size() - 1);
                                    hashMap = new HashMap();
                                    mltVar2 = (mlt) mloVar2.c.get(0);
                                    function = new Function() { // from class: fqg
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function2) {
                                            return Function$CC.$default$andThen(this, function2);
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            int i10 = fqk.b;
                                            return Float.valueOf((float) Collection.EL.stream(mlt.this.c).limit(((Integer) obj3).intValue()).mapToDouble(new fqj(0)).average().orElse(0.0d));
                                        }

                                        public final /* synthetic */ Function compose(Function function2) {
                                            return Function$CC.$default$compose(this, function2);
                                        }
                                    };
                                    hashMap.put("first_3_char_confidence", (Float) function.apply(3));
                                    mlk mlkVar4 = mloVar2.d;
                                    if (mlkVar4 == null) {
                                        mlkVar4 = mlk.a;
                                    }
                                    hashMap.put("width_ratio_px_1", Float.valueOf(mlkVar4.e / Collection.EL.stream(list).mapToInt(new ToIntFunction() { // from class: fqi
                                        @Override // java.util.function.ToIntFunction
                                        public final int applyAsInt(Object obj3) {
                                            if (r1 != 0) {
                                                int i10 = fqk.b;
                                                mlk mlkVar5 = ((mlo) obj3).d;
                                                if (mlkVar5 == null) {
                                                    mlkVar5 = mlk.a;
                                                }
                                                return mlkVar5.e;
                                            }
                                            int i11 = fqk.b;
                                            return ((mlo) obj3).f.length();
                                        }
                                    }).max().orElse(1)));
                                    hashMap.put("last_3_char_confidence", Float.valueOf((float) DesugarArrays.stream((mlr[]) mltVar.c.toArray(new mlr[0])).skip(Math.max(0, mltVar.c.size() - 3)).mapToDouble(new fqj(1)).average().orElse(0.0d)));
                                } catch (Throwable th) {
                                    Throwable th2 = th;
                                }
                                if (mltVar2.g && mltVar.g) {
                                    if ((mltVar2.b & 8192) != 0) {
                                        num3 = Integer.valueOf(mltVar2.i);
                                    } else {
                                        num3 = null;
                                    }
                                    if ((mltVar.b & 8192) != 0) {
                                        num4 = Integer.valueOf(mltVar.i);
                                    } else {
                                        num4 = null;
                                    }
                                    if (Objects.equals(num3, num4)) {
                                        f3 = 1.0f;
                                        hashMap.put("fgRgb_same", Float.valueOf(f3));
                                        hashMap.put("width_ratio_chars_0", Float.valueOf(mloVar.f.length() / Collection.EL.stream(list).filter(new Predicate() { // from class: fqh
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
                                            public final boolean test(Object obj3) {
                                                int i10 = fqk.b;
                                                if ((((mlo) obj3).b & 8) != 0) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                        }).mapToInt(new ToIntFunction() { // from class: fqi
                                            @Override // java.util.function.ToIntFunction
                                            public final int applyAsInt(Object obj3) {
                                                if (r1 != 0) {
                                                    int i10 = fqk.b;
                                                    mlk mlkVar5 = ((mlo) obj3).d;
                                                    if (mlkVar5 == null) {
                                                        mlkVar5 = mlk.a;
                                                    }
                                                    return mlkVar5.e;
                                                }
                                                int i11 = fqk.b;
                                                return ((mlo) obj3).f.length();
                                            }
                                        }).max().orElse(1)));
                                        if (true == ((mlo) hgz.v(list)).equals(mloVar2)) {
                                            f4 = 0.0f;
                                        } else {
                                            f4 = 1.0f;
                                        }
                                        hashMap.put("j_last", Float.valueOf(f4));
                                        if (true == ((mlo) list.get(0)).equals(mloVar)) {
                                            f5 = 0.0f;
                                        } else {
                                            f5 = 1.0f;
                                        }
                                        hashMap.put("j_first", Float.valueOf(f5));
                                        hashMap.put("last_1_char_confidence", Float.valueOf(((mlr) mltVar.c.get(mltVar.c.size() - 1)).b));
                                        mlkVar = mloVar.d;
                                        if (mlkVar == null) {
                                            mlkVar = mlk.a;
                                        }
                                        hashMap.put("box_height_0", Float.valueOf(mlkVar.f));
                                        mlkVar2 = mloVar2.d;
                                        if (mlkVar2 == null) {
                                            mlkVar2 = mlk.a;
                                        }
                                        float f8 = mlkVar2.c;
                                        mlkVar3 = mloVar.d;
                                        if (mlkVar3 == null) {
                                            mlkVar3 = mlk.a;
                                        }
                                        hashMap.put("horizontal_distance", Float.valueOf(f8 - mlkVar3.c));
                                        if (mltVar2.g && mltVar.g) {
                                            if ((mltVar2.b & 2048) == 0) {
                                                num = Integer.valueOf(mltVar2.h);
                                            } else {
                                                num = null;
                                            }
                                            if ((mltVar.b & 2048) == 0) {
                                                num2 = Integer.valueOf(mltVar.h);
                                            } else {
                                                num2 = null;
                                            }
                                            if (Objects.equals(num, num2)) {
                                                f6 = 1.0f;
                                                hashMap.put("fgGray_same", Float.valueOf(f6));
                                                hashMap.put("first_2_char_confidence", (Float) function.apply(2));
                                                hashMap.put("len_1", Float.valueOf(mloVar2.f.length()));
                                                if (true != mltVar.g) {
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 1.0f;
                                                }
                                                hashMap.put("color_success_0", Float.valueOf(f7));
                                                i = ((lmc) this.h.a).c;
                                                float[] fArr = new float[i];
                                                for (Map.Entry entry : hashMap.entrySet()) {
                                                    int intValue = ((Integer) this.h.c.getOrDefault((String) entry.getKey(), -1)).intValue();
                                                    if (intValue >= 0) {
                                                        fArr[intValue] = ((Float) entry.getValue()).floatValue();
                                                    }
                                                }
                                                for (i2 = 0; i2 < i; i2++) {
                                                    fArr[i2] = (float) ((fArr[i2] - ((Double) this.h.a.get(i2)).doubleValue()) / ((Double) this.h.b.get(i2)).doubleValue());
                                                }
                                                paqVar.b(fArr, this.f);
                                                float[] fArr2 = this.f[0];
                                                float f9 = fArr2[0];
                                                int i10 = 0;
                                                int i11 = 0;
                                                for (float f10 : fArr2) {
                                                    int i12 = (f10 > f9 ? 1 : (f10 == f9 ? 0 : -1));
                                                    if (i12 > 0) {
                                                        i10 = i11;
                                                    }
                                                    if (i12 > 0) {
                                                        f9 = f10;
                                                    }
                                                    i11++;
                                                }
                                                kzj kzjVar = new kzj((String) this.h.d.get(i10), Float.valueOf(f9));
                                                Object obj3 = (String) kzjVar.a;
                                                f2 = ((Float) kzjVar.b).floatValue();
                                                obj = obj3;
                                            }
                                        }
                                        f6 = 0.0f;
                                        hashMap.put("fgGray_same", Float.valueOf(f6));
                                        hashMap.put("first_2_char_confidence", (Float) function.apply(2));
                                        hashMap.put("len_1", Float.valueOf(mloVar2.f.length()));
                                        if (true != mltVar.g) {
                                        }
                                        hashMap.put("color_success_0", Float.valueOf(f7));
                                        i = ((lmc) this.h.a).c;
                                        float[] fArr3 = new float[i];
                                        while (r6.hasNext()) {
                                        }
                                        while (i2 < i) {
                                        }
                                        paqVar.b(fArr3, this.f);
                                        float[] fArr22 = this.f[0];
                                        float f92 = fArr22[0];
                                        int i102 = 0;
                                        int i112 = 0;
                                        while (r4 < r7) {
                                        }
                                        kzj kzjVar2 = new kzj((String) this.h.d.get(i102), Float.valueOf(f92));
                                        Object obj32 = (String) kzjVar2.a;
                                        f2 = ((Float) kzjVar2.b).floatValue();
                                        obj = obj32;
                                    }
                                }
                                f3 = 0.0f;
                                hashMap.put("fgRgb_same", Float.valueOf(f3));
                                hashMap.put("width_ratio_chars_0", Float.valueOf(mloVar.f.length() / Collection.EL.stream(list).filter(new Predicate() { // from class: fqh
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
                                    public final boolean test(Object obj33) {
                                        int i103 = fqk.b;
                                        if ((((mlo) obj33).b & 8) != 0) {
                                            return true;
                                        }
                                        return false;
                                    }
                                }).mapToInt(new ToIntFunction() { // from class: fqi
                                    @Override // java.util.function.ToIntFunction
                                    public final int applyAsInt(Object obj33) {
                                        if (r1 != 0) {
                                            int i103 = fqk.b;
                                            mlk mlkVar5 = ((mlo) obj33).d;
                                            if (mlkVar5 == null) {
                                                mlkVar5 = mlk.a;
                                            }
                                            return mlkVar5.e;
                                        }
                                        int i113 = fqk.b;
                                        return ((mlo) obj33).f.length();
                                    }
                                }).max().orElse(1)));
                                if (true == ((mlo) hgz.v(list)).equals(mloVar2)) {
                                }
                                hashMap.put("j_last", Float.valueOf(f4));
                                if (true == ((mlo) list.get(0)).equals(mloVar)) {
                                }
                                hashMap.put("j_first", Float.valueOf(f5));
                                hashMap.put("last_1_char_confidence", Float.valueOf(((mlr) mltVar.c.get(mltVar.c.size() - 1)).b));
                                mlkVar = mloVar.d;
                                if (mlkVar == null) {
                                }
                                hashMap.put("box_height_0", Float.valueOf(mlkVar.f));
                                mlkVar2 = mloVar2.d;
                                if (mlkVar2 == null) {
                                }
                                float f82 = mlkVar2.c;
                                mlkVar3 = mloVar.d;
                                if (mlkVar3 == null) {
                                }
                                hashMap.put("horizontal_distance", Float.valueOf(f82 - mlkVar3.c));
                                if (mltVar2.g) {
                                    if ((mltVar2.b & 2048) == 0) {
                                    }
                                    if ((mltVar.b & 2048) == 0) {
                                    }
                                    if (Objects.equals(num, num2)) {
                                    }
                                }
                                f6 = 0.0f;
                                hashMap.put("fgGray_same", Float.valueOf(f6));
                                hashMap.put("first_2_char_confidence", (Float) function.apply(2));
                                hashMap.put("len_1", Float.valueOf(mloVar2.f.length()));
                                if (true != mltVar.g) {
                                }
                                hashMap.put("color_success_0", Float.valueOf(f7));
                                i = ((lmc) this.h.a).c;
                                float[] fArr32 = new float[i];
                                while (r6.hasNext()) {
                                }
                                while (i2 < i) {
                                }
                                paqVar.b(fArr32, this.f);
                                float[] fArr222 = this.f[0];
                                float f922 = fArr222[0];
                                int i1022 = 0;
                                int i1122 = 0;
                                while (r4 < r7) {
                                }
                                kzj kzjVar22 = new kzj((String) this.h.d.get(i1022), Float.valueOf(f922));
                                Object obj322 = (String) kzjVar22.a;
                                f2 = ((Float) kzjVar22.b).floatValue();
                                obj = obj322;
                            }
                            f = f2;
                        }
                    }
                }
            }
            empty = Optional.empty();
            if (!empty.isPresent()) {
            }
        }
        lpe lpeVar = (lpe) this.a.l().j("com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/ModeledLineJoiner", "getLineJoiningString", 99, "ModeledLineJoiner.java");
        Float valueOf = Float.valueOf(f);
        if (mloVar == null) {
            str = mloVar.f;
        } else {
            str = null;
        }
        lpeVar.L("ModeledLineJoiner returning %s (%f) for %s§%s", obj, valueOf, str, mloVar2.f);
        return (String) Map.EL.getOrDefault(c, obj, " ");
    }
}
