package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.Face;
import android.util.Base64;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.util.TypedValue;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.function.Function;
import java.util.zip.CRC32;
/* compiled from: PG */
/* renamed from: gsc  reason: default package */
/* loaded from: classes.dex */
public final class gsc {
    public gsc() {
    }

    public static String A(hvw hvwVar) {
        StringBuilder sb = new StringBuilder(hvwVar.c);
        sb.append("|");
        sb.append(hvwVar.d);
        sb.append("|");
        sb.append(hvwVar.e);
        sb.append("|");
        int C = a.C(hvwVar.f);
        if (C == 0) {
            C = 1;
        }
        sb.append(C - 1);
        return sb.toString();
    }

    public static String B(hvw hvwVar) {
        StringBuilder sb = new StringBuilder(hvwVar.e);
        sb.append("|");
        int C = a.C(hvwVar.f);
        if (C == 0) {
            C = 1;
        }
        sb.append(C - 1);
        return sb.toString();
    }

    public static String C(hvw hvwVar) {
        String str;
        StringBuilder sb = new StringBuilder(hvwVar.c);
        sb.append("|");
        sb.append(hvwVar.d);
        sb.append("|");
        sb.append(hvwVar.e);
        sb.append("|");
        int C = a.C(hvwVar.f);
        if (C == 0) {
            C = 1;
        }
        sb.append(C - 1);
        sb.append("|");
        if ((hvwVar.b & 16) != 0) {
            ncm ncmVar = hvwVar.g;
            if (ncmVar == null) {
                ncmVar = ncm.a;
            }
            str = v(ncmVar);
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    public static hvw D(String str, Context context) {
        mns mnsVar;
        List c = mjx.f("|").c(str);
        int ordinal = hgz.g(context).ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (c.size() == 4) {
                    mnsVar = hvw.a.createBuilder();
                    String str2 = (String) c.get(0);
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    hvw hvwVar = (hvw) mnsVar.b;
                    str2.getClass();
                    hvwVar.b |= 1;
                    hvwVar.c = str2;
                    long parseInt = Integer.parseInt((String) c.get(1));
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    hvw hvwVar2 = (hvw) mnsVar.b;
                    hvwVar2.b |= 2;
                    hvwVar2.d = parseInt;
                    String str3 = (String) c.get(2);
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    hvw hvwVar3 = (hvw) mnsVar.b;
                    str3.getClass();
                    hvwVar3.b |= 4;
                    hvwVar3.e = str3;
                    int C = a.C(Integer.parseInt((String) c.get(3)));
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    hvw hvwVar4 = (hvw) mnsVar.b;
                    int i = C - 1;
                    if (C != 0) {
                        hvwVar4.f = i;
                        hvwVar4.b |= 8;
                    } else {
                        throw null;
                    }
                } else {
                    throw new ign("Bad-format serializedFileKey = ".concat(String.valueOf(str)));
                }
            } else if (c.size() == 2) {
                mnsVar = hvw.a.createBuilder();
                String str4 = (String) c.get(0);
                if (!mnsVar.b.isMutable()) {
                    mnsVar.o();
                }
                hvw hvwVar5 = (hvw) mnsVar.b;
                str4.getClass();
                hvwVar5.b |= 4;
                hvwVar5.e = str4;
                int C2 = a.C(Integer.parseInt((String) c.get(1)));
                if (!mnsVar.b.isMutable()) {
                    mnsVar.o();
                }
                hvw hvwVar6 = (hvw) mnsVar.b;
                int i2 = C2 - 1;
                if (C2 != 0) {
                    hvwVar6.f = i2;
                    hvwVar6.b |= 8;
                } else {
                    throw null;
                }
            } else {
                throw new ign("Bad-format serializedFileKey = s".concat(String.valueOf(str)));
            }
        } else if (c.size() == 5) {
            mns createBuilder = hvw.a.createBuilder();
            String str5 = (String) c.get(0);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hvw hvwVar7 = (hvw) createBuilder.b;
            str5.getClass();
            hvwVar7.b |= 1;
            hvwVar7.c = str5;
            long parseInt2 = Integer.parseInt((String) c.get(1));
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hvw hvwVar8 = (hvw) createBuilder.b;
            hvwVar8.b |= 2;
            hvwVar8.d = parseInt2;
            String str6 = (String) c.get(2);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hvw hvwVar9 = (hvw) createBuilder.b;
            str6.getClass();
            hvwVar9.b |= 4;
            hvwVar9.e = str6;
            int C3 = a.C(Integer.parseInt((String) c.get(3)));
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hvw hvwVar10 = (hvw) createBuilder.b;
            int i3 = C3 - 1;
            if (C3 != 0) {
                hvwVar10.f = i3;
                hvwVar10.b |= 8;
                if (c.get(4) != null && !((String) c.get(4)).isEmpty()) {
                    try {
                        ncm ncmVar = (ncm) s((String) c.get(4), ncm.a.getParserForType());
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        hvw hvwVar11 = (hvw) createBuilder.b;
                        ncmVar.getClass();
                        hvwVar11.g = ncmVar;
                        hvwVar11.b |= 16;
                    } catch (mor e) {
                        throw new ign("Failed to deserialize key:".concat(String.valueOf(str)), e);
                    }
                }
                mnsVar = createBuilder;
            } else {
                throw null;
            }
        } else {
            throw new ign("Bad-format serializedFileKey = ".concat(String.valueOf(str)));
        }
        return (hvw) mnsVar.m();
    }

