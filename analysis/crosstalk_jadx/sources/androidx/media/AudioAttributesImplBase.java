package androidx.media;

import java.util.Arrays;
/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    public int f4679a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f4680b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f4681c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f4682d = -1;

    public int a() {
        return this.f4680b;
    }

    public int b() {
        int i10 = this.f4681c;
        int c10 = c();
        if (c10 == 6) {
            i10 |= 4;
        } else if (c10 == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f4682d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f4681c, this.f4679a);
    }

    public int d() {
        return this.f4679a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplBase) {
            AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
            return this.f4680b == audioAttributesImplBase.a() && this.f4681c == audioAttributesImplBase.b() && this.f4679a == audioAttributesImplBase.d() && this.f4682d == audioAttributesImplBase.f4682d;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4680b), Integer.valueOf(this.f4681c), Integer.valueOf(this.f4679a), Integer.valueOf(this.f4682d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f4682d != -1) {
            sb.append(" stream=");
            sb.append(this.f4682d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f4679a));
        sb.append(" content=");
        sb.append(this.f4680b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f4681c).toUpperCase());
        return sb.toString();
    }
}
