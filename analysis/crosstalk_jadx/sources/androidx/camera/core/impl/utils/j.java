package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x.r0;
/* loaded from: classes.dex */
public class j {

    /* renamed from: c  reason: collision with root package name */
    static final String[] f2442c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: d  reason: collision with root package name */
    private static final l[] f2443d;

    /* renamed from: e  reason: collision with root package name */
    private static final l[] f2444e;

    /* renamed from: f  reason: collision with root package name */
    private static final l[] f2445f;

    /* renamed from: g  reason: collision with root package name */
    static final l[] f2446g;

    /* renamed from: h  reason: collision with root package name */
    private static final l[] f2447h;

    /* renamed from: i  reason: collision with root package name */
    static final l[][] f2448i;

    /* renamed from: j  reason: collision with root package name */
    static final HashSet<String> f2449j;

    /* renamed from: a  reason: collision with root package name */
    private final List<Map<String, i>> f2450a;

    /* renamed from: b  reason: collision with root package name */
    private final ByteOrder f2451b;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2452a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f2453b;

        static {
            int[] iArr = new int[c.values().length];
            f2453b = iArr;
            try {
                iArr[c.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2453b[c.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[androidx.camera.core.impl.r.values().length];
            f2452a = iArr2;
            try {
                iArr2[androidx.camera.core.impl.r.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2452a[androidx.camera.core.impl.r.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2452a[androidx.camera.core.impl.r.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        private static final Pattern f2454c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: d  reason: collision with root package name */
        private static final Pattern f2455d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: e  reason: collision with root package name */
        private static final Pattern f2456e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: f  reason: collision with root package name */
        static final List<HashMap<String, l>> f2457f = Collections.list(new a());

        /* renamed from: a  reason: collision with root package name */
        final List<Map<String, i>> f2458a = Collections.list(new C0021b());

        /* renamed from: b  reason: collision with root package name */
        private final ByteOrder f2459b;

        /* loaded from: classes.dex */
        class a implements Enumeration<HashMap<String, l>> {

            /* renamed from: a  reason: collision with root package name */
            int f2460a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public HashMap<String, l> nextElement() {
                l[] lVarArr;
                HashMap<String, l> hashMap = new HashMap<>();
                for (l lVar : j.f2448i[this.f2460a]) {
                    hashMap.put(lVar.f2473b, lVar);
                }
                this.f2460a++;
                return hashMap;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2460a < j.f2448i.length;
            }
        }

        /* renamed from: androidx.camera.core.impl.utils.j$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0021b implements Enumeration<Map<String, i>> {

            /* renamed from: a  reason: collision with root package name */
            int f2461a = 0;

            C0021b() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public Map<String, i> nextElement() {
                this.f2461a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2461a < j.f2448i.length;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements Enumeration<Map<String, i>> {

            /* renamed from: a  reason: collision with root package name */
            final Enumeration<Map<String, i>> f2463a;

            c() {
                this.f2463a = Collections.enumeration(b.this.f2458a);
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public Map<String, i> nextElement() {
                return new HashMap(this.f2463a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2463a.hasMoreElements();
            }
        }

        b(ByteOrder byteOrder) {
            this.f2459b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            if (str.contains(",")) {
                String[] split = str.split(",", -1);
                Pair<Integer, Integer> b10 = b(split[0]);
                if (((Integer) b10.first).intValue() == 2) {
                    return b10;
                }
                for (int i10 = 1; i10 < split.length; i10++) {
                    Pair<Integer, Integer> b11 = b(split[i10]);
                    int intValue = (((Integer) b11.first).equals(b10.first) || ((Integer) b11.second).equals(b10.first)) ? ((Integer) b10.first).intValue() : -1;
                    int intValue2 = (((Integer) b10.second).intValue() == -1 || !(((Integer) b11.first).equals(b10.second) || ((Integer) b11.second).equals(b10.second))) ? -1 : ((Integer) b10.second).intValue();
                    if (intValue == -1 && intValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (intValue == -1) {
                        b10 = new Pair<>(Integer.valueOf(intValue2), -1);
                    } else if (intValue2 == -1) {
                        b10 = new Pair<>(Integer.valueOf(intValue), -1);
                    }
                }
                return b10;
            } else if (!str.contains("/")) {
                try {
                    try {
                        long parseLong = Long.parseLong(str);
                        int i11 = (parseLong > 0L ? 1 : (parseLong == 0L ? 0 : -1));
                        return (i11 < 0 || parseLong > 65535) ? i11 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            } else {
                String[] split2 = str.split("/", -1);
                if (split2.length == 2) {
                    try {
                        long parseDouble = (long) Double.parseDouble(split2[0]);
                        long parseDouble2 = (long) Double.parseDouble(split2[1]);
                        if (parseDouble >= 0 && parseDouble2 >= 0) {
                            if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                                return new Pair<>(10, 5);
                            }
                            return new Pair<>(5, -1);
                        }
                        return new Pair<>(10, -1);
                    } catch (NumberFormatException unused3) {
                    }
                }
                return new Pair<>(2, -1);
            }
        }

        private void d(String str, String str2, List<Map<String, i>> list) {
            for (Map<String, i> map : list) {
                if (map.containsKey(str)) {
                    return;
                }
            }
            e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x018a, code lost:
            if (r7 != r0) goto L96;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void e(String str, String str2, List<Map<String, i>> list) {
            int i10;
            int i11;
            Map<String, i> map;
            i a10;
            Map<String, i> map2;
            i c10;
            Matcher matcher;
            b bVar = this;
            String str3 = str;
            String str4 = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && str4 != null) {
                boolean find = f2455d.matcher(str4).find();
                boolean find2 = f2456e.matcher(str4).find();
                if (str2.length() != 19 || (!find && !find2)) {
                    r0.k("ExifData", "Invalid value for " + str3 + " : " + str4);
                    return;
                } else if (find2) {
                    str4 = str4.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str5 = str3;
            int i12 = 2;
            int i13 = 1;
            if (str4 != null && j.f2449j.contains(str5)) {
                if (str5.equals("GPSTimeStamp")) {
                    if (!f2454c.matcher(str4).find()) {
                        r0.k("ExifData", "Invalid value for " + str5 + " : " + str4);
                        return;
                    }
                    str4 = Integer.parseInt((String) w0.h.k(matcher.group(1))) + "/1," + Integer.parseInt((String) w0.h.k(matcher.group(2))) + "/1," + Integer.parseInt((String) w0.h.k(matcher.group(3))) + "/1";
                } else {
                    try {
                        str4 = new m(Double.parseDouble(str4)).toString();
                    } catch (NumberFormatException e10) {
                        r0.l("ExifData", "Invalid value for " + str5 + " : " + str4, e10);
                        return;
                    }
                }
            }
            char c11 = 0;
            int i14 = 0;
            while (i14 < j.f2448i.length) {
                l lVar = f2457f.get(i14).get(str5);
                if (lVar != null) {
                    if (str4 == null) {
                        list.get(i14).remove(str5);
                    } else {
                        Pair<Integer, Integer> b10 = b(str4);
                        if (lVar.f2474c == ((Integer) b10.first).intValue() || lVar.f2474c == ((Integer) b10.second).intValue()) {
                            i11 = lVar.f2474c;
                        } else {
                            int i15 = lVar.f2475d;
                            if (i15 == -1 || !(i15 == ((Integer) b10.first).intValue() || lVar.f2475d == ((Integer) b10.second).intValue())) {
                                i11 = lVar.f2474c;
                                if (i11 != i13) {
                                    if (i11 != 7) {
                                    }
                                }
                            } else {
                                i11 = lVar.f2475d;
                            }
                        }
                        String str6 = "/";
                        switch (i11) {
                            case 1:
                                i10 = i14;
                                map = list.get(i10);
                                a10 = i.a(str4);
                                map.put(str5, a10);
                                break;
                            case 2:
                            case 7:
                                i10 = i14;
                                map = list.get(i10);
                                a10 = i.e(str4);
                                map.put(str5, a10);
                                break;
                            case 3:
                                i10 = i14;
                                String[] split = str4.split(",", -1);
                                int[] iArr = new int[split.length];
                                for (int i16 = 0; i16 < split.length; i16++) {
                                    iArr[i16] = Integer.parseInt(split[i16]);
                                }
                                map = list.get(i10);
                                a10 = i.i(iArr, bVar.f2459b);
                                map.put(str5, a10);
                                break;
                            case 4:
                                i10 = i14;
                                String[] split2 = str4.split(",", -1);
                                long[] jArr = new long[split2.length];
                                for (int i17 = 0; i17 < split2.length; i17++) {
                                    jArr[i17] = Long.parseLong(split2[i17]);
                                }
                                map = list.get(i10);
                                a10 = i.g(jArr, bVar.f2459b);
                                map.put(str5, a10);
                                break;
                            case 5:
                                String str7 = "/";
                                String[] split3 = str4.split(",", -1);
                                m[] mVarArr = new m[split3.length];
                                int i18 = 0;
                                while (i18 < split3.length) {
                                    String str8 = str7;
                                    String[] split4 = split3[i18].split(str8, -1);
                                    mVarArr[i18] = new m((long) Double.parseDouble(split4[c11]), (long) Double.parseDouble(split4[1]));
                                    i18++;
                                    str7 = str8;
                                    i14 = i14;
                                    c11 = 0;
                                }
                                i10 = i14;
                                map = list.get(i10);
                                a10 = i.h(mVarArr, bVar.f2459b);
                                map.put(str5, a10);
                                break;
                            case 9:
                                String[] split5 = str4.split(",", -1);
                                int[] iArr2 = new int[split5.length];
                                for (int i19 = 0; i19 < split5.length; i19++) {
                                    iArr2[i19] = Integer.parseInt(split5[i19]);
                                }
                                map2 = list.get(i14);
                                c10 = i.c(iArr2, bVar.f2459b);
                                map2.put(str5, c10);
                                break;
                            case 10:
                                String[] split6 = str4.split(",", -1);
                                m[] mVarArr2 = new m[split6.length];
                                int i20 = 0;
                                while (i20 < split6.length) {
                                    String[] split7 = split6[i20].split(str6, -1);
                                    mVarArr2[i20] = new m((long) Double.parseDouble(split7[c11]), (long) Double.parseDouble(split7[i13]));
                                    i20++;
                                    str6 = str6;
                                    i13 = 1;
                                }
                                map2 = list.get(i14);
                                bVar = this;
                                c10 = i.d(mVarArr2, bVar.f2459b);
                                map2.put(str5, c10);
                                break;
                            case 12:
                                String[] split8 = str4.split(",", -1);
                                double[] dArr = new double[split8.length];
                                for (int i21 = 0; i21 < split8.length; i21++) {
                                    dArr[i21] = Double.parseDouble(split8[i21]);
                                }
                                list.get(i14).put(str5, i.b(dArr, bVar.f2459b));
                                break;
                        }
                        i14 = i10 + 1;
                        i12 = 2;
                        c11 = 0;
                        i13 = 1;
                    }
                }
                i10 = i14;
                i14 = i10 + 1;
                i12 = 2;
                c11 = 0;
                i13 = 1;
            }
        }

        public j a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                d("ExposureProgram", String.valueOf(0), list);
                d("ExifVersion", "0230", list);
                d("ComponentsConfiguration", "1,2,3,0", list);
                d("MeteringMode", String.valueOf(0), list);
                d("LightSource", String.valueOf(0), list);
                d("FlashpixVersion", "0100", list);
                d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                d("FileSource", String.valueOf(3), list);
                d("SceneType", String.valueOf(1), list);
                d("CustomRendered", String.valueOf(0), list);
                d("SceneCaptureType", String.valueOf(0), list);
                d("Contrast", String.valueOf(0), list);
                d("Saturation", String.valueOf(0), list);
                d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                d("GPSVersionID", "2300", list);
                d("GPSSpeedRef", "K", list);
                d("GPSTrackRef", "T", list);
                d("GPSImgDirectionRef", "T", list);
                d("GPSDestBearingRef", "T", list);
                d("GPSDestDistanceRef", "K", list);
            }
            return new j(this.f2459b, list);
        }

        public b c(String str, String str2) {
            e(str, str2, this.f2458a);
            return this;
        }

        public b f(long j10) {
            return c("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(androidx.camera.core.impl.r rVar) {
            int i10;
            if (rVar == androidx.camera.core.impl.r.UNKNOWN) {
                return this;
            }
            int i11 = a.f2452a[rVar.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else if (i11 != 3) {
                r0.k("ExifData", "Unknown flash state: " + rVar);
                return this;
            } else {
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i10));
        }

        public b h(float f10) {
            return c("FocalLength", new m(f10 * 1000.0f, 1000L).toString());
        }

        public b i(int i10) {
            return c("ImageLength", String.valueOf(i10));
        }

        public b j(int i10) {
            return c("ImageWidth", String.valueOf(i10));
        }

        public b k(int i10) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        public b l(float f10) {
            return c("FNumber", String.valueOf(f10));
        }

        public b m(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                r0.k("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return c("Orientation", String.valueOf(i11));
        }

        public b n(c cVar) {
            int i10 = a.f2453b[cVar.ordinal()];
            return c("WhiteBalance", i10 != 1 ? i10 != 2 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        l[] lVarArr = {new l("ImageWidth", RecognitionOptions.QR_CODE, 3, 4), new l("ImageLength", 257, 3, 4), new l("Make", 271, 2), new l("Model", 272, 2), new l("Orientation", 274, 3), new l("XResolution", 282, 5), new l("YResolution", 283, 5), new l("ResolutionUnit", 296, 3), new l("Software", 305, 2), new l("DateTime", 306, 2), new l("YCbCrPositioning", 531, 3), new l("SubIFDPointer", 330, 4), new l("ExifIFDPointer", 34665, 4), new l("GPSInfoIFDPointer", 34853, 4)};
        f2443d = lVarArr;
        l[] lVarArr2 = {new l("ExposureTime", 33434, 5), new l("FNumber", 33437, 5), new l("ExposureProgram", 34850, 3), new l("PhotographicSensitivity", 34855, 3), new l("SensitivityType", 34864, 3), new l("ExifVersion", 36864, 2), new l("DateTimeOriginal", 36867, 2), new l("DateTimeDigitized", 36868, 2), new l("ComponentsConfiguration", 37121, 7), new l("ShutterSpeedValue", 37377, 10), new l("ApertureValue", 37378, 5), new l("BrightnessValue", 37379, 10), new l("ExposureBiasValue", 37380, 10), new l("MaxApertureValue", 37381, 5), new l("MeteringMode", 37383, 3), new l("LightSource", 37384, 3), new l("Flash", 37385, 3), new l("FocalLength", 37386, 5), new l("SubSecTime", 37520, 2), new l("SubSecTimeOriginal", 37521, 2), new l("SubSecTimeDigitized", 37522, 2), new l("FlashpixVersion", 40960, 7), new l("ColorSpace", 40961, 3), new l("PixelXDimension", 40962, 3, 4), new l("PixelYDimension", 40963, 3, 4), new l("InteroperabilityIFDPointer", 40965, 4), new l("FocalPlaneResolutionUnit", 41488, 3), new l("SensingMethod", 41495, 3), new l("FileSource", 41728, 7), new l("SceneType", 41729, 7), new l("CustomRendered", 41985, 3), new l("ExposureMode", 41986, 3), new l("WhiteBalance", 41987, 3), new l("SceneCaptureType", 41990, 3), new l("Contrast", 41992, 3), new l("Saturation", 41993, 3), new l("Sharpness", 41994, 3)};
        f2444e = lVarArr2;
        l[] lVarArr3 = {new l("GPSVersionID", 0, 1), new l("GPSLatitudeRef", 1, 2), new l("GPSLatitude", 2, 5, 10), new l("GPSLongitudeRef", 3, 2), new l("GPSLongitude", 4, 5, 10), new l("GPSAltitudeRef", 5, 1), new l("GPSAltitude", 6, 5), new l("GPSTimeStamp", 7, 5), new l("GPSSpeedRef", 12, 2), new l("GPSTrackRef", 14, 2), new l("GPSImgDirectionRef", 16, 2), new l("GPSDestBearingRef", 23, 2), new l("GPSDestDistanceRef", 25, 2)};
        f2445f = lVarArr3;
        f2446g = new l[]{new l("SubIFDPointer", 330, 4), new l("ExifIFDPointer", 34665, 4), new l("GPSInfoIFDPointer", 34853, 4), new l("InteroperabilityIFDPointer", 40965, 4)};
        l[] lVarArr4 = {new l("InteroperabilityIndex", 1, 2)};
        f2447h = lVarArr4;
        f2448i = new l[][]{lVarArr, lVarArr2, lVarArr3, lVarArr4};
        f2449j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    j(ByteOrder byteOrder, List<Map<String, i>> list) {
        w0.h.n(list.size() == f2448i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f2451b = byteOrder;
        this.f2450a = list;
    }

    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static j b(androidx.camera.core.o oVar, int i10) {
        b a10 = a();
        if (oVar.x() != null) {
            oVar.x().b(a10);
        }
        a10.m(i10);
        return a10.j(oVar.getWidth()).i(oVar.getHeight()).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, i> c(int i10) {
        int length = f2448i.length;
        w0.h.f(i10, 0, length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f2450a.get(i10);
    }

    public ByteOrder d() {
        return this.f2451b;
    }
}