    public static String E(hvw hvwVar, Context context) {
        int ordinal = hgz.g(context).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return A(hvwVar);
                }
                return B(hvwVar);
            }
            return C(hvwVar);
        }
        return A(hvwVar);
    }

    public static ByteBuffer F(Iterable iterable) {
        Iterator it;
        String format;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (iterable.iterator().hasNext()) {
            j += ((mpk) it.next()).getSerializedSize() + 12;
            i2++;
        }
        if (i2 != 0) {
            try {
                ByteBuffer allocate = ByteBuffer.allocate((int) j);
                byte[] array = allocate.array();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    mpk mpkVar = (mpk) it2.next();
                    int serializedSize = mpkVar.getSerializedSize();
                    try {
                        allocate.putInt(serializedSize);
                        int i3 = i + 4;
                        try {
                            boolean z = mnh.e;
                            mpkVar.writeTo(new mnf(array, i3, serializedSize));
                        } catch (IOException e) {
                            Log.e("ProtoLiteUtil", "Exception while writing to buffer.", e);
                        }
                        try {
                            allocate.put(array, i3, serializedSize);
                            int i4 = i3 + serializedSize;
                            CRC32 crc32 = new CRC32();
                            crc32.update(array, i4 - serializedSize, serializedSize);
                            allocate.putLong(crc32.getValue());
                            i = i4 + 8;
                        } catch (BufferOverflowException e2) {
                            K(e2);
                            return null;
                        }
                    } catch (BufferOverflowException e3) {
                        K(e3);
                        return null;
                    }
                }
                allocate.rewind();
                return allocate;
            } catch (IllegalArgumentException e4) {
                if (j > 1073741824) {
                    format = String.format(Locale.US, "%.2fGB", Double.valueOf(j / 1.073741824E9d));
                } else if (j > 1048576) {
                    format = String.format(Locale.US, "%.2fMB", Double.valueOf(j / 1048576.0d));
                } else if (j > 1024) {
                    format = String.format(Locale.US, "%.2fKB", Double.valueOf(j / 1024.0d));
                } else {
                    format = String.format(Locale.US, "%d Bytes", Long.valueOf(j));
                }
                Log.e("ProtoLiteUtil", String.format("Too big to serialize, %s", format), e4);
                return null;
            }
        }
        return ByteBuffer.allocate(0);
    }

    public static List G(ByteBuffer byteBuffer, Class cls, mpr mprVar) {
        Object obj;
        String cls2 = cls.toString();
        int limit = byteBuffer.limit();
        ArrayList arrayList = new ArrayList((byteBuffer.limit() / 1000) + 1);
        while (byteBuffer.position() < limit) {
            try {
                int i = byteBuffer.getInt();
                if (i < 0) {
                    Log.e("ProtoLiteUtil", String.format("Invalid message size: %d. May have given the wrong message type: %s", Integer.valueOf(i), cls2));
                    return null;
                } else if (limit < byteBuffer.position() + i + 8) {
                    Log.e("ProtoLiteUtil", String.format("Invalid message size: %d (buffer end is %d)", Integer.valueOf(i), Integer.valueOf(limit)));
                    return arrayList;
                } else {
                    long j = byteBuffer.getLong(byteBuffer.position() + i);
                    byte[] array = byteBuffer.array();
                    int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    CRC32 crc32 = new CRC32();
                    crc32.update(array, arrayOffset, i);
                    long value = crc32.getValue();
                    if (value == j) {
                        byte[] array2 = byteBuffer.array();
                        int arrayOffset2 = byteBuffer.arrayOffset() + byteBuffer.position();
                        try {
                            mnl mnlVar = mnl.a;
                            mpt mptVar = mpt.a;
                            obj = mprVar.i(array2, arrayOffset2, i, mnl.a);
                        } catch (mor e) {
                            Log.e("ProtoLiteUtil", "Cannot deserialize message of type ".concat(cls.toString()), e);
                            obj = null;
                        }
                        if (obj == null) {
                            return null;
                        }
                        arrayList.add(obj);
                        byteBuffer.position(byteBuffer.position() + i + 8);
                    } else {
                        Log.e("ProtoLiteUtil", String.format("Corrupt protobuf data, expected CRC: %d computed CRC: %d", Long.valueOf(j), Long.valueOf(value)));
                        return arrayList;
                    }
                }
            } catch (BufferUnderflowException e2) {
                Log.e("ProtoLiteUtil", String.format("Buffer underflow. May have given the wrong message type: %s", cls2), e2);
                return null;
            }
        }
        return arrayList;
    }

    public static ggp H(Iterable iterable) {
        return new ggp(mgb.S(iterable), (byte[]) null);
    }

    @SafeVarargs
    public static ggp I(man... manVarArr) {
        return new ggp(mgb.V(manVarArr), (byte[]) null);
    }

    private static kgi J(kgi kgiVar, kgi kgiVar2) {
        if (kgiVar.c.equals(kgiVar2.c)) {
            String str = kgiVar.d;
            String str2 = kgiVar2.d;
            if (str.equals(str2)) {
                return kgiVar;
            }
            if ((!str.equals("latin_script_scriptid_tflite") && !str2.equals("latin_script_scriptid_tflite")) || (!str.equals("latin_and_japanese_script_tflite") && !str2.equals("latin_and_japanese_script_tflite"))) {
                throw new IllegalArgumentException("Incompatible OCR config label options in configurations:" + str + " and " + str2);
            }
            mns builder = kgiVar.toBuilder();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            kgi kgiVar3 = (kgi) builder.b;
            kgiVar3.b |= 2;
            kgiVar3.d = "latin_and_japanese_script_tflite";
            return (kgi) builder.m();
        }
        throw new IllegalArgumentException("Incompatible OCR model dir options in configurations:" + kgiVar.c + " and " + kgiVar2.c);
    }

    private static void K(BufferOverflowException bufferOverflowException) {
        Log.e("ProtoLiteUtil", "Buffer underflow. A message may have an invalid serialized form or has been concurrently modified.", bufferOverflowException);
    }

    public static int a(Context context, int i) {
        return context.getColor(b(context, i));
    }

    public static int b(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public static Drawable c(Context context, int i, int i2) {
        return d(context, i, a(context, i2));
    }

    public static Drawable d(Context context, int i, int i2) {
        Drawable mutate = ((Drawable) Objects.requireNonNull(context.getDrawable(i))).mutate();
        mutate.setTint(i2);
        return mutate;
    }

    public static boolean e(hbb hbbVar, hdy hdyVar) {
        ogo.e(hdyVar, "configReader");
        if (!((hba) hdyVar.f()).d.contains(hbbVar.a())) {
            return true;
        }
        return false;
    }

    public static kgn f(Collection collection) {
        mns createBuilder = kgs.a.createBuilder();
        lnq it = ((lmy) collection).iterator();
        String str = null;
        while (it.hasNext()) {
            Optional optional = ((hat) it.next()).e;
            if (!optional.isEmpty()) {
                kgn kgnVar = (kgn) optional.get();
                createBuilder.q(kgnVar.a);
                if (str == null) {
                    str = kgnVar.b;
                } else if (!str.equals(kgnVar.b)) {
                    throw new IllegalArgumentException("Incompatible native library names in configurations: " + str + " and " + kgnVar.b);
                }
            }
        }
        kgw kgwVar = ((kgs) createBuilder.b).e;
        if (kgwVar == null) {
            kgwVar = kgw.a;
        }
        kgx kgxVar = kgwVar.d;
        if (kgxVar == null) {
            kgxVar = kgx.a;
        }
        khe kheVar = kgxVar.c;
        if (kheVar == null) {
            kheVar = khe.a;
        }
        if (kheVar.b.size() > 1) {
            Stream sorted = Collection.EL.stream(kheVar.b).distinct().sorted(Comparator.CC.comparing(new Function() { // from class: hax
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((khd) obj).c;
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }));
            int i = lgq.d;
            List list = (List) sorted.collect(led.a);
            mns builder = kheVar.toBuilder();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            ((khe) builder.b).b = khe.emptyProtobufList();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            khe kheVar2 = (khe) builder.b;
            kheVar2.a();
            mmh.addAll(list, kheVar2.b);
            khe kheVar3 = (khe) builder.m();
            kgw kgwVar2 = ((kgs) createBuilder.b).e;
            if (kgwVar2 == null) {
                kgwVar2 = kgw.a;
            }
            mnu mnuVar = (mnu) kgwVar2.toBuilder();
            kgw kgwVar3 = ((kgs) createBuilder.b).e;
            if (kgwVar3 == null) {
                kgwVar3 = kgw.a;
            }
            kgx kgxVar2 = kgwVar3.d;
            if (kgxVar2 == null) {
                kgxVar2 = kgx.a;
            }
            mns builder2 = kgxVar2.toBuilder();
            if (!builder2.b.isMutable()) {
                builder2.o();
            }
            kgx kgxVar3 = (kgx) builder2.b;
            kheVar3.getClass();
            kgxVar3.c = kheVar3;
            kgxVar3.b |= 8;
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            kgw kgwVar4 = (kgw) mnuVar.b;
            kgx kgxVar4 = (kgx) builder2.m();
            kgxVar4.getClass();
            kgwVar4.d = kgxVar4;
            kgwVar4.b |= 32768;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            kgs kgsVar = (kgs) createBuilder.b;
            kgw kgwVar5 = (kgw) mnuVar.m();
            kgwVar5.getClass();
            kgsVar.e = kgwVar5;
            kgsVar.b |= 1;
        }
        kgw kgwVar6 = ((kgs) createBuilder.b).e;
        if (kgwVar6 == null) {
            kgwVar6 = kgw.a;
        }
        if ((kgwVar6.b & Integer.MIN_VALUE) != 0) {
            kha khaVar = kgwVar6.c;
            if (khaVar == null) {
                khaVar = kha.a;
            }
            if ((khaVar.b & 1) != 0) {
                kgi kgiVar = kgwVar6.e;
                if (kgiVar == null) {
                    kgiVar = kgi.a;
                }
                kha khaVar2 = kgwVar6.c;
                if (khaVar2 == null) {
                    khaVar2 = kha.a;
                }
                kgi kgiVar2 = khaVar2.c;
                if (kgiVar2 == null) {
                    kgiVar2 = kgi.a;
                }
                kgi J = J(kgiVar, kgiVar2);
                kgi J2 = J(kgiVar2, kgiVar);
                kgw kgwVar7 = ((kgs) createBuilder.b).e;
                if (kgwVar7 == null) {
                    kgwVar7 = kgw.a;
                }
                mnu mnuVar2 = (mnu) kgwVar7.toBuilder();
                if (!mnuVar2.b.isMutable()) {
                    mnuVar2.o();
                }
                kgw kgwVar8 = (kgw) mnuVar2.b;
                J.getClass();
                kgwVar8.e = J;
                kgwVar8.b = Integer.MIN_VALUE | kgwVar8.b;
                kha khaVar3 = kgwVar6.c;
                if (khaVar3 == null) {
                    khaVar3 = kha.a;
                }
                mns builder3 = khaVar3.toBuilder();
                if (!builder3.b.isMutable()) {
                    builder3.o();
                }
                kha khaVar4 = (kha) builder3.b;
                J2.getClass();
                khaVar4.c = J2;
                khaVar4.b |= 1;
                if (!mnuVar2.b.isMutable()) {
                    mnuVar2.o();
                }
                kgw kgwVar9 = (kgw) mnuVar2.b;
                kha khaVar5 = (kha) builder3.m();
                khaVar5.getClass();
                kgwVar9.c = khaVar5;
                kgwVar9.b |= 256;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                kgs kgsVar2 = (kgs) createBuilder.b;
                kgw kgwVar10 = (kgw) mnuVar2.m();
                kgwVar10.getClass();
                kgsVar2.e = kgwVar10;
                kgsVar2.b |= 1;
            }
        }
        return new kgn((kgs) createBuilder.m(), str);
    }

    public static final long g(boolean z, boolean z2, boolean z3, int i, int i2, int i3, long j) {
        long j2;
        long j3;
        long j4 = 0;
        if (true != z) {
            j2 = 0;
        } else {
            j2 = 1;
        }
        if (true != z2) {
            j3 = 0;
        } else {
            j3 = 1;
        }
        long j5 = j2 + j2;
        if (true == z3) {
            j4 = 1;
        }
        long j6 = j3 | j5;
        return (((((((((j6 + j6) | j4) << 6) | (i + 21)) << 6) | (i2 + 21)) << 6) | (i3 + 21)) << 43) | j;
    }

    public static ThreadFactory h(String str, ThreadFactory threadFactory) {
        nhh nhhVar = new nhh(null, null);
        nhhVar.g();
        nhhVar.h(str.concat(" Thread #%d"));
        nhhVar.c = threadFactory;
        return nhh.j(nhhVar);
    }

    public static ExecutorService i(hsm hsmVar, ThreadFactory threadFactory, final hss hssVar) {
        if (hsmVar.c) {
            threadFactory = new hsv(threadFactory, hssVar);
        }
        if (hsmVar.d != hso.a) {
            threadFactory = new hsq(threadFactory);
        }
        return new lut(hsmVar.b, threadFactory, new Runnable() { // from class: hqw
            @Override // java.lang.Runnable
            public final void run() {
                int i = r2;
                hss hssVar2 = hssVar;
                if (i != 0) {
                    hssVar2.b();
                } else {
                    hssVar2.a();
                }
            }
        }, new Runnable() { // from class: hqw
            @Override // java.lang.Runnable
            public final void run() {
                int i = r2;
                hss hssVar2 = hssVar;
                if (i != 0) {
                    hssVar2.b();
                } else {
                    hssVar2.a();
                }
            }
        });
    }

    public static mar j() {
        hqz hqzVar = new hqz(h("Scheduler", new ThreadFactory() { // from class: hqx
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable);
            }
        }));
        hqzVar.setRemoveOnCancelPolicy(true);
        return mgb.C(hqzVar);
    }

    public static hss k(ico icoVar, hsm hsmVar) {
        if (hsmVar.c) {
            return icoVar.b(hsmVar);
        }
        return hss.a;
    }

    public static man l(final man manVar, final Callable callable, final Executor executor) {
        hgz.at(executor);
        final mbc mbcVar = new mbc();
        manVar.c(new Runnable() { // from class: ihr
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                Executor executor2 = executor;
                final mbc mbcVar2 = mbc.this;
                if (mbcVar2.isCancelled()) {
                    return;
                }
                try {
                    final man manVar2 = (man) callable2.call();
                    final man manVar3 = manVar;
                    if (manVar2 == null) {
                        mbcVar2.p(manVar3);
                    } else {
                        manVar2.c(new Runnable() { // from class: ihq
                            @Override // java.lang.Runnable
                            public final void run() {
                                man manVar4 = man.this;
                                mbc mbcVar3 = mbcVar2;
                                try {
                                    mgb.P(manVar4);
                                } catch (ExecutionException e) {
                                    mbcVar3.n(e.getCause());
                                } catch (Throwable th) {
                                    mbcVar3.n(th);
                                }
                                mbcVar3.p(manVar3);
                            }
                        }, executor2);
                    }
                } catch (Exception e) {
                    mbcVar2.n(e);
                }
            }
        }, executor);
        return mbcVar;
    }

    public static int m(int i) {
        if (i != 0) {
            switch (i) {
                case 950:
                    return 951;
                case 951:
                    return 952;
                case 952:
                    return 953;
                default:
                    switch (i) {
                        case 1001:
                            return 1002;
                        case 1002:
                            return 1003;
                        case 1003:
                            return 1004;
                        case 1004:
                            return 1005;
                        case 1005:
                            return 1006;
                        default:
                            return 0;
                    }
            }
        }
        return 1;
    }

    public static final bgy n(int i, lwo lwoVar) {
        mns createBuilder = bgy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgy bgyVar = (bgy) mnzVar;
        bgyVar.b |= 32;
        bgyVar.h = i;
        String str = lwoVar.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgy bgyVar2 = (bgy) mnzVar2;
        str.getClass();
        bgyVar2.b |= 1;
        bgyVar2.c = str;
        long j = lwoVar.i;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgy bgyVar3 = (bgy) mnzVar3;
        bgyVar3.b |= 4;
        bgyVar3.e = j;
        int i2 = lwoVar.f;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        bgy bgyVar4 = (bgy) mnzVar4;
        bgyVar4.b |= 8;
        bgyVar4.f = i2;
        boolean z = lwoVar.h;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        bgy bgyVar5 = (bgy) mnzVar5;
        bgyVar5.b |= 16;
        bgyVar5.g = z;
        String str2 = lwoVar.c;
        String str3 = lwoVar.j;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        bgy bgyVar6 = (bgy) createBuilder.b;
        str3.getClass();
        bgyVar6.b |= 2;
        bgyVar6.d = str3;
        return (bgy) createBuilder.m();
    }

    public static final void o(mpk mpkVar, int i) {
        lwq lwqVar = (lwq) mpkVar;
        int i2 = (int) lwqVar.f;
        lwo lwoVar = lwqVar.e;
        if (lwoVar == null) {
            lwoVar = lwo.a;
        }
        q(210802, i - 1, n(i2, lwoVar).toByteArray());
    }

    public static void p(int i, byte[] bArr) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeByteArray(bArr);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static void q(int i, int i2, byte[] bArr) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeInt(i2);
        newBuilder.writeByteArray(bArr);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static SharedPreferences r(Context context, String str, kzi kziVar) {
        return context.getSharedPreferences(u(str, kziVar), 0);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [mpk, java.lang.Object] */
    public static mpk s(String str, mpr mprVar) {
        try {
            byte[] decode = Base64.decode(str, 3);
            mnl mnlVar = mnl.a;
            mpt mptVar = mpt.a;
            return mprVar.h(decode, mnl.a);
        } catch (IllegalArgumentException e) {
            throw new mor(new IOException(e), null);
        }
    }

    public static mpk t(SharedPreferences sharedPreferences, String str, mpr mprVar) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            return s(string, mprVar);
        } catch (mor unused) {
            return null;
        }
    }

    public static String u(String str, kzi kziVar) {
        if (kziVar != null && kziVar.e()) {
            return str.concat((String) kziVar.b());
        }
        return str;
    }

    public static String v(mpk mpkVar) {
        return Base64.encodeToString(mpkVar.toByteArray(), 3);
    }

    public static void w(SharedPreferences.Editor editor, String str) {
        editor.remove(str);
    }

    public static void x(SharedPreferences.Editor editor, String str, mpk mpkVar) {
        editor.putString(str, v(mpkVar));
    }

    public static boolean y(SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.edit().remove(str).commit();
    }

    public static boolean z(SharedPreferences sharedPreferences, String str, mpk mpkVar) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        x(edit, str, mpkVar);
        return edit.commit();
    }

    public gsc(Face face) {
        if (face.getLeftEyePosition() != null && face.getRightEyePosition() != null) {
            Point leftEyePosition = face.getLeftEyePosition();
            Point rightEyePosition = face.getRightEyePosition();
            Math.atan2(rightEyePosition.x - leftEyePosition.x, rightEyePosition.y - leftEyePosition.y);
        }
        face.getScore();
    }
}
