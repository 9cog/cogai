.class final Lkdj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lkdl;

.field private final b:I


# direct methods
.method public constructor <init>(Lkdl;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkdj;->a:Lkdl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lkdj;->b:I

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


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "NoneOfTheAbove"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object p1, p0, Lkdj;->a:Lkdl;

    .line 15
    .line 16
    iget v0, p0, Lkdj;->b:I

    .line 17
    .line 18
    iget-object v3, p1, Lkdl;->a:[Z

    .line 19
    .line 20
    aput-boolean p2, v3, v0

    .line 21
    .line 22
    if-eqz p2, :cond_5

    .line 23
    .line 24
    invoke-virtual {p1}, Lkdl;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget-object p2, p0, Lkdj;->a:Lkdl;

    .line 29
    .line 30
    iget-object p2, p2, Lkdl;->a:[Z

    .line 31
    .line 32
    array-length p2, p2

    .line 33
    add-int/lit8 p2, p2, 0x1

    .line 34
    .line 35
    if-eq p1, p2, :cond_0

    .line 36
    .line 37
    const-string p1, "SurveyMultipleSelectView"

    .line 38
    .line 39
    const-string p2, "Number of children (checkboxes) contained in the answers container was not equal to the number of possible responses including \"None of the Above\". Note this is not expected to happen in prod."

    .line 40
    .line 41
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    :cond_0
    move p1, v2

    .line 45
    :goto_0
    iget-object p2, p0, Lkdj;->a:Lkdl;

    .line 46
    .line 47
    invoke-virtual {p2}, Lkdl;->getChildCount()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-ge p1, p2, :cond_5

    .line 52
    .line 53
    iget-object p2, p0, Lkdj;->a:Lkdl;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lkdl;->getChildAt(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const v0, 0x7f0a0329

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Landroid/widget/CheckBox;

    .line 67
    .line 68
    invoke-virtual {p2}, Landroid/widget/CheckBox;->getTag()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {p2, v2}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 79
    .line 80
    .line 81
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->getTag()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const-string v0, "OtherPleaseSpecify"

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    iget-object p1, p0, Lkdj;->a:Lkdl;

    .line 97
    .line 98
    iget v0, p0, Lkdj;->b:I

    .line 99
    .line 100
    iget-object p1, p1, Lkdl;->a:[Z

    .line 101
    .line 102
    aput-boolean p2, p1, v0

    .line 103
    .line 104
    if-eqz p2, :cond_5

    .line 105
    .line 106
    :goto_1
    iget-object p1, p0, Lkdj;->a:Lkdl;

    .line 107
    .line 108
    invoke-virtual {p1}, Lkdl;->getChildCount()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-ge v2, p1, :cond_5

    .line 113
    .line 114
    iget-object p1, p0, Lkdj;->a:Lkdl;

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Lkdl;->getChildAt(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const p2, 0x7f0a032d

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroid/widget/EditText;

    .line 128
    .line 129
    if-eqz p1, :cond_3

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/widget/EditText;->requestFocus()Z

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_4
    iget-object p1, p0, Lkdj;->a:Lkdl;

    .line 139
    .line 140
    iget v0, p0, Lkdj;->b:I

    .line 141
    .line 142
    iget-object v3, p1, Lkdl;->a:[Z

    .line 143
    .line 144
    aput-boolean p2, v3, v0

    .line 145
    .line 146
    if-eqz p2, :cond_5

    .line 147
    .line 148
    invoke-virtual {p1, v1}, Lkdl;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Landroid/widget/CheckBox;

    .line 153
    .line 154
    if-eqz p1, :cond_5

    .line 155
    .line 156
    invoke-virtual {p1, v2}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 157
    .line 158
    .line 159
    :cond_5
    :goto_2
    iget-object p0, p0, Lkdj;->a:Lkdl;

    .line 160
    .line 161
    iget-object p1, p0, Lkdl;->c:Lkdk;

    .line 162
    .line 163
    new-instance p2, Licq;

    .line 164
    .line 165
    iget-object v0, p0, Lkdl;->b:Ljava/lang/String;

    .line 166
    .line 167
    iget-object p0, p0, Lkdl;->a:[Z

    .line 168
    .line 169
    invoke-direct {p2, v0, p0}, Licq;-><init>(Ljava/lang/String;[Z)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p1, p2}, Lkdk;->a(Licq;)V

    .line 173
    .line 174
    .line 175
    return-void
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
