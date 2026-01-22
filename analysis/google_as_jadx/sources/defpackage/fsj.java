package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsj  reason: default package */
/* loaded from: classes.dex */
public final class fsj {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public int L;
    public int M;
    public int N;
    public int O;
    public float P;
    public int Q;
    public boolean R;
    public List S;
    public boolean T;
    public List U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public int a;
    public String aa;
    public int ab;
    public boolean ac;
    public List ad;
    public boolean ae;
    public String af;
    public boolean ag;
    public List ah;
    public boolean ai;
    public String aj;
    public boolean ak;
    public String al;
    public boolean b;
    public List c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public String j;
    public boolean k;
    public String l;
    public boolean m;
    public String n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public String s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public fsj() {
    }

    public fsj(Bundle bundle) {
        if (bundle.containsKey("id")) {
            this.a = bundle.getInt("id");
        }
        if (bundle.containsKey("children")) {
            this.b = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("children");
            if (parcelableArrayList == null) {
                this.c = null;
            } else {
                this.c = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.c.add(null);
                    } else {
                        this.c.add(new fsj(bundle2));
                    }
                }
            }
        } else {
            this.b = false;
        }
        if (bundle.containsKey("left")) {
            this.d = bundle.getInt("left");
        }
        if (bundle.containsKey("top")) {
            this.e = bundle.getInt("top");
        }
        if (bundle.containsKey("width")) {
            this.f = bundle.getInt("width");
        }
        if (bundle.containsKey("height")) {
            this.g = bundle.getInt("height");
        }
        if (bundle.containsKey("visibility")) {
            this.h = bundle.getInt("visibility");
        }
        if (bundle.containsKey("className")) {
            this.i = true;
            this.j = bundle.getString("className");
        } else {
            this.i = false;
        }
        if (bundle.containsKey("text")) {
            this.k = true;
            this.l = bundle.getString("text");
        } else {
            this.k = false;
        }
        if (bundle.containsKey("idEntry")) {
            this.m = true;
            this.n = bundle.getString("idEntry");
        } else {
            this.m = false;
        }
        if (bundle.containsKey("leftWrtParent")) {
            this.o = bundle.getInt("leftWrtParent");
        }
        if (bundle.containsKey("topWrtParent")) {
            this.p = bundle.getInt("topWrtParent");
        }
        if (bundle.containsKey("autofillId")) {
            this.q = bundle.getInt("autofillId");
        }
        if (bundle.containsKey("contentDescription")) {
            this.r = true;
            this.s = bundle.getString("contentDescription");
        } else {
            this.r = false;
        }
        if (bundle.containsKey("resourceId")) {
            this.t = bundle.getInt("resourceId");
        }
        if (bundle.containsKey("scrollX")) {
            this.u = bundle.getInt("scrollX");
        }
        if (bundle.containsKey("scrollY")) {
            this.v = bundle.getInt("scrollY");
        }
        if (bundle.containsKey("isAssistBlocked")) {
            this.w = bundle.getBoolean("isAssistBlocked");
        }
        if (bundle.containsKey("isEnabled")) {
            this.x = bundle.getBoolean("isEnabled");
        }
        if (bundle.containsKey("isClickable")) {
            this.y = bundle.getBoolean("isClickable");
        }
        if (bundle.containsKey("isLongClickable")) {
            this.z = bundle.getBoolean("isLongClickable");
        }
        if (bundle.containsKey("isContextClickable")) {
            this.A = bundle.getBoolean("isContextClickable");
        }
        if (bundle.containsKey("isFocusable")) {
            this.B = bundle.getBoolean("isFocusable");
        }
        if (bundle.containsKey("isFocused")) {
            this.C = bundle.getBoolean("isFocused");
        }
        if (bundle.containsKey("isAccessibilityFocused")) {
            this.D = bundle.getBoolean("isAccessibilityFocused");
        }
        if (bundle.containsKey("isCheckable")) {
            this.E = bundle.getBoolean("isCheckable");
        }
        if (bundle.containsKey("isChecked")) {
            this.F = bundle.getBoolean("isChecked");
        }
        if (bundle.containsKey("isSelected")) {
            this.G = bundle.getBoolean("isSelected");
        }
        if (bundle.containsKey("isActivated")) {
            this.H = bundle.getBoolean("isActivated");
        }
        if (bundle.containsKey("isOpaque")) {
            this.I = bundle.getBoolean("isOpaque");
        }
        if (bundle.containsKey("hint")) {
            this.J = true;
            this.K = bundle.getString("hint");
        } else {
            this.J = false;
        }
        if (bundle.containsKey("textSelectionStart")) {
            this.L = bundle.getInt("textSelectionStart");
        }
        if (bundle.containsKey("textSelectionEnd")) {
            this.M = bundle.getInt("textSelectionEnd");
        }
        if (bundle.containsKey("textColor")) {
            this.N = bundle.getInt("textColor");
        }
        if (bundle.containsKey("textBackgroundColor")) {
            this.O = bundle.getInt("textBackgroundColor");
        }
        if (bundle.containsKey("textSize")) {
            this.P = bundle.getFloat("textSize");
        }
        if (bundle.containsKey("textStyle")) {
            this.Q = bundle.getInt("textStyle");
        }
        if (bundle.containsKey("textLineCharOffsets")) {
            this.R = true;
            this.S = bundle.getIntegerArrayList("textLineCharOffsets");
        } else {
            this.R = false;
        }
        if (bundle.containsKey("textLineBaseLines")) {
            this.T = true;
            this.U = bundle.getIntegerArrayList("textLineBaseLines");
        } else {
            this.T = false;
        }
        if (bundle.containsKey("inputType")) {
            this.V = bundle.getInt("inputType");
        }
        if (bundle.containsKey("minTextEms")) {
            this.W = bundle.getInt("minTextEms");
        }
        if (bundle.containsKey("maxTextEms")) {
            this.X = bundle.getInt("maxTextEms");
        }
        if (bundle.containsKey("maxTextLength")) {
            this.Y = bundle.getInt("maxTextLength");
        }
        if (bundle.containsKey("textIdEntry")) {
            this.Z = true;
            this.aa = bundle.getString("textIdEntry");
        } else {
            this.Z = false;
        }
        if (bundle.containsKey("autofillType")) {
            this.ab = bundle.getInt("autofillType");
        }
        if (bundle.containsKey("autofillHints")) {
            this.ac = true;
            this.ad = bundle.getStringArrayList("autofillHints");
        } else {
            this.ac = false;
        }
        if (bundle.containsKey("autofillValue")) {
            this.ae = true;
            this.af = bundle.getString("autofillValue");
        } else {
            this.ae = false;
        }
        if (bundle.containsKey("autofillOptions")) {
            this.ag = true;
            this.ah = bundle.getStringArrayList("autofillOptions");
        } else {
            this.ag = false;
        }
        if (bundle.containsKey("localeList")) {
            this.ai = true;
            this.aj = bundle.getString("localeList");
        } else {
            this.ai = false;
        }
        if (!bundle.containsKey("autofillIdStr")) {
            this.ak = false;
            return;
        }
        this.ak = true;
        this.al = bundle.getString("autofillIdStr");
    }
}
