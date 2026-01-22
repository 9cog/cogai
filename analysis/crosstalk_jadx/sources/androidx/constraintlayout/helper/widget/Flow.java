package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.k;
import androidx.constraintlayout.widget.l;
import p0.e;
import p0.g;
/* loaded from: classes.dex */
public class Flow extends l {

    /* renamed from: o  reason: collision with root package name */
    private g f2658o;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.l, androidx.constraintlayout.widget.c
    public void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f2658o = new g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f2858a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.f2865b1) {
                    this.f2658o.S1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f2872c1) {
                    this.f2658o.Y0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2942m1) {
                    this.f2658o.d1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2949n1) {
                    this.f2658o.a1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2879d1) {
                    this.f2658o.b1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2886e1) {
                    this.f2658o.e1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2893f1) {
                    this.f2658o.c1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f2900g1) {
                    this.f2658o.Z0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.L1) {
                    this.f2658o.X1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.B1) {
                    this.f2658o.M1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.K1) {
                    this.f2658o.W1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f3005v1) {
                    this.f2658o.G1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.D1) {
                    this.f2658o.O1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f3019x1) {
                    this.f2658o.I1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.F1) {
                    this.f2658o.Q1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f3033z1) {
                    this.f2658o.K1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f2998u1) {
                    this.f2658o.F1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.C1) {
                    this.f2658o.N1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f3012w1) {
                    this.f2658o.H1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.E1) {
                    this.f2658o.P1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.I1) {
                    this.f2658o.U1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f3026y1) {
                    this.f2658o.J1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == k.H1) {
                    this.f2658o.T1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == k.A1) {
                    this.f2658o.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.J1) {
                    this.f2658o.V1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.G1) {
                    this.f2658o.R1(obtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f2746h = this.f2658o;
        m();
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(e eVar, boolean z9) {
        this.f2658o.K0(z9);
    }

    @Override // androidx.constraintlayout.widget.l
    public void n(p0.l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        lVar.S0(mode, size, mode2, size2);
        setMeasuredDimension(lVar.N0(), lVar.M0());
    }

    @Override // androidx.constraintlayout.widget.c, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i10, int i11) {
        n(this.f2658o, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f2658o.F1(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f2658o.G1(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f2658o.H1(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f2658o.I1(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f2658o.J1(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f2658o.K1(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f2658o.L1(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f2658o.M1(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f2658o.R1(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f2658o.S1(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f2658o.Y0(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f2658o.Z0(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f2658o.b1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f2658o.c1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f2658o.e1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f2658o.T1(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f2658o.U1(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f2658o.V1(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f2658o.W1(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f2658o.X1(i10);
        requestLayout();
    }
}
