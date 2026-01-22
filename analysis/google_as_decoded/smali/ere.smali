.class public final Lere;
.super Lbrb;
.source "PG"


# static fields
.field public static final synthetic b:I


# instance fields
.field private final c:Landroid/app/assist/AssistStructure$ViewNode;

.field private final d:J

.field private e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/assist/AssistStructure$ViewNode;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lbrb;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 5
    .line 6
    iput-wide p2, p0, Lere;->d:J

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method private static T(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    :cond_0
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getAutofillValue()Landroid/view/autofill/AutofillValue;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getAutofillType()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {v0, p0}, Ldph;->n(Landroid/view/autofill/AutofillValue;I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final B()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getClassName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final C()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getHint()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final D()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lere;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, -0x1

    .line 18
    if-eq v1, v2, :cond_3

    .line 19
    .line 20
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdPackage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdType()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdEntry()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v1, 0x7b

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getId()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const/16 v1, 0x7d

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    :goto_0
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdPackage()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v1}, Lere;->T(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const/16 v1, 0x2f

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 96
    .line 97
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdType()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {v1}, Lere;->T(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const/16 v1, 0x3a

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget-object v1, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 114
    .line 115
    invoke-virtual {v1}, Landroid/app/assist/AssistStructure$ViewNode;->getIdEntry()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1}, Lere;->T(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    :cond_3
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iput-object v0, p0, Lere;->e:Ljava/lang/String;

    .line 131
    .line 132
    return-object v0
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final E()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextIdEntry()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final F()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isAccessibilityFocused()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final G()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isActivated()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final H()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isAssistBlocked()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final I()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isCheckable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final J()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final K()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isClickable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isContextClickable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final M()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isFocusable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final O()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isFocused()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final P()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isLongClickable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final Q()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isOpaque()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final R()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->isSelected()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final S()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final a()F
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextSize()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getAutofillType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getInputType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getLeft()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final f()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getMaxTextEms()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getMaxTextLength()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getMinTextEms()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final i()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getScrollX()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final j()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getScrollY()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final k()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextBackgroundColor()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final l()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextColor()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final m()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextSelectionEnd()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final n()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextSelectionStart()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final o()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextStyle()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final p()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTop()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final q()I
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final r()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lere;->d:J

    .line 2
    .line 3
    return-wide v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final s()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getExtras()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final t()Landroid/os/LocaleList;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getLocaleList()Landroid/os/LocaleList;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final u()Llgq;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getAutofillHints()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget p0, Llgq;->d:I

    .line 10
    .line 11
    sget-object p0, Llmc;->a:Llgq;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p0}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    return-object p0
.end method

.method public final v()Llgq;
    .locals 1

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getAutofillOptions()[Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    array-length v0, p0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p0}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v0, Lerd;

    .line 18
    .line 19
    invoke-direct {v0}, Lerd;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget v0, Llgq;->d:I

    .line 27
    .line 28
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 29
    .line 30
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Llgq;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    :goto_0
    sget p0, Llgq;->d:I

    .line 38
    .line 39
    sget-object p0, Llmc;->a:Llgq;

    .line 40
    .line 41
    return-object p0
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final w()Llgq;
    .locals 1

    .line 1
    sget v0, Lus;->a:I

    .line 2
    .line 3
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getReceiveContentMimeTypes()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget p0, Llgq;->d:I

    .line 12
    .line 13
    sget-object p0, Llmc;->a:Llgq;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-static {p0}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final x()Llxo;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextLineBaselines()[I

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Llxo;->a:Llxo;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0}, Llxo;->b([I)Llxo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    return-object p0
    .line 17
    .line 18
.end method

.method public final y()Llxo;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getTextLineCharOffsets()[I

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Llxo;->a:Llxo;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0}, Llxo;->b([I)Llxo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    return-object p0
    .line 17
    .line 18
.end method

.method public final z()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lere;->c:Landroid/app/assist/AssistStructure$ViewNode;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/assist/AssistStructure$ViewNode;->getContentDescription()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
