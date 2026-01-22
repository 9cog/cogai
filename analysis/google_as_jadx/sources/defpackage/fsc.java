package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsc  reason: default package */
/* loaded from: classes.dex */
public final class fsc {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;

    public fsc() {
    }

    public fsc(Bundle bundle) {
        if (bundle.containsKey("smartSelectionSingleWord")) {
            this.a = bundle.getBoolean("smartSelectionSingleWord");
        }
        if (bundle.containsKey("userSelectionSingleWord")) {
            this.b = bundle.getBoolean("userSelectionSingleWord");
        }
        if (bundle.containsKey("selectionModified")) {
            this.c = bundle.getBoolean("selectionModified");
        }
        if (bundle.containsKey("smartSelectionRangeStart")) {
            this.d = bundle.getInt("smartSelectionRangeStart");
        }
        if (bundle.containsKey("smartSelectionRangeEnd")) {
            this.e = bundle.getInt("smartSelectionRangeEnd");
        }
        if (bundle.containsKey("userSelectionRangeStart")) {
            this.f = bundle.getInt("userSelectionRangeStart");
        }
        if (bundle.containsKey("userSelectionRangeEnd")) {
            this.g = bundle.getInt("userSelectionRangeEnd");
        }
    }
}
