package me.carda.awesome_notifications.core.enumerators;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Locale;
/* loaded from: classes.dex */
public enum c implements q {
    none("none"),
    manifest("manifest"),
    dataSync("dataSync"),
    mediaPlayback("mediaPlayback"),
    redeliveryIntent("redeliveryIntent"),
    phoneCall("phoneCall"),
    connectedDevice("connectedDevice"),
    mediaProjection("mediaProjection"),
    location("location"),
    camera("camera"),
    microphone("microphone");
    
    static c[] valueList = (c[]) c.class.getEnumConstants();
    private final String safeName;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11818a;

        static {
            int[] iArr = new int[c.values().length];
            f11818a = iArr;
            try {
                iArr[c.camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11818a[c.connectedDevice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11818a[c.dataSync.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11818a[c.location.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11818a[c.manifest.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11818a[c.mediaPlayback.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11818a[c.mediaProjection.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11818a[c.microphone.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11818a[c.phoneCall.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11818a[c.none.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    c(String str) {
        this.safeName = str.toLowerCase(Locale.ENGLISH);
    }

    public static c i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'p')) {
            return phoneCall;
        }
        if (p.a(str, length, 0, 'n')) {
            return none;
        }
        if (p.a(str, length, 0, 'c')) {
            return p.a(str, length, 1, 'a') ? camera : connectedDevice;
        } else if (p.a(str, length, 0, 'm')) {
            return p.a(str, length, 1, 'i') ? microphone : p.a(str, length, 5, 'l') ? mediaPlayback : p.a(str, length, 5, 'r') ? mediaProjection : manifest;
        } else if (p.a(str, length, 0, 'd')) {
            return dataSync;
        } else {
            if (p.a(str, length, 0, 'l')) {
                return location;
            }
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }

    public int k() {
        switch (a.f11818a[ordinal()]) {
            case 1:
                return 64;
            case 2:
                return 16;
            case 3:
                return 1;
            case 4:
                return 8;
            case 5:
                return -1;
            case 6:
                return 2;
            case 7:
                return 32;
            case 8:
                return RecognitionOptions.ITF;
            case 9:
                return 4;
            default:
                return 0;
        }
    }
}
