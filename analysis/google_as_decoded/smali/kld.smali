.class public final Lkld;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lwd;


# instance fields
.field final synthetic a:Lklf;

.field final synthetic b:Lkiq;


# direct methods
.method public constructor <init>(Lkiq;Lklf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkld;->b:Lkiq;

    .line 2
    .line 3
    iput-object p2, p0, Lkld;->a:Lklf;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Landroid/view/View;Lxn;)Lxn;
    .locals 10

    .line 1
    new-instance v0, Lklf;

    .line 2
    .line 3
    iget-object v1, p0, Lkld;->a:Lklf;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lklf;-><init>(Lklf;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x7

    .line 9
    invoke-virtual {p2, v1}, Lxn;->f(I)Lum;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, v1, Lum;->c:I

    .line 14
    .line 15
    const/16 v3, 0x20

    .line 16
    .line 17
    invoke-virtual {p2, v3}, Lxn;->f(I)Lum;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object p0, p0, Lkld;->b:Lkiq;

    .line 22
    .line 23
    iget-object v4, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 24
    .line 25
    iput v2, v4, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    .line 26
    .line 27
    invoke-static {p1}, Lkjt;->o(Landroid/view/View;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    iget-object v7, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 44
    .line 45
    iget-boolean v8, v7, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    .line 46
    .line 47
    if-eqz v8, :cond_0

    .line 48
    .line 49
    invoke-virtual {p2}, Lxn;->a()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iput v4, v7, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->l:I

    .line 54
    .line 55
    iget v4, v0, Lklf;->d:I

    .line 56
    .line 57
    iget-object v7, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 58
    .line 59
    iget v7, v7, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->l:I

    .line 60
    .line 61
    add-int/2addr v4, v7

    .line 62
    :cond_0
    iget-object v7, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 63
    .line 64
    iget-boolean v8, v7, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->g:Z

    .line 65
    .line 66
    if-eqz v8, :cond_2

    .line 67
    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    iget v5, v0, Lklf;->c:I

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget v5, v0, Lklf;->a:I

    .line 74
    .line 75
    :goto_0
    iget v8, v1, Lum;->b:I

    .line 76
    .line 77
    add-int/2addr v5, v8

    .line 78
    :cond_2
    iget-boolean v7, v7, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->h:Z

    .line 79
    .line 80
    if-eqz v7, :cond_4

    .line 81
    .line 82
    if-eqz v2, :cond_3

    .line 83
    .line 84
    iget v0, v0, Lklf;->a:I

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    iget v0, v0, Lklf;->c:I

    .line 88
    .line 89
    :goto_1
    iget v2, v1, Lum;->d:I

    .line 90
    .line 91
    add-int v6, v0, v2

    .line 92
    .line 93
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 98
    .line 99
    iget-object v2, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 100
    .line 101
    iget-boolean v2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->i:Z

    .line 102
    .line 103
    const/4 v7, 0x1

    .line 104
    const/4 v8, 0x0

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 108
    .line 109
    iget v9, v1, Lum;->b:I

    .line 110
    .line 111
    if-eq v2, v9, :cond_5

    .line 112
    .line 113
    iput v9, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 114
    .line 115
    move v8, v7

    .line 116
    :cond_5
    iget-object v2, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 117
    .line 118
    iget-boolean v2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->j:Z

    .line 119
    .line 120
    if-eqz v2, :cond_6

    .line 121
    .line 122
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 123
    .line 124
    iget v9, v1, Lum;->d:I

    .line 125
    .line 126
    if-eq v2, v9, :cond_6

    .line 127
    .line 128
    iput v9, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    move v7, v8

    .line 132
    :goto_2
    iget-object v2, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 133
    .line 134
    iget-boolean v2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->k:Z

    .line 135
    .line 136
    if-eqz v2, :cond_7

    .line 137
    .line 138
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 139
    .line 140
    iget v1, v1, Lum;->c:I

    .line 141
    .line 142
    if-eq v2, v1, :cond_7

    .line 143
    .line 144
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_7
    if-eqz v7, :cond_8

    .line 148
    .line 149
    :goto_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    .line 151
    .line 152
    :cond_8
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    invoke-virtual {p1, v5, v0, v6, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 157
    .line 158
    .line 159
    iget-boolean p1, p0, Lkiq;->a:Z

    .line 160
    .line 161
    if-eqz p1, :cond_9

    .line 162
    .line 163
    iget-object v0, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 164
    .line 165
    iget v1, v3, Lum;->e:I

    .line 166
    .line 167
    iput v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:I

    .line 168
    .line 169
    :cond_9
    iget-object p0, p0, Lkiq;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 170
    .line 171
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    .line 172
    .line 173
    if-nez v0, :cond_a

    .line 174
    .line 175
    if-eqz p1, :cond_b

    .line 176
    .line 177
    :cond_a
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->ao()V

    .line 178
    .line 179
    .line 180
    :cond_b
    return-object p2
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
