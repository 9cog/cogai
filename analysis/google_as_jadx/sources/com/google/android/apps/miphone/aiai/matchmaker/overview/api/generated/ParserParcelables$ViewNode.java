package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ParserParcelables$ViewNode implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frj(0);
    public List autofillHints;
    public int autofillId;
    public String autofillIdStr;
    public List autofillOptions;
    public int autofillType;
    public String autofillValue;
    public List children;
    public String className;
    public String contentDescription;
    public int height;
    public String hint;
    public int id;
    public String idEntry;
    public int inputType;
    public boolean isAccessibilityFocused;
    public boolean isActivated;
    public boolean isAssistBlocked;
    public boolean isCheckable;
    public boolean isChecked;
    public boolean isClickable;
    public boolean isContextClickable;
    public boolean isEnabled;
    public boolean isFocusable;
    public boolean isFocused;
    public boolean isLongClickable;
    public boolean isOpaque;
    public boolean isSelected;
    public int left;
    public int leftWrtParent;
    public String localeList;
    public int maxTextEms;
    public int maxTextLength;
    public int minTextEms;
    public int resourceId;
    public int scrollX;
    public int scrollY;
    public String text;
    public int textBackgroundColor;
    public int textColor;
    public String textIdEntry;
    public List textLineBaseLines;
    public List textLineCharOffsets;
    public int textSelectionEnd;
    public int textSelectionStart;
    public float textSize;
    public int textStyle;
    public int top;
    public int topWrtParent;
    public int visibility;
    public int width;

    private ParserParcelables$ViewNode() {
    }

    public static ParserParcelables$ViewNode create() {
        return new ParserParcelables$ViewNode();
    }

    private void readFromParcel(Parcel parcel) {
        ParserParcelables$ViewNode parserParcelables$ViewNode;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Integer valueOf;
        Integer valueOf2;
        String readString;
        String readString2;
        this.id = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.children = null;
        } else {
            int readInt = parcel.readInt();
            ParserParcelables$ViewNode[] parserParcelables$ViewNodeArr = new ParserParcelables$ViewNode[readInt];
            for (int i = 0; i < readInt; i++) {
                if (parcel.readByte() == 0) {
                    parserParcelables$ViewNode = null;
                } else {
                    parserParcelables$ViewNode = (ParserParcelables$ViewNode) CREATOR.createFromParcel(parcel);
                }
                parserParcelables$ViewNodeArr[i] = parserParcelables$ViewNode;
            }
            this.children = Arrays.asList(parserParcelables$ViewNodeArr);
        }
        this.left = parcel.readInt();
        this.top = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.visibility = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.className = null;
        } else {
            this.className = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.text = null;
        } else {
            this.text = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.idEntry = null;
        } else {
            this.idEntry = parcel.readString();
        }
        this.leftWrtParent = parcel.readInt();
        this.topWrtParent = parcel.readInt();
        this.autofillId = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.contentDescription = null;
        } else {
            this.contentDescription = parcel.readString();
        }
        this.resourceId = parcel.readInt();
        this.scrollX = parcel.readInt();
        this.scrollY = parcel.readInt();
        boolean z13 = true;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isAssistBlocked = z;
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isEnabled = z2;
        if (parcel.readByte() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isClickable = z3;
        if (parcel.readByte() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isLongClickable = z4;
        if (parcel.readByte() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isContextClickable = z5;
        if (parcel.readByte() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isFocusable = z6;
        if (parcel.readByte() == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isFocused = z7;
        if (parcel.readByte() == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isAccessibilityFocused = z8;
        if (parcel.readByte() == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isCheckable = z9;
        if (parcel.readByte() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isChecked = z10;
        if (parcel.readByte() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isSelected = z11;
        if (parcel.readByte() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.isActivated = z12;
        if (parcel.readByte() != 1) {
            z13 = false;
        }
        this.isOpaque = z13;
        if (parcel.readByte() == 0) {
            this.hint = null;
        } else {
            this.hint = parcel.readString();
        }
        this.textSelectionStart = parcel.readInt();
        this.textSelectionEnd = parcel.readInt();
        this.textColor = parcel.readInt();
        this.textBackgroundColor = parcel.readInt();
        this.textSize = parcel.readFloat();
        this.textStyle = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.textLineCharOffsets = null;
        } else {
            int readInt2 = parcel.readInt();
            Integer[] numArr = new Integer[readInt2];
            for (int i2 = 0; i2 < readInt2; i2++) {
                if (parcel.readByte() == 0) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(parcel.readInt());
                }
                numArr[i2] = valueOf;
            }
            this.textLineCharOffsets = Arrays.asList(numArr);
        }
        if (parcel.readByte() == 0) {
            this.textLineBaseLines = null;
        } else {
            int readInt3 = parcel.readInt();
            Integer[] numArr2 = new Integer[readInt3];
            for (int i3 = 0; i3 < readInt3; i3++) {
                if (parcel.readByte() == 0) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Integer.valueOf(parcel.readInt());
                }
                numArr2[i3] = valueOf2;
            }
            this.textLineBaseLines = Arrays.asList(numArr2);
        }
        this.inputType = parcel.readInt();
        this.minTextEms = parcel.readInt();
        this.maxTextEms = parcel.readInt();
        this.maxTextLength = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.textIdEntry = null;
        } else {
            this.textIdEntry = parcel.readString();
        }
        this.autofillType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.autofillHints = null;
        } else {
            int readInt4 = parcel.readInt();
            String[] strArr = new String[readInt4];
            for (int i4 = 0; i4 < readInt4; i4++) {
                if (parcel.readByte() == 0) {
                    readString = null;
                } else {
                    readString = parcel.readString();
                }
                strArr[i4] = readString;
            }
            this.autofillHints = Arrays.asList(strArr);
        }
        if (parcel.readByte() == 0) {
            this.autofillValue = null;
        } else {
            this.autofillValue = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.autofillOptions = null;
        } else {
            int readInt5 = parcel.readInt();
            String[] strArr2 = new String[readInt5];
            for (int i5 = 0; i5 < readInt5; i5++) {
                if (parcel.readByte() == 0) {
                    readString2 = null;
                } else {
                    readString2 = parcel.readString();
                }
                strArr2[i5] = readString2;
            }
            this.autofillOptions = Arrays.asList(strArr2);
        }
        if (parcel.readByte() == 0) {
            this.localeList = null;
        } else {
            this.localeList = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.autofillIdStr = null;
        } else {
            this.autofillIdStr = parcel.readString();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        if (this.children == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.children.size());
            for (ParserParcelables$ViewNode parserParcelables$ViewNode : this.children) {
                if (parserParcelables$ViewNode == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parserParcelables$ViewNode.writeToParcel(parcel, i);
                }
            }
        }
        parcel.writeInt(this.left);
        parcel.writeInt(this.top);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.visibility);
        if (this.className == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.className);
        }
        if (this.text == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.text);
        }
        if (this.idEntry == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.idEntry);
        }
        parcel.writeInt(this.leftWrtParent);
        parcel.writeInt(this.topWrtParent);
        parcel.writeInt(this.autofillId);
        if (this.contentDescription == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.contentDescription);
        }
        parcel.writeInt(this.resourceId);
        parcel.writeInt(this.scrollX);
        parcel.writeInt(this.scrollY);
        if (this.isAssistBlocked) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isEnabled) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isClickable) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isLongClickable) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isContextClickable) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isFocusable) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isFocused) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isAccessibilityFocused) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isCheckable) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isChecked) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isSelected) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isActivated) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isOpaque) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.hint == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.hint);
        }
        parcel.writeInt(this.textSelectionStart);
        parcel.writeInt(this.textSelectionEnd);
        parcel.writeInt(this.textColor);
        parcel.writeInt(this.textBackgroundColor);
        parcel.writeFloat(this.textSize);
        parcel.writeInt(this.textStyle);
        if (this.textLineCharOffsets == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.textLineCharOffsets.size());
            for (Integer num : this.textLineCharOffsets) {
                if (num == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(num.intValue());
                }
            }
        }
        if (this.textLineBaseLines == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.textLineBaseLines.size());
            for (Integer num2 : this.textLineBaseLines) {
                if (num2 == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(num2.intValue());
                }
            }
        }
        parcel.writeInt(this.inputType);
        parcel.writeInt(this.minTextEms);
        parcel.writeInt(this.maxTextEms);
        parcel.writeInt(this.maxTextLength);
        if (this.textIdEntry == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.textIdEntry);
        }
        parcel.writeInt(this.autofillType);
        if (this.autofillHints == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.autofillHints.size());
            for (String str : this.autofillHints) {
                if (str == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeString(str);
                }
            }
        }
        if (this.autofillValue == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.autofillValue);
        }
        if (this.autofillOptions == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.autofillOptions.size());
            for (String str2 : this.autofillOptions) {
                if (str2 == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeString(str2);
                }
            }
        }
        if (this.localeList == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.localeList);
        }
        if (this.autofillIdStr == null) {
            parcel.writeByte((byte) 0);
            return;
        }
        parcel.writeByte((byte) 1);
        parcel.writeString(this.autofillIdStr);
    }

    public ParserParcelables$ViewNode(Parcel parcel) {
        readFromParcel(parcel);
    }
}
