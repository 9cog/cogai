package androidx.camera.core.impl.utils;

import android.location.Location;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import x.r0;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2425c = "h";

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f2426d = new a();

    /* renamed from: e  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f2427e = new b();

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f2428f = new c();

    /* renamed from: g  reason: collision with root package name */
    private static final List<String> f2429g = i();

    /* renamed from: h  reason: collision with root package name */
    private static final List<String> f2430h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* renamed from: a  reason: collision with root package name */
    private final androidx.exifinterface.media.a f2431a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2432b = false;

    /* loaded from: classes.dex */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* loaded from: classes.dex */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* loaded from: classes.dex */
    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            final double f2433a;

            a(double d10) {
                this.f2433a = d10;
            }

            double a() {
                return this.f2433a / 2.23694d;
            }
        }

        static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        static a c(double d10) {
            return new a(d10);
        }
    }

    private h(androidx.exifinterface.media.a aVar) {
        this.f2431a = aVar;
    }

    private static Date a(String str) {
        return f2426d.get().parse(str);
    }

    private static Date b(String str) {
        return f2428f.get().parse(str);
    }

    private static Date c(String str) {
        return f2427e.get().parse(str);
    }

    public static h e(File file) {
        return f(file.toString());
    }

    public static h f(String str) {
        return new h(new androidx.exifinterface.media.a(str));
    }

    public static h g(androidx.camera.core.o oVar) {
        ByteBuffer b10 = oVar.e()[0].b();
        b10.rewind();
        byte[] bArr = new byte[b10.capacity()];
        b10.get(bArr);
        return h(new ByteArrayInputStream(bArr));
    }

    public static h h(InputStream inputStream) {
        return new h(new androidx.exifinterface.media.a(inputStream));
    }

    public static List<String> i() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    private long s(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return b(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private long t(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return a(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        } else if (str == null) {
            try {
                return c(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        } else {
            return s(str + " " + str2);
        }
    }

    public void d(h hVar) {
        ArrayList<String> arrayList = new ArrayList(f2429g);
        arrayList.removeAll(f2430h);
        for (String str : arrayList) {
            String f10 = this.f2431a.f(str);
            String f11 = hVar.f2431a.f(str);
            if (f10 != null && !f10.equals(f11)) {
                hVar.f2431a.Z(str, f10);
            }
        }
    }

    public String j() {
        return this.f2431a.f("ImageDescription");
    }

    public int k() {
        return this.f2431a.h("ImageLength", 0);
    }

    public Location l() {
        String f10 = this.f2431a.f("GPSProcessingMethod");
        double[] l10 = this.f2431a.l();
        double e10 = this.f2431a.e(0.0d);
        double g10 = this.f2431a.g("GPSSpeed", 0.0d);
        String f11 = this.f2431a.f("GPSSpeedRef");
        if (f11 == null) {
            f11 = "K";
        }
        long t9 = t(this.f2431a.f("GPSDateStamp"), this.f2431a.f("GPSTimeStamp"));
        if (l10 == null) {
            return null;
        }
        if (f10 == null) {
            f10 = f2425c;
        }
        Location location = new Location(f10);
        location.setLatitude(l10[0]);
        location.setLongitude(l10[1]);
        if (e10 != 0.0d) {
            location.setAltitude(e10);
        }
        if (g10 != 0.0d) {
            char c10 = 65535;
            int hashCode = f11.hashCode();
            if (hashCode != 75) {
                if (hashCode != 77) {
                    if (hashCode == 78 && f11.equals("N")) {
                        c10 = 1;
                    }
                } else if (f11.equals("M")) {
                    c10 = 0;
                }
            } else if (f11.equals("K")) {
                c10 = 2;
            }
            location.setSpeed((float) (c10 != 0 ? c10 != 1 ? d.a(g10) : d.b(g10) : d.c(g10)).a());
        }
        if (t9 != -1) {
            location.setTime(t9);
        }
        return location;
    }

    public int m() {
        return this.f2431a.h("Orientation", 0);
    }

    public int n() {
        switch (m()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long o() {
        long s9 = s(this.f2431a.f("DateTimeOriginal"));
        if (s9 == -1) {
            return -1L;
        }
        String f10 = this.f2431a.f("SubSecTimeOriginal");
        if (f10 != null) {
            try {
                long parseLong = Long.parseLong(f10);
                while (parseLong > 1000) {
                    parseLong /= 10;
                }
                return s9 + parseLong;
            } catch (NumberFormatException unused) {
                return s9;
            }
        }
        return s9;
    }

    public int p() {
        return this.f2431a.h("ImageWidth", 0);
    }

    public boolean q() {
        return m() == 2;
    }

    public boolean r() {
        int m10 = m();
        return m10 == 4 || m10 == 5 || m10 == 7;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(p()), Integer.valueOf(k()), Integer.valueOf(n()), Boolean.valueOf(r()), Boolean.valueOf(q()), l(), Long.valueOf(o()), j());
    }

    public void u(int i10) {
        androidx.exifinterface.media.a aVar;
        String valueOf;
        if (i10 % 90 != 0) {
            r0.k(f2425c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            aVar = this.f2431a;
            valueOf = String.valueOf(0);
        } else {
            int i11 = i10 % 360;
            int m10 = m();
            while (i11 < 0) {
                i11 += 90;
                switch (m10) {
                    case 2:
                        m10 = 5;
                        break;
                    case 3:
                    case 8:
                        m10 = 6;
                        break;
                    case 4:
                        m10 = 7;
                        break;
                    case 5:
                        m10 = 4;
                        break;
                    case 6:
                        m10 = 1;
                        break;
                    case 7:
                        m10 = 2;
                        break;
                    default:
                        m10 = 8;
                        break;
                }
            }
            while (i11 > 0) {
                i11 -= 90;
                switch (m10) {
                    case 2:
                        m10 = 7;
                        break;
                    case 3:
                        m10 = 8;
                        break;
                    case 4:
                        m10 = 5;
                        break;
                    case 5:
                        m10 = 2;
                        break;
                    case 6:
                        m10 = 3;
                        break;
                    case 7:
                        m10 = 4;
                        break;
                    case 8:
                        m10 = 1;
                        break;
                    default:
                        m10 = 6;
                        break;
                }
            }
            aVar = this.f2431a;
            valueOf = String.valueOf(m10);
        }
        aVar.Z("Orientation", valueOf);
    }
}
