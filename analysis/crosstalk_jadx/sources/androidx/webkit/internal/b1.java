package androidx.webkit.internal;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
/* loaded from: classes.dex */
public class b1 implements WebMessagePayloadBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private final int f5351a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5352b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5353c;

    public b1(String str) {
        this.f5351a = 0;
        this.f5352b = str;
        this.f5353c = null;
    }

    public b1(byte[] bArr) {
        this.f5351a = 1;
        this.f5352b = null;
        this.f5353c = bArr;
    }

    private void a(int i10) {
        if (this.f5351a == i10) {
            return;
        }
        throw new IllegalStateException("Expected " + i10 + ", but type is " + this.f5351a);
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public byte[] getAsArrayBuffer() {
        a(1);
        byte[] bArr = this.f5353c;
        Objects.requireNonNull(bArr);
        return bArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public String getAsString() {
        a(0);
        return this.f5352b;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[0];
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public int getType() {
        return this.f5351a;
    }
}
