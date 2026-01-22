package n5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
/* loaded from: classes.dex */
public final class o {
    public static final k5.w<BigInteger> A;
    public static final k5.w<m5.g> B;
    public static final k5.x C;
    public static final k5.w<StringBuilder> D;
    public static final k5.x E;
    public static final k5.w<StringBuffer> F;
    public static final k5.x G;
    public static final k5.w<URL> H;
    public static final k5.x I;
    public static final k5.w<URI> J;
    public static final k5.x K;
    public static final k5.w<InetAddress> L;
    public static final k5.x M;
    public static final k5.w<UUID> N;
    public static final k5.x O;
    public static final k5.w<Currency> P;
    public static final k5.x Q;
    public static final k5.w<Calendar> R;
    public static final k5.x S;
    public static final k5.w<Locale> T;
    public static final k5.x U;
    public static final k5.w<k5.j> V;
    public static final k5.x W;
    public static final k5.x X;

    /* renamed from: a  reason: collision with root package name */
    public static final k5.w<Class> f11968a;

    /* renamed from: b  reason: collision with root package name */
    public static final k5.x f11969b;

    /* renamed from: c  reason: collision with root package name */
    public static final k5.w<BitSet> f11970c;

    /* renamed from: d  reason: collision with root package name */
    public static final k5.x f11971d;

    /* renamed from: e  reason: collision with root package name */
    public static final k5.w<Boolean> f11972e;

    /* renamed from: f  reason: collision with root package name */
    public static final k5.w<Boolean> f11973f;

    /* renamed from: g  reason: collision with root package name */
    public static final k5.x f11974g;

    /* renamed from: h  reason: collision with root package name */
    public static final k5.w<Number> f11975h;

    /* renamed from: i  reason: collision with root package name */
    public static final k5.x f11976i;

    /* renamed from: j  reason: collision with root package name */
    public static final k5.w<Number> f11977j;

    /* renamed from: k  reason: collision with root package name */
    public static final k5.x f11978k;

    /* renamed from: l  reason: collision with root package name */
    public static final k5.w<Number> f11979l;

    /* renamed from: m  reason: collision with root package name */
    public static final k5.x f11980m;

    /* renamed from: n  reason: collision with root package name */
    public static final k5.w<AtomicInteger> f11981n;

    /* renamed from: o  reason: collision with root package name */
    public static final k5.x f11982o;

    /* renamed from: p  reason: collision with root package name */
    public static final k5.w<AtomicBoolean> f11983p;

    /* renamed from: q  reason: collision with root package name */
    public static final k5.x f11984q;

    /* renamed from: r  reason: collision with root package name */
    public static final k5.w<AtomicIntegerArray> f11985r;

    /* renamed from: s  reason: collision with root package name */
    public static final k5.x f11986s;

    /* renamed from: t  reason: collision with root package name */
    public static final k5.w<Number> f11987t;

    /* renamed from: u  reason: collision with root package name */
    public static final k5.w<Number> f11988u;

    /* renamed from: v  reason: collision with root package name */
    public static final k5.w<Number> f11989v;

    /* renamed from: w  reason: collision with root package name */
    public static final k5.w<Character> f11990w;

    /* renamed from: x  reason: collision with root package name */
    public static final k5.x f11991x;

    /* renamed from: y  reason: collision with root package name */
    public static final k5.w<String> f11992y;

    /* renamed from: z  reason: collision with root package name */
    public static final k5.w<BigDecimal> f11993z;

    /* loaded from: classes.dex */
    class a extends k5.w<AtomicIntegerArray> {
        a() {
        }

        @Override // k5.w
        /* renamed from: e */
        public AtomicIntegerArray b(s5.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.F()));
                } catch (NumberFormatException e10) {
                    throw new k5.r(e10);
                }
            }
            aVar.i();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, AtomicIntegerArray atomicIntegerArray) {
            cVar.c();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.P(atomicIntegerArray.get(i10));
            }
            cVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a0 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11994a;

        static {
            int[] iArr = new int[s5.b.values().length];
            f11994a = iArr;
            try {
                iArr[s5.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11994a[s5.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11994a[s5.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11994a[s5.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11994a[s5.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11994a[s5.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends k5.w<Number> {
        b() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            try {
                return Long.valueOf(aVar.G());
            } catch (NumberFormatException e10) {
                throw new k5.r(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.P(number.longValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class b0 extends k5.w<Boolean> {
        b0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Boolean b(s5.a aVar) {
            s5.b Q = aVar.Q();
            if (Q != s5.b.NULL) {
                return Q == s5.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.O())) : Boolean.valueOf(aVar.B());
            }
            aVar.K();
            return null;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Boolean bool) {
            cVar.Q(bool);
        }
    }

    /* loaded from: classes.dex */
    class c extends k5.w<Number> {
        c() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Float.valueOf((float) aVar.D());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            cVar.R(number);
        }
    }

    /* loaded from: classes.dex */
    class c0 extends k5.w<Boolean> {
        c0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Boolean b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Boolean.valueOf(aVar.O());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Boolean bool) {
            cVar.S(bool == null ? "null" : bool.toString());
        }
    }

    /* loaded from: classes.dex */
    class d extends k5.w<Number> {
        d() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Double.valueOf(aVar.D());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.O(number.doubleValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class d0 extends k5.w<Number> {
        d0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            try {
                int F = aVar.F();
                if (F > 255 || F < -128) {
                    throw new k5.r("Lossy conversion from " + F + " to byte; at path " + aVar.t());
                }
                return Byte.valueOf((byte) F);
            } catch (NumberFormatException e10) {
                throw new k5.r(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.P(number.byteValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends k5.w<Character> {
        e() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Character b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            if (O.length() == 1) {
                return Character.valueOf(O.charAt(0));
            }
            throw new k5.r("Expecting character, got: " + O + "; at " + aVar.t());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Character ch) {
            cVar.S(ch == null ? null : String.valueOf(ch));
        }
    }

    /* loaded from: classes.dex */
    class e0 extends k5.w<Number> {
        e0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            try {
                int F = aVar.F();
                if (F > 65535 || F < -32768) {
                    throw new k5.r("Lossy conversion from " + F + " to short; at path " + aVar.t());
                }
                return Short.valueOf((short) F);
            } catch (NumberFormatException e10) {
                throw new k5.r(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.P(number.shortValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class f extends k5.w<String> {
        f() {
        }

        @Override // k5.w
        /* renamed from: e */
        public String b(s5.a aVar) {
            s5.b Q = aVar.Q();
            if (Q != s5.b.NULL) {
                return Q == s5.b.BOOLEAN ? Boolean.toString(aVar.B()) : aVar.O();
            }
            aVar.K();
            return null;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, String str) {
            cVar.S(str);
        }
    }

    /* loaded from: classes.dex */
    class f0 extends k5.w<Number> {
        f0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            try {
                return Integer.valueOf(aVar.F());
            } catch (NumberFormatException e10) {
                throw new k5.r(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.P(number.intValue());
            }
        }
    }

    /* loaded from: classes.dex */
    class g extends k5.w<BigDecimal> {
        g() {
        }

        @Override // k5.w
        /* renamed from: e */
        public BigDecimal b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            try {
                return new BigDecimal(O);
            } catch (NumberFormatException e10) {
                throw new k5.r("Failed parsing '" + O + "' as BigDecimal; at path " + aVar.t(), e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, BigDecimal bigDecimal) {
            cVar.R(bigDecimal);
        }
    }

    /* loaded from: classes.dex */
    class g0 extends k5.w<AtomicInteger> {
        g0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public AtomicInteger b(s5.a aVar) {
            try {
                return new AtomicInteger(aVar.F());
            } catch (NumberFormatException e10) {
                throw new k5.r(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, AtomicInteger atomicInteger) {
            cVar.P(atomicInteger.get());
        }
    }

    /* loaded from: classes.dex */
    class h extends k5.w<BigInteger> {
        h() {
        }

        @Override // k5.w
        /* renamed from: e */
        public BigInteger b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            try {
                return new BigInteger(O);
            } catch (NumberFormatException e10) {
                throw new k5.r("Failed parsing '" + O + "' as BigInteger; at path " + aVar.t(), e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, BigInteger bigInteger) {
            cVar.R(bigInteger);
        }
    }

    /* loaded from: classes.dex */
    class h0 extends k5.w<AtomicBoolean> {
        h0() {
        }

        @Override // k5.w
        /* renamed from: e */
        public AtomicBoolean b(s5.a aVar) {
            return new AtomicBoolean(aVar.B());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, AtomicBoolean atomicBoolean) {
            cVar.T(atomicBoolean.get());
        }
    }

    /* loaded from: classes.dex */
    class i extends k5.w<m5.g> {
        i() {
        }

        @Override // k5.w
        /* renamed from: e */
        public m5.g b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return new m5.g(aVar.O());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, m5.g gVar) {
            cVar.R(gVar);
        }
    }

    /* loaded from: classes.dex */
    private static final class i0<T extends Enum<T>> extends k5.w<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f11995a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, T> f11996b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private final Map<T, String> f11997c = new HashMap();

        /* loaded from: classes.dex */
        class a implements PrivilegedAction<Field[]> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f11998a;

            a(Class cls) {
                this.f11998a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a */
            public Field[] run() {
                Field[] declaredFields = this.f11998a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i0(Class<T> cls) {
            Field[] fieldArr;
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String name = r42.name();
                    String str = r42.toString();
                    l5.c cVar = (l5.c) field.getAnnotation(l5.c.class);
                    if (cVar != null) {
                        name = cVar.value();
                        for (String str2 : cVar.alternate()) {
                            this.f11995a.put(str2, r42);
                        }
                    }
                    this.f11995a.put(name, r42);
                    this.f11996b.put(str, r42);
                    this.f11997c.put(r42, name);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // k5.w
        /* renamed from: e */
        public T b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            T t9 = this.f11995a.get(O);
            return t9 == null ? this.f11996b.get(O) : t9;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, T t9) {
            cVar.S(t9 == null ? null : this.f11997c.get(t9));
        }
    }

    /* loaded from: classes.dex */
    class j extends k5.w<StringBuilder> {
        j() {
        }

        @Override // k5.w
        /* renamed from: e */
        public StringBuilder b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return new StringBuilder(aVar.O());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, StringBuilder sb) {
            cVar.S(sb == null ? null : sb.toString());
        }
    }

    /* loaded from: classes.dex */
    class k extends k5.w<Class> {
        k() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Class b(s5.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* loaded from: classes.dex */
    class l extends k5.w<StringBuffer> {
        l() {
        }

        @Override // k5.w
        /* renamed from: e */
        public StringBuffer b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return new StringBuffer(aVar.O());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, StringBuffer stringBuffer) {
            cVar.S(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* loaded from: classes.dex */
    class m extends k5.w<URL> {
        m() {
        }

        @Override // k5.w
        /* renamed from: e */
        public URL b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            if ("null".equals(O)) {
                return null;
            }
            return new URL(O);
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, URL url) {
            cVar.S(url == null ? null : url.toExternalForm());
        }
    }

    /* loaded from: classes.dex */
    class n extends k5.w<URI> {
        n() {
        }

        @Override // k5.w
        /* renamed from: e */
        public URI b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            try {
                String O = aVar.O();
                if ("null".equals(O)) {
                    return null;
                }
                return new URI(O);
            } catch (URISyntaxException e10) {
                throw new k5.k(e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, URI uri) {
            cVar.S(uri == null ? null : uri.toASCIIString());
        }
    }

    /* renamed from: n5.o$o  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0185o extends k5.w<InetAddress> {
        C0185o() {
        }

        @Override // k5.w
        /* renamed from: e */
        public InetAddress b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return InetAddress.getByName(aVar.O());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, InetAddress inetAddress) {
            cVar.S(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* loaded from: classes.dex */
    class p extends k5.w<UUID> {
        p() {
        }

        @Override // k5.w
        /* renamed from: e */
        public UUID b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            String O = aVar.O();
            try {
                return UUID.fromString(O);
            } catch (IllegalArgumentException e10) {
                throw new k5.r("Failed parsing '" + O + "' as UUID; at path " + aVar.t(), e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, UUID uuid) {
            cVar.S(uuid == null ? null : uuid.toString());
        }
    }

    /* loaded from: classes.dex */
    class q extends k5.w<Currency> {
        q() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Currency b(s5.a aVar) {
            String O = aVar.O();
            try {
                return Currency.getInstance(O);
            } catch (IllegalArgumentException e10) {
                throw new k5.r("Failed parsing '" + O + "' as Currency; at path " + aVar.t(), e10);
            }
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Currency currency) {
            cVar.S(currency.getCurrencyCode());
        }
    }

    /* loaded from: classes.dex */
    class r extends k5.w<Calendar> {
        r() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Calendar b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            aVar.b();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (aVar.Q() != s5.b.END_OBJECT) {
                String I = aVar.I();
                int F = aVar.F();
                if ("year".equals(I)) {
                    i10 = F;
                } else if ("month".equals(I)) {
                    i11 = F;
                } else if ("dayOfMonth".equals(I)) {
                    i12 = F;
                } else if ("hourOfDay".equals(I)) {
                    i13 = F;
                } else if ("minute".equals(I)) {
                    i14 = F;
                } else if ("second".equals(I)) {
                    i15 = F;
                }
            }
            aVar.l();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Calendar calendar) {
            if (calendar == null) {
                cVar.y();
                return;
            }
            cVar.g();
            cVar.u("year");
            cVar.P(calendar.get(1));
            cVar.u("month");
            cVar.P(calendar.get(2));
            cVar.u("dayOfMonth");
            cVar.P(calendar.get(5));
            cVar.u("hourOfDay");
            cVar.P(calendar.get(11));
            cVar.u("minute");
            cVar.P(calendar.get(12));
            cVar.u("second");
            cVar.P(calendar.get(13));
            cVar.l();
        }
    }

    /* loaded from: classes.dex */
    class s extends k5.w<Locale> {
        s() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Locale b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.O(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (nextToken2 == null && nextToken3 == null) ? new Locale(nextToken) : nextToken3 == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, nextToken3);
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Locale locale) {
            cVar.S(locale == null ? null : locale.toString());
        }
    }

    /* loaded from: classes.dex */
    class t extends k5.w<k5.j> {
        t() {
        }

        private k5.j f(s5.a aVar, s5.b bVar) {
            int i10 = a0.f11994a[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6) {
                            aVar.K();
                            return k5.l.f11210e;
                        }
                        throw new IllegalStateException("Unexpected token: " + bVar);
                    }
                    return new k5.o(Boolean.valueOf(aVar.B()));
                }
                return new k5.o(aVar.O());
            }
            return new k5.o(new m5.g(aVar.O()));
        }

        private k5.j g(s5.a aVar, s5.b bVar) {
            int i10 = a0.f11994a[bVar.ordinal()];
            if (i10 == 4) {
                aVar.a();
                return new k5.g();
            } else if (i10 != 5) {
                return null;
            } else {
                aVar.b();
                return new k5.m();
            }
        }

        @Override // k5.w
        /* renamed from: e */
        public k5.j b(s5.a aVar) {
            if (aVar instanceof n5.f) {
                return ((n5.f) aVar).d0();
            }
            s5.b Q = aVar.Q();
            k5.j g10 = g(aVar, Q);
            if (g10 == null) {
                return f(aVar, Q);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.u()) {
                    String I = g10 instanceof k5.m ? aVar.I() : null;
                    s5.b Q2 = aVar.Q();
                    k5.j g11 = g(aVar, Q2);
                    boolean z9 = g11 != null;
                    if (g11 == null) {
                        g11 = f(aVar, Q2);
                    }
                    if (g10 instanceof k5.g) {
                        ((k5.g) g10).x(g11);
                    } else {
                        ((k5.m) g10).x(I, g11);
                    }
                    if (z9) {
                        arrayDeque.addLast(g10);
                        g10 = g11;
                    }
                } else {
                    if (g10 instanceof k5.g) {
                        aVar.i();
                    } else {
                        aVar.l();
                    }
                    if (arrayDeque.isEmpty()) {
                        return g10;
                    }
                    g10 = (k5.j) arrayDeque.removeLast();
                }
            }
        }

        @Override // k5.w
        /* renamed from: h */
        public void d(s5.c cVar, k5.j jVar) {
            if (jVar == null || jVar.u()) {
                cVar.y();
            } else if (jVar.w()) {
                k5.o o10 = jVar.o();
                if (o10.F()) {
                    cVar.R(o10.B());
                } else if (o10.D()) {
                    cVar.T(o10.x());
                } else {
                    cVar.S(o10.C());
                }
            } else if (jVar.s()) {
                cVar.c();
                Iterator<k5.j> it = jVar.g().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.i();
            } else if (!jVar.v()) {
                throw new IllegalArgumentException("Couldn't write " + jVar.getClass());
            } else {
                cVar.g();
                for (Map.Entry<String, k5.j> entry : jVar.m().y()) {
                    cVar.u(entry.getKey());
                    d(cVar, entry.getValue());
                }
                cVar.l();
            }
        }
    }

    /* loaded from: classes.dex */
    class u implements k5.x {
        u() {
        }

        @Override // k5.x
        public <T> k5.w<T> c(k5.e eVar, r5.a<T> aVar) {
            Class c10 = aVar.c();
            if (!Enum.class.isAssignableFrom(c10) || c10 == Enum.class) {
                return null;
            }
            if (!c10.isEnum()) {
                c10 = (Class<? super Object>) c10.getSuperclass();
            }
            return new i0(c10);
        }
    }

    /* loaded from: classes.dex */
    class v extends k5.w<BitSet> {
        v() {
        }

        @Override // k5.w
        /* renamed from: e */
        public BitSet b(s5.a aVar) {
            BitSet bitSet = new BitSet();
            aVar.a();
            s5.b Q = aVar.Q();
            int i10 = 0;
            while (Q != s5.b.END_ARRAY) {
                int i11 = a0.f11994a[Q.ordinal()];
                boolean z9 = true;
                if (i11 == 1 || i11 == 2) {
                    int F = aVar.F();
                    if (F == 0) {
                        z9 = false;
                    } else if (F != 1) {
                        throw new k5.r("Invalid bitset value " + F + ", expected 0 or 1; at path " + aVar.t());
                    }
                } else if (i11 != 3) {
                    throw new k5.r("Invalid bitset value type: " + Q + "; at path " + aVar.p());
                } else {
                    z9 = aVar.B();
                }
                if (z9) {
                    bitSet.set(i10);
                }
                i10++;
                Q = aVar.Q();
            }
            aVar.i();
            return bitSet;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, BitSet bitSet) {
            cVar.c();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.P(bitSet.get(i10) ? 1L : 0L);
            }
            cVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class w implements k5.x {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Class f12000e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ k5.w f12001f;

        w(Class cls, k5.w wVar) {
            this.f12000e = cls;
            this.f12001f = wVar;
        }

        @Override // k5.x
        public <T> k5.w<T> c(k5.e eVar, r5.a<T> aVar) {
            if (aVar.c() == this.f12000e) {
                return this.f12001f;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12000e.getName() + ",adapter=" + this.f12001f + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class x implements k5.x {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Class f12002e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Class f12003f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ k5.w f12004g;

        x(Class cls, Class cls2, k5.w wVar) {
            this.f12002e = cls;
            this.f12003f = cls2;
            this.f12004g = wVar;
        }

        @Override // k5.x
        public <T> k5.w<T> c(k5.e eVar, r5.a<T> aVar) {
            Class<? super T> c10 = aVar.c();
            if (c10 == this.f12002e || c10 == this.f12003f) {
                return this.f12004g;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12003f.getName() + "+" + this.f12002e.getName() + ",adapter=" + this.f12004g + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class y implements k5.x {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Class f12005e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Class f12006f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ k5.w f12007g;

        y(Class cls, Class cls2, k5.w wVar) {
            this.f12005e = cls;
            this.f12006f = cls2;
            this.f12007g = wVar;
        }

        @Override // k5.x
        public <T> k5.w<T> c(k5.e eVar, r5.a<T> aVar) {
            Class<? super T> c10 = aVar.c();
            if (c10 == this.f12005e || c10 == this.f12006f) {
                return this.f12007g;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12005e.getName() + "+" + this.f12006f.getName() + ",adapter=" + this.f12007g + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class z implements k5.x {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Class f12008e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ k5.w f12009f;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* loaded from: classes.dex */
        class a<T1> extends k5.w<T1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f12010a;

            a(Class cls) {
                this.f12010a = cls;
            }

            @Override // k5.w
            public T1 b(s5.a aVar) {
                T1 t12 = (T1) z.this.f12009f.b(aVar);
                if (t12 == null || this.f12010a.isInstance(t12)) {
                    return t12;
                }
                throw new k5.r("Expected a " + this.f12010a.getName() + " but was " + t12.getClass().getName() + "; at path " + aVar.t());
            }

            @Override // k5.w
            public void d(s5.c cVar, T1 t12) {
                z.this.f12009f.d(cVar, t12);
            }
        }

        z(Class cls, k5.w wVar) {
            this.f12008e = cls;
            this.f12009f = wVar;
        }

        @Override // k5.x
        public <T2> k5.w<T2> c(k5.e eVar, r5.a<T2> aVar) {
            Class<? super T2> c10 = aVar.c();
            if (this.f12008e.isAssignableFrom(c10)) {
                return new a(c10);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f12008e.getName() + ",adapter=" + this.f12009f + "]";
        }
    }

    static {
        k5.w<Class> a10 = new k().a();
        f11968a = a10;
        f11969b = b(Class.class, a10);
        k5.w<BitSet> a11 = new v().a();
        f11970c = a11;
        f11971d = b(BitSet.class, a11);
        b0 b0Var = new b0();
        f11972e = b0Var;
        f11973f = new c0();
        f11974g = a(Boolean.TYPE, Boolean.class, b0Var);
        d0 d0Var = new d0();
        f11975h = d0Var;
        f11976i = a(Byte.TYPE, Byte.class, d0Var);
        e0 e0Var = new e0();
        f11977j = e0Var;
        f11978k = a(Short.TYPE, Short.class, e0Var);
        f0 f0Var = new f0();
        f11979l = f0Var;
        f11980m = a(Integer.TYPE, Integer.class, f0Var);
        k5.w<AtomicInteger> a12 = new g0().a();
        f11981n = a12;
        f11982o = b(AtomicInteger.class, a12);
        k5.w<AtomicBoolean> a13 = new h0().a();
        f11983p = a13;
        f11984q = b(AtomicBoolean.class, a13);
        k5.w<AtomicIntegerArray> a14 = new a().a();
        f11985r = a14;
        f11986s = b(AtomicIntegerArray.class, a14);
        f11987t = new b();
        f11988u = new c();
        f11989v = new d();
        e eVar = new e();
        f11990w = eVar;
        f11991x = a(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f11992y = fVar;
        f11993z = new g();
        A = new h();
        B = new i();
        C = b(String.class, fVar);
        j jVar = new j();
        D = jVar;
        E = b(StringBuilder.class, jVar);
        l lVar = new l();
        F = lVar;
        G = b(StringBuffer.class, lVar);
        m mVar = new m();
        H = mVar;
        I = b(URL.class, mVar);
        n nVar = new n();
        J = nVar;
        K = b(URI.class, nVar);
        C0185o c0185o = new C0185o();
        L = c0185o;
        M = d(InetAddress.class, c0185o);
        p pVar = new p();
        N = pVar;
        O = b(UUID.class, pVar);
        k5.w<Currency> a15 = new q().a();
        P = a15;
        Q = b(Currency.class, a15);
        r rVar = new r();
        R = rVar;
        S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        T = sVar;
        U = b(Locale.class, sVar);
        t tVar = new t();
        V = tVar;
        W = d(k5.j.class, tVar);
        X = new u();
    }

    public static <TT> k5.x a(Class<TT> cls, Class<TT> cls2, k5.w<? super TT> wVar) {
        return new x(cls, cls2, wVar);
    }

    public static <TT> k5.x b(Class<TT> cls, k5.w<TT> wVar) {
        return new w(cls, wVar);
    }

    public static <TT> k5.x c(Class<TT> cls, Class<? extends TT> cls2, k5.w<? super TT> wVar) {
        return new y(cls, cls2, wVar);
    }

    public static <T1> k5.x d(Class<T1> cls, k5.w<T1> wVar) {
        return new z(cls, wVar);
    }
}
