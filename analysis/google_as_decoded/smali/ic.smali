.class public final Lic;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:I

.field public b:Landroid/graphics/Typeface;

.field public c:Z

.field private final d:Landroid/widget/TextView;

.field private e:Lmb;

.field private f:Lmb;

.field private g:Lmb;

.field private h:Lmb;

.field private i:Lmb;

.field private j:Lmb;

.field private final k:Lih;

.field private l:I

.field private m:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lic;->a:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lic;->l:I

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lic;->m:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p1, p0, Lic;->d:Landroid/widget/TextView;

    .line 14
    .line 15
    new-instance v0, Lih;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lih;-><init>(Landroid/widget/TextView;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lic;->k:Lih;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method

.method public static b(Landroid/widget/TextView;Landroid/graphics/Typeface;I)V
    .locals 2

    .line 1
    sget-object v0, Lib;->a:Lpz;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/TextView;->getFontVariationSettings()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p0, v1}, Lib;->a(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    invoke-static {p0, v0}, Lib;->a(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method private static f(Landroid/content/Context;Lhd;I)Lmb;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lhd;->a(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance p1, Lmb;

    .line 8
    .line 9
    invoke-direct {p1}, Lmb;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Lmb;->d:Z

    .line 14
    .line 15
    iput-object p0, p1, Lmb;->a:Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method private final g(Landroid/graphics/drawable/Drawable;Lmb;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lic;->d:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/widget/TextView;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1, p2, p0}, Lln;->g(Landroid/graphics/drawable/Drawable;Lmb;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method private final h(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lic;->b:Landroid/graphics/Typeface;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget p1, p0, Lic;->l:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lic;->d:Landroid/widget/TextView;

    .line 11
    .line 12
    iget v1, p0, Lic;->a:I

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lic;->d:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lic;->d:Landroid/widget/TextView;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_0
    iget-object p1, p0, Lic;->m:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p0, p0, Lic;->d:Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-static {p0, p1}, Lib;->a(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final i(Landroid/content/Context;Liru;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    sget-object v2, Led;->a:[I

    .line 6
    .line 7
    iget v2, v0, Lic;->a:I

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-virtual {v1, v3, v2}, Liru;->f(II)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iput v2, v0, Lic;->a:I

    .line 15
    .line 16
    const/16 v2, 0xb

    .line 17
    .line 18
    const/4 v4, -0x1

    .line 19
    invoke-virtual {v1, v2, v4}, Liru;->f(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, v0, Lic;->l:I

    .line 24
    .line 25
    if-eq v2, v4, :cond_0

    .line 26
    .line 27
    iget v2, v0, Lic;->a:I

    .line 28
    .line 29
    and-int/2addr v2, v3

    .line 30
    iput v2, v0, Lic;->a:I

    .line 31
    .line 32
    :cond_0
    const/16 v2, 0xd

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Liru;->q(I)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Liru;->n(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iput-object v2, v0, Lic;->m:Ljava/lang/String;

    .line 45
    .line 46
    :cond_1
    const/16 v2, 0xa

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Liru;->q(I)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    const/16 v6, 0xc

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x1

    .line 56
    if-nez v5, :cond_9

    .line 57
    .line 58
    invoke-virtual {v1, v6}, Liru;->q(I)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    invoke-virtual {v1, v8}, Liru;->q(I)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_6

    .line 70
    .line 71
    iput-boolean v7, v0, Lic;->c:Z

    .line 72
    .line 73
    invoke-virtual {v1, v8, v8}, Liru;->f(II)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eq v1, v8, :cond_5

    .line 78
    .line 79
    if-eq v1, v3, :cond_4

    .line 80
    .line 81
    const/4 v2, 0x3

    .line 82
    if-eq v1, v2, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    sget-object v1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    sget-object v1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    sget-object v1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 92
    .line 93
    :goto_0
    iput-object v1, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 94
    .line 95
    :goto_1
    return v8

    .line 96
    :cond_6
    iget v1, v0, Lic;->l:I

    .line 97
    .line 98
    if-eq v1, v4, :cond_8

    .line 99
    .line 100
    iget-object v2, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 101
    .line 102
    if-eqz v2, :cond_8

    .line 103
    .line 104
    iget v4, v0, Lic;->a:I

    .line 105
    .line 106
    and-int/2addr v3, v4

    .line 107
    if-eqz v3, :cond_7

    .line 108
    .line 109
    move v7, v8

    .line 110
    :cond_7
    invoke-static {v2, v1, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    iput-object v1, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 115
    .line 116
    return v8

    .line 117
    :cond_8
    return v7

    .line 118
    :cond_9
    :goto_2
    const/4 v5, 0x0

    .line 119
    iput-object v5, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 120
    .line 121
    invoke-virtual {v1, v6}, Liru;->q(I)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-eq v8, v9, :cond_a

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_a
    move v2, v6

    .line 129
    :goto_3
    iget v6, v0, Lic;->l:I

    .line 130
    .line 131
    iget v9, v0, Lic;->a:I

    .line 132
    .line 133
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->isRestricted()Z

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-nez v10, :cond_12

    .line 138
    .line 139
    iget-object v10, v0, Lic;->d:Landroid/widget/TextView;

    .line 140
    .line 141
    new-instance v11, Ljava/lang/ref/WeakReference;

    .line 142
    .line 143
    invoke-direct {v11, v10}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    new-instance v10, Lhz;

    .line 147
    .line 148
    invoke-direct {v10, v0, v6, v9, v11}, Lhz;-><init>(Lic;IILjava/lang/ref/WeakReference;)V

    .line 149
    .line 150
    .line 151
    :try_start_0
    iget v15, v0, Lic;->a:I

    .line 152
    .line 153
    iget-object v6, v1, Liru;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v6, Landroid/content/res/TypedArray;

    .line 156
    .line 157
    invoke-virtual {v6, v2, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    if-nez v13, :cond_b

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_b
    iget-object v6, v1, Liru;->b:Ljava/lang/Object;

    .line 165
    .line 166
    if-nez v6, :cond_c

    .line 167
    .line 168
    new-instance v6, Landroid/util/TypedValue;

    .line 169
    .line 170
    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    .line 171
    .line 172
    .line 173
    iput-object v6, v1, Liru;->b:Ljava/lang/Object;

    .line 174
    .line 175
    :cond_c
    iget-object v6, v1, Liru;->c:Ljava/lang/Object;

    .line 176
    .line 177
    iget-object v9, v1, Liru;->b:Ljava/lang/Object;

    .line 178
    .line 179
    sget-object v11, Luj;->a:Ljava/lang/ThreadLocal;

    .line 180
    .line 181
    move-object v11, v6

    .line 182
    check-cast v11, Landroid/content/Context;

    .line 183
    .line 184
    invoke-virtual {v11}, Landroid/content/Context;->isRestricted()Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v11, :cond_d

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_d
    move-object v14, v9

    .line 192
    check-cast v14, Landroid/util/TypedValue;

    .line 193
    .line 194
    move-object v12, v6

    .line 195
    check-cast v12, Landroid/content/Context;

    .line 196
    .line 197
    const/16 v17, 0x1

    .line 198
    .line 199
    const/16 v18, 0x0

    .line 200
    .line 201
    move-object/from16 v16, v10

    .line 202
    .line 203
    invoke-static/range {v12 .. v18}, Luj;->a(Landroid/content/Context;ILandroid/util/TypedValue;ILui;ZZ)Landroid/graphics/Typeface;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    :goto_4
    if-eqz v5, :cond_10

    .line 208
    .line 209
    iget v6, v0, Lic;->l:I

    .line 210
    .line 211
    if-eq v6, v4, :cond_f

    .line 212
    .line 213
    invoke-static {v5, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    iget v6, v0, Lic;->l:I

    .line 218
    .line 219
    iget v9, v0, Lic;->a:I

    .line 220
    .line 221
    and-int/2addr v9, v3

    .line 222
    if-eqz v9, :cond_e

    .line 223
    .line 224
    move v9, v8

    .line 225
    goto :goto_5

    .line 226
    :cond_e
    move v9, v7

    .line 227
    :goto_5
    invoke-static {v5, v6, v9}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    iput-object v5, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 232
    .line 233
    goto :goto_6

    .line 234
    :cond_f
    iput-object v5, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 235
    .line 236
    :cond_10
    :goto_6
    iget-object v5, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 237
    .line 238
    if-nez v5, :cond_11

    .line 239
    .line 240
    move v5, v8

    .line 241
    goto :goto_7

    .line 242
    :cond_11
    move v5, v7

    .line 243
    :goto_7
    iput-boolean v5, v0, Lic;->c:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 244
    .line 245
    :catch_0
    :cond_12
    iget-object v5, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 246
    .line 247
    if-nez v5, :cond_15

    .line 248
    .line 249
    invoke-virtual {v1, v2}, Liru;->n(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    if-eqz v1, :cond_15

    .line 254
    .line 255
    iget v2, v0, Lic;->l:I

    .line 256
    .line 257
    if-eq v2, v4, :cond_14

    .line 258
    .line 259
    invoke-static {v1, v7}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    iget v2, v0, Lic;->l:I

    .line 264
    .line 265
    iget v4, v0, Lic;->a:I

    .line 266
    .line 267
    and-int/2addr v3, v4

    .line 268
    if-eqz v3, :cond_13

    .line 269
    .line 270
    move v7, v8

    .line 271
    :cond_13
    invoke-static {v1, v2, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    iput-object v1, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 276
    .line 277
    goto :goto_8

    .line 278
    :cond_14
    iget v2, v0, Lic;->a:I

    .line 279
    .line 280
    invoke-static {v1, v2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    iput-object v1, v0, Lic;->b:Landroid/graphics/Typeface;

    .line 285
    .line 286
    :cond_15
    :goto_8
    return v8
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lic;->e:Lmb;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lic;->f:Lmb;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lic;->g:Lmb;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lic;->h:Lmb;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lic;->d:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v3, v0, v2

    .line 26
    .line 27
    iget-object v4, p0, Lic;->e:Lmb;

    .line 28
    .line 29
    invoke-direct {p0, v3, v4}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    aget-object v3, v0, v3

    .line 34
    .line 35
    iget-object v4, p0, Lic;->f:Lmb;

    .line 36
    .line 37
    invoke-direct {p0, v3, v4}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 38
    .line 39
    .line 40
    aget-object v3, v0, v1

    .line 41
    .line 42
    iget-object v4, p0, Lic;->g:Lmb;

    .line 43
    .line 44
    invoke-direct {p0, v3, v4}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    aget-object v0, v0, v3

    .line 49
    .line 50
    iget-object v3, p0, Lic;->h:Lmb;

    .line 51
    .line 52
    invoke-direct {p0, v0, v3}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lic;->i:Lmb;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Lic;->j:Lmb;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    iget-object v0, p0, Lic;->d:Landroid/widget/TextView;

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    aget-object v2, v0, v2

    .line 72
    .line 73
    iget-object v3, p0, Lic;->i:Lmb;

    .line 74
    .line 75
    invoke-direct {p0, v2, v3}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 76
    .line 77
    .line 78
    aget-object v0, v0, v1

    .line 79
    .line 80
    iget-object v1, p0, Lic;->j:Lmb;

    .line 81
    .line 82
    invoke-direct {p0, v0, v1}, Lic;->g(Landroid/graphics/drawable/Drawable;Lmb;)V

    .line 83
    .line 84
    .line 85
    return-void
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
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

.method public final c(Landroid/util/AttributeSet;I)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move/from16 v9, p2

    .line 6
    .line 7
    iget-object v1, v0, Lic;->d:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v10

    .line 13
    invoke-static {}, Lhd;->d()Lhd;

    .line 14
    .line 15
    .line 16
    move-result-object v11

    .line 17
    sget-object v1, Led;->h:[I

    .line 18
    .line 19
    const/4 v12, 0x0

    .line 20
    invoke-static {v10, v8, v1, v9, v12}, Liru;->t(Landroid/content/Context;Landroid/util/AttributeSet;[III)Liru;

    .line 21
    .line 22
    .line 23
    move-result-object v13

    .line 24
    iget-object v1, v13, Liru;->a:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v2, v0, Lic;->d:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sget-object v4, Led;->h:[I

    .line 33
    .line 34
    sget v5, Lwt;->a:I

    .line 35
    .line 36
    move-object v5, v1

    .line 37
    check-cast v5, Landroid/content/res/TypedArray;

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    move-object v1, v2

    .line 41
    move-object v2, v3

    .line 42
    move-object v3, v4

    .line 43
    move-object/from16 v4, p1

    .line 44
    .line 45
    move/from16 v6, p2

    .line 46
    .line 47
    invoke-static/range {v1 .. v7}, Lwr;->b(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 48
    .line 49
    .line 50
    const/4 v14, -0x1

    .line 51
    invoke-virtual {v13, v12, v14}, Liru;->i(II)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v15, 0x3

    .line 56
    invoke-virtual {v13, v15}, Liru;->q(I)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    invoke-virtual {v13, v15, v12}, Liru;->i(II)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iput-object v2, v0, Lic;->e:Lmb;

    .line 71
    .line 72
    :cond_0
    const/4 v7, 0x1

    .line 73
    invoke-virtual {v13, v7}, Liru;->q(I)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_1

    .line 78
    .line 79
    invoke-virtual {v13, v7, v12}, Liru;->i(II)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iput-object v2, v0, Lic;->f:Lmb;

    .line 88
    .line 89
    :cond_1
    const/4 v6, 0x4

    .line 90
    invoke-virtual {v13, v6}, Liru;->q(I)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_2

    .line 95
    .line 96
    invoke-virtual {v13, v6, v12}, Liru;->i(II)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    iput-object v2, v0, Lic;->g:Lmb;

    .line 105
    .line 106
    :cond_2
    const/4 v5, 0x2

    .line 107
    invoke-virtual {v13, v5}, Liru;->q(I)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_3

    .line 112
    .line 113
    invoke-virtual {v13, v5, v12}, Liru;->i(II)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iput-object v2, v0, Lic;->h:Lmb;

    .line 122
    .line 123
    :cond_3
    const/4 v4, 0x5

    .line 124
    invoke-virtual {v13, v4}, Liru;->q(I)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-virtual {v13, v4, v12}, Liru;->i(II)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iput-object v2, v0, Lic;->i:Lmb;

    .line 139
    .line 140
    :cond_4
    const/4 v3, 0x6

    .line 141
    invoke-virtual {v13, v3}, Liru;->q(I)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_5

    .line 146
    .line 147
    invoke-virtual {v13, v3, v12}, Liru;->i(II)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-static {v10, v11, v2}, Lic;->f(Landroid/content/Context;Lhd;I)Lmb;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iput-object v2, v0, Lic;->j:Lmb;

    .line 156
    .line 157
    :cond_5
    invoke-virtual {v13}, Liru;->o()V

    .line 158
    .line 159
    .line 160
    iget-object v2, v0, Lic;->d:Landroid/widget/TextView;

    .line 161
    .line 162
    invoke-virtual {v2}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    instance-of v2, v2, Landroid/text/method/PasswordTransformationMethod;

    .line 167
    .line 168
    const/16 v13, 0xe

    .line 169
    .line 170
    const/16 v15, 0xf

    .line 171
    .line 172
    const/4 v7, 0x0

    .line 173
    if-eq v1, v14, :cond_8

    .line 174
    .line 175
    sget-object v3, Led;->w:[I

    .line 176
    .line 177
    invoke-static {v10, v1, v3}, Liru;->r(Landroid/content/Context;I[I)Liru;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    if-nez v2, :cond_6

    .line 182
    .line 183
    invoke-virtual {v1, v13}, Liru;->q(I)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-eqz v3, :cond_6

    .line 188
    .line 189
    invoke-virtual {v1, v13, v12}, Liru;->p(IZ)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    const/16 v16, 0x1

    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_6
    move v3, v12

    .line 197
    move/from16 v16, v3

    .line 198
    .line 199
    :goto_0
    invoke-direct {v0, v10, v1}, Lic;->i(Landroid/content/Context;Liru;)Z

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v15}, Liru;->q(I)Z

    .line 203
    .line 204
    .line 205
    move-result v17

    .line 206
    if-eqz v17, :cond_7

    .line 207
    .line 208
    invoke-virtual {v1, v15}, Liru;->n(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v17

    .line 212
    goto :goto_1

    .line 213
    :cond_7
    move-object/from16 v17, v7

    .line 214
    .line 215
    :goto_1
    invoke-virtual {v1}, Liru;->o()V

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_8
    move-object/from16 v17, v7

    .line 220
    .line 221
    move v3, v12

    .line 222
    move/from16 v16, v3

    .line 223
    .line 224
    :goto_2
    sget-object v1, Led;->w:[I

    .line 225
    .line 226
    invoke-static {v10, v8, v1, v9, v12}, Liru;->t(Landroid/content/Context;Landroid/util/AttributeSet;[III)Liru;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    if-nez v2, :cond_9

    .line 231
    .line 232
    invoke-virtual {v1, v13}, Liru;->q(I)Z

    .line 233
    .line 234
    .line 235
    move-result v18

    .line 236
    if-eqz v18, :cond_9

    .line 237
    .line 238
    invoke-virtual {v1, v13, v12}, Liru;->p(IZ)Z

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    const/16 v16, 0x1

    .line 243
    .line 244
    :cond_9
    invoke-virtual {v1, v15}, Liru;->q(I)Z

    .line 245
    .line 246
    .line 247
    move-result v13

    .line 248
    if-eqz v13, :cond_a

    .line 249
    .line 250
    invoke-virtual {v1, v15}, Liru;->n(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v17

    .line 254
    :cond_a
    invoke-virtual {v1, v12}, Liru;->q(I)Z

    .line 255
    .line 256
    .line 257
    move-result v13

    .line 258
    const/4 v15, 0x0

    .line 259
    if-eqz v13, :cond_b

    .line 260
    .line 261
    invoke-virtual {v1, v12, v14}, Liru;->e(II)I

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    if-nez v13, :cond_b

    .line 266
    .line 267
    iget-object v13, v0, Lic;->d:Landroid/widget/TextView;

    .line 268
    .line 269
    invoke-virtual {v13, v12, v15}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 270
    .line 271
    .line 272
    :cond_b
    invoke-direct {v0, v10, v1}, Lic;->i(Landroid/content/Context;Liru;)Z

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Liru;->o()V

    .line 276
    .line 277
    .line 278
    if-nez v2, :cond_c

    .line 279
    .line 280
    if-eqz v16, :cond_c

    .line 281
    .line 282
    invoke-virtual {v0, v3}, Lic;->e(Z)V

    .line 283
    .line 284
    .line 285
    :cond_c
    invoke-direct {v0, v12}, Lic;->h(Z)V

    .line 286
    .line 287
    .line 288
    if-eqz v17, :cond_d

    .line 289
    .line 290
    iget-object v1, v0, Lic;->d:Landroid/widget/TextView;

    .line 291
    .line 292
    invoke-static/range {v17 .. v17}, Landroid/os/LocaleList;->forLanguageTags(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextLocales(Landroid/os/LocaleList;)V

    .line 297
    .line 298
    .line 299
    :cond_d
    iget-object v13, v0, Lic;->k:Lih;

    .line 300
    .line 301
    iget-object v1, v13, Lih;->h:Landroid/content/Context;

    .line 302
    .line 303
    sget-object v2, Led;->i:[I

    .line 304
    .line 305
    invoke-virtual {v1, v8, v2, v9, v12}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    iget-object v1, v13, Lih;->g:Landroid/widget/TextView;

    .line 310
    .line 311
    invoke-virtual {v1}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    sget-object v16, Led;->i:[I

    .line 316
    .line 317
    const/16 v17, 0x0

    .line 318
    .line 319
    move-object/from16 v19, v3

    .line 320
    .line 321
    move-object/from16 v3, v16

    .line 322
    .line 323
    move v15, v4

    .line 324
    move-object/from16 v4, p1

    .line 325
    .line 326
    move v14, v5

    .line 327
    move-object/from16 v5, v19

    .line 328
    .line 329
    move v14, v6

    .line 330
    move/from16 v6, p2

    .line 331
    .line 332
    const/4 v9, 0x1

    .line 333
    move/from16 v7, v17

    .line 334
    .line 335
    invoke-static/range {v1 .. v7}, Lwr;->b(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 336
    .line 337
    .line 338
    move-object/from16 v1, v19

    .line 339
    .line 340
    invoke-virtual {v1, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    if-eqz v2, :cond_e

    .line 345
    .line 346
    invoke-virtual {v1, v15, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    iput v2, v13, Lih;->a:I

    .line 351
    .line 352
    :cond_e
    invoke-virtual {v1, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    const/high16 v3, -0x40800000    # -1.0f

    .line 357
    .line 358
    if-eqz v2, :cond_f

    .line 359
    .line 360
    invoke-virtual {v1, v14, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    goto :goto_3

    .line 365
    :cond_f
    move v2, v3

    .line 366
    :goto_3
    const/4 v4, 0x2

    .line 367
    invoke-virtual {v1, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    if-eqz v5, :cond_10

    .line 372
    .line 373
    invoke-virtual {v1, v4, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 374
    .line 375
    .line 376
    move-result v5

    .line 377
    goto :goto_4

    .line 378
    :cond_10
    move v5, v3

    .line 379
    :goto_4
    invoke-virtual {v1, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 380
    .line 381
    .line 382
    move-result v4

    .line 383
    if-eqz v4, :cond_11

    .line 384
    .line 385
    invoke-virtual {v1, v9, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 386
    .line 387
    .line 388
    move-result v4

    .line 389
    goto :goto_5

    .line 390
    :cond_11
    move v4, v3

    .line 391
    :goto_5
    const/4 v6, 0x3

    .line 392
    invoke-virtual {v1, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 393
    .line 394
    .line 395
    move-result v7

    .line 396
    if-eqz v7, :cond_15

    .line 397
    .line 398
    invoke-virtual {v1, v6, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 399
    .line 400
    .line 401
    move-result v7

    .line 402
    if-lez v7, :cond_15

    .line 403
    .line 404
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->length()I

    .line 413
    .line 414
    .line 415
    move-result v7

    .line 416
    new-array v14, v7, [I

    .line 417
    .line 418
    if-lez v7, :cond_14

    .line 419
    .line 420
    move v15, v12

    .line 421
    :goto_6
    if-ge v15, v7, :cond_12

    .line 422
    .line 423
    const/4 v3, -0x1

    .line 424
    invoke-virtual {v6, v15, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 425
    .line 426
    .line 427
    move-result v19

    .line 428
    aput v19, v14, v15

    .line 429
    .line 430
    add-int/lit8 v15, v15, 0x1

    .line 431
    .line 432
    const/high16 v3, -0x40800000    # -1.0f

    .line 433
    .line 434
    goto :goto_6

    .line 435
    :cond_12
    invoke-static {v14}, Lih;->b([I)[I

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    iput-object v3, v13, Lih;->e:[I

    .line 440
    .line 441
    iget-object v3, v13, Lih;->e:[I

    .line 442
    .line 443
    array-length v7, v3

    .line 444
    if-lez v7, :cond_13

    .line 445
    .line 446
    move v14, v9

    .line 447
    goto :goto_7

    .line 448
    :cond_13
    move v14, v12

    .line 449
    :goto_7
    iput-boolean v14, v13, Lih;->f:Z

    .line 450
    .line 451
    if-eqz v14, :cond_14

    .line 452
    .line 453
    iput v9, v13, Lih;->a:I

    .line 454
    .line 455
    aget v14, v3, v12

    .line 456
    .line 457
    int-to-float v14, v14

    .line 458
    iput v14, v13, Lih;->c:F

    .line 459
    .line 460
    const/4 v14, -0x1

    .line 461
    add-int/2addr v7, v14

    .line 462
    aget v3, v3, v7

    .line 463
    .line 464
    int-to-float v3, v3

    .line 465
    iput v3, v13, Lih;->d:F

    .line 466
    .line 467
    const/high16 v3, -0x40800000    # -1.0f

    .line 468
    .line 469
    iput v3, v13, Lih;->b:F

    .line 470
    .line 471
    :cond_14
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 472
    .line 473
    .line 474
    :cond_15
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v13}, Lih;->a()Z

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    if-eqz v1, :cond_1f

    .line 482
    .line 483
    iget v1, v13, Lih;->a:I

    .line 484
    .line 485
    if-ne v1, v9, :cond_20

    .line 486
    .line 487
    iget-boolean v1, v13, Lih;->f:Z

    .line 488
    .line 489
    if-nez v1, :cond_1c

    .line 490
    .line 491
    iget-object v1, v13, Lih;->h:Landroid/content/Context;

    .line 492
    .line 493
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    const/high16 v3, -0x40800000    # -1.0f

    .line 502
    .line 503
    cmpl-float v6, v5, v3

    .line 504
    .line 505
    if-nez v6, :cond_16

    .line 506
    .line 507
    const/high16 v5, 0x41400000    # 12.0f

    .line 508
    .line 509
    const/4 v6, 0x2

    .line 510
    invoke-static {v6, v5, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 511
    .line 512
    .line 513
    move-result v5

    .line 514
    goto :goto_8

    .line 515
    :cond_16
    const/4 v6, 0x2

    .line 516
    :goto_8
    cmpl-float v7, v4, v3

    .line 517
    .line 518
    if-nez v7, :cond_17

    .line 519
    .line 520
    const/high16 v4, 0x42e00000    # 112.0f

    .line 521
    .line 522
    invoke-static {v6, v4, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    :cond_17
    cmpl-float v1, v2, v3

    .line 527
    .line 528
    if-nez v1, :cond_18

    .line 529
    .line 530
    const/high16 v2, 0x3f800000    # 1.0f

    .line 531
    .line 532
    :cond_18
    const/4 v1, 0x0

    .line 533
    cmpg-float v3, v5, v1

    .line 534
    .line 535
    const-string v6, "px) is less or equal to (0px)"

    .line 536
    .line 537
    if-lez v3, :cond_1b

    .line 538
    .line 539
    cmpg-float v3, v4, v5

    .line 540
    .line 541
    if-lez v3, :cond_1a

    .line 542
    .line 543
    cmpg-float v1, v2, v1

    .line 544
    .line 545
    if-lez v1, :cond_19

    .line 546
    .line 547
    iput v9, v13, Lih;->a:I

    .line 548
    .line 549
    iput v5, v13, Lih;->c:F

    .line 550
    .line 551
    iput v4, v13, Lih;->d:F

    .line 552
    .line 553
    iput v2, v13, Lih;->b:F

    .line 554
    .line 555
    iput-boolean v12, v13, Lih;->f:Z

    .line 556
    .line 557
    move v1, v12

    .line 558
    goto :goto_9

    .line 559
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 560
    .line 561
    new-instance v1, Ljava/lang/StringBuilder;

    .line 562
    .line 563
    const-string v3, "The auto-size step granularity ("

    .line 564
    .line 565
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v1

    .line 578
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    throw v0

    .line 582
    :cond_1a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 583
    .line 584
    new-instance v1, Ljava/lang/StringBuilder;

    .line 585
    .line 586
    const-string v2, "Maximum auto-size text size ("

    .line 587
    .line 588
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    const-string v2, "px) is less or equal to minimum auto-size text size ("

    .line 595
    .line 596
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    const-string v2, "px)"

    .line 603
    .line 604
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v1

    .line 611
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v0

    .line 615
    :cond_1b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 616
    .line 617
    new-instance v1, Ljava/lang/StringBuilder;

    .line 618
    .line 619
    const-string v2, "Minimum auto-size text size ("

    .line 620
    .line 621
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v1

    .line 634
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    throw v0

    .line 638
    :cond_1c
    :goto_9
    invoke-virtual {v13}, Lih;->a()Z

    .line 639
    .line 640
    .line 641
    move-result v2

    .line 642
    if-eqz v2, :cond_20

    .line 643
    .line 644
    if-eqz v1, :cond_1d

    .line 645
    .line 646
    iget-object v1, v13, Lih;->e:[I

    .line 647
    .line 648
    array-length v1, v1

    .line 649
    if-nez v1, :cond_20

    .line 650
    .line 651
    :cond_1d
    iget v1, v13, Lih;->d:F

    .line 652
    .line 653
    iget v2, v13, Lih;->c:F

    .line 654
    .line 655
    sub-float/2addr v1, v2

    .line 656
    iget v2, v13, Lih;->b:F

    .line 657
    .line 658
    div-float/2addr v1, v2

    .line 659
    float-to-double v1, v1

    .line 660
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 661
    .line 662
    .line 663
    move-result-wide v1

    .line 664
    double-to-int v1, v1

    .line 665
    add-int/2addr v1, v9

    .line 666
    new-array v2, v1, [I

    .line 667
    .line 668
    move v3, v12

    .line 669
    :goto_a
    if-ge v3, v1, :cond_1e

    .line 670
    .line 671
    iget v4, v13, Lih;->c:F

    .line 672
    .line 673
    iget v5, v13, Lih;->b:F

    .line 674
    .line 675
    int-to-float v6, v3

    .line 676
    mul-float/2addr v6, v5

    .line 677
    add-float/2addr v4, v6

    .line 678
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 679
    .line 680
    .line 681
    move-result v4

    .line 682
    aput v4, v2, v3

    .line 683
    .line 684
    add-int/lit8 v3, v3, 0x1

    .line 685
    .line 686
    goto :goto_a

    .line 687
    :cond_1e
    invoke-static {v2}, Lih;->b([I)[I

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    iput-object v1, v13, Lih;->e:[I

    .line 692
    .line 693
    goto :goto_b

    .line 694
    :cond_1f
    iput v12, v13, Lih;->a:I

    .line 695
    .line 696
    :cond_20
    :goto_b
    iget-object v1, v0, Lic;->k:Lih;

    .line 697
    .line 698
    iget v2, v1, Lih;->a:I

    .line 699
    .line 700
    if-eqz v2, :cond_22

    .line 701
    .line 702
    iget-object v1, v1, Lih;->e:[I

    .line 703
    .line 704
    array-length v2, v1

    .line 705
    if-lez v2, :cond_22

    .line 706
    .line 707
    iget-object v2, v0, Lic;->d:Landroid/widget/TextView;

    .line 708
    .line 709
    sget-object v3, Lib;->a:Lpz;

    .line 710
    .line 711
    invoke-virtual {v2}, Landroid/widget/TextView;->getAutoSizeStepGranularity()I

    .line 712
    .line 713
    .line 714
    move-result v2

    .line 715
    int-to-float v2, v2

    .line 716
    const/high16 v3, -0x40800000    # -1.0f

    .line 717
    .line 718
    cmpl-float v2, v2, v3

    .line 719
    .line 720
    if-eqz v2, :cond_21

    .line 721
    .line 722
    iget-object v1, v0, Lic;->d:Landroid/widget/TextView;

    .line 723
    .line 724
    iget-object v2, v0, Lic;->k:Lih;

    .line 725
    .line 726
    iget v2, v2, Lih;->c:F

    .line 727
    .line 728
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 729
    .line 730
    .line 731
    move-result v2

    .line 732
    iget-object v3, v0, Lic;->k:Lih;

    .line 733
    .line 734
    iget v3, v3, Lih;->d:F

    .line 735
    .line 736
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 737
    .line 738
    .line 739
    move-result v3

    .line 740
    iget-object v4, v0, Lic;->k:Lih;

    .line 741
    .line 742
    iget v4, v4, Lih;->b:F

    .line 743
    .line 744
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 745
    .line 746
    .line 747
    move-result v4

    .line 748
    invoke-virtual {v1, v2, v3, v4, v12}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithConfiguration(IIII)V

    .line 749
    .line 750
    .line 751
    goto :goto_c

    .line 752
    :cond_21
    iget-object v2, v0, Lic;->d:Landroid/widget/TextView;

    .line 753
    .line 754
    invoke-virtual {v2, v1, v12}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithPresetSizes([II)V

    .line 755
    .line 756
    .line 757
    :cond_22
    :goto_c
    sget-object v1, Led;->i:[I

    .line 758
    .line 759
    invoke-static {v10, v8, v1}, Liru;->s(Landroid/content/Context;Landroid/util/AttributeSet;[I)Liru;

    .line 760
    .line 761
    .line 762
    move-result-object v1

    .line 763
    const/16 v2, 0x8

    .line 764
    .line 765
    const/4 v3, -0x1

    .line 766
    invoke-virtual {v1, v2, v3}, Liru;->i(II)I

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    if-eq v2, v3, :cond_23

    .line 771
    .line 772
    invoke-virtual {v11, v10, v2}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 773
    .line 774
    .line 775
    move-result-object v7

    .line 776
    goto :goto_d

    .line 777
    :cond_23
    const/4 v7, 0x0

    .line 778
    :goto_d
    const/16 v2, 0xd

    .line 779
    .line 780
    invoke-virtual {v1, v2, v3}, Liru;->i(II)I

    .line 781
    .line 782
    .line 783
    move-result v2

    .line 784
    if-eq v2, v3, :cond_24

    .line 785
    .line 786
    invoke-virtual {v11, v10, v2}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 787
    .line 788
    .line 789
    move-result-object v2

    .line 790
    goto :goto_e

    .line 791
    :cond_24
    const/4 v2, 0x0

    .line 792
    :goto_e
    const/16 v4, 0x9

    .line 793
    .line 794
    invoke-virtual {v1, v4, v3}, Liru;->i(II)I

    .line 795
    .line 796
    .line 797
    move-result v4

    .line 798
    if-eq v4, v3, :cond_25

    .line 799
    .line 800
    invoke-virtual {v11, v10, v4}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 801
    .line 802
    .line 803
    move-result-object v4

    .line 804
    goto :goto_f

    .line 805
    :cond_25
    const/4 v4, 0x0

    .line 806
    :goto_f
    const/4 v5, 0x6

    .line 807
    invoke-virtual {v1, v5, v3}, Liru;->i(II)I

    .line 808
    .line 809
    .line 810
    move-result v5

    .line 811
    if-eq v5, v3, :cond_26

    .line 812
    .line 813
    invoke-virtual {v11, v10, v5}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    goto :goto_10

    .line 818
    :cond_26
    const/4 v5, 0x0

    .line 819
    :goto_10
    const/16 v6, 0xa

    .line 820
    .line 821
    invoke-virtual {v1, v6, v3}, Liru;->i(II)I

    .line 822
    .line 823
    .line 824
    move-result v6

    .line 825
    if-eq v6, v3, :cond_27

    .line 826
    .line 827
    invoke-virtual {v11, v10, v6}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 828
    .line 829
    .line 830
    move-result-object v6

    .line 831
    goto :goto_11

    .line 832
    :cond_27
    const/4 v6, 0x0

    .line 833
    :goto_11
    const/4 v8, 0x7

    .line 834
    invoke-virtual {v1, v8, v3}, Liru;->i(II)I

    .line 835
    .line 836
    .line 837
    move-result v8

    .line 838
    if-eq v8, v3, :cond_28

    .line 839
    .line 840
    invoke-virtual {v11, v10, v8}, Lhd;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    goto :goto_12

    .line 845
    :cond_28
    const/4 v3, 0x0

    .line 846
    :goto_12
    if-nez v6, :cond_33

    .line 847
    .line 848
    if-eqz v3, :cond_29

    .line 849
    .line 850
    if-eqz v5, :cond_34

    .line 851
    .line 852
    goto :goto_14

    .line 853
    :cond_29
    if-nez v7, :cond_2a

    .line 854
    .line 855
    if-nez v2, :cond_2a

    .line 856
    .line 857
    if-nez v4, :cond_2a

    .line 858
    .line 859
    if-eqz v5, :cond_39

    .line 860
    .line 861
    :cond_2a
    iget-object v3, v0, Lic;->d:Landroid/widget/TextView;

    .line 862
    .line 863
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 864
    .line 865
    .line 866
    move-result-object v3

    .line 867
    aget-object v6, v3, v12

    .line 868
    .line 869
    if-nez v6, :cond_30

    .line 870
    .line 871
    const/4 v8, 0x2

    .line 872
    aget-object v10, v3, v8

    .line 873
    .line 874
    if-eqz v10, :cond_2b

    .line 875
    .line 876
    goto :goto_13

    .line 877
    :cond_2b
    iget-object v3, v0, Lic;->d:Landroid/widget/TextView;

    .line 878
    .line 879
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 880
    .line 881
    .line 882
    move-result-object v6

    .line 883
    if-nez v7, :cond_2c

    .line 884
    .line 885
    aget-object v7, v6, v12

    .line 886
    .line 887
    :cond_2c
    if-nez v2, :cond_2d

    .line 888
    .line 889
    aget-object v2, v6, v9

    .line 890
    .line 891
    :cond_2d
    if-nez v4, :cond_2e

    .line 892
    .line 893
    const/4 v8, 0x2

    .line 894
    aget-object v4, v6, v8

    .line 895
    .line 896
    :cond_2e
    if-nez v5, :cond_2f

    .line 897
    .line 898
    const/4 v8, 0x3

    .line 899
    aget-object v5, v6, v8

    .line 900
    .line 901
    :cond_2f
    invoke-virtual {v3, v7, v2, v4, v5}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 902
    .line 903
    .line 904
    goto :goto_16

    .line 905
    :cond_30
    :goto_13
    const/4 v8, 0x3

    .line 906
    if-nez v2, :cond_31

    .line 907
    .line 908
    aget-object v2, v3, v9

    .line 909
    .line 910
    :cond_31
    if-nez v5, :cond_32

    .line 911
    .line 912
    aget-object v5, v3, v8

    .line 913
    .line 914
    :cond_32
    iget-object v4, v0, Lic;->d:Landroid/widget/TextView;

    .line 915
    .line 916
    const/4 v7, 0x2

    .line 917
    aget-object v3, v3, v7

    .line 918
    .line 919
    invoke-virtual {v4, v6, v2, v3, v5}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 920
    .line 921
    .line 922
    goto :goto_16

    .line 923
    :cond_33
    if-eqz v5, :cond_34

    .line 924
    .line 925
    :goto_14
    move v7, v12

    .line 926
    goto :goto_15

    .line 927
    :cond_34
    move v7, v9

    .line 928
    :goto_15
    iget-object v4, v0, Lic;->d:Landroid/widget/TextView;

    .line 929
    .line 930
    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 931
    .line 932
    .line 933
    move-result-object v4

    .line 934
    if-nez v6, :cond_35

    .line 935
    .line 936
    aget-object v6, v4, v12

    .line 937
    .line 938
    :cond_35
    if-nez v2, :cond_36

    .line 939
    .line 940
    aget-object v2, v4, v9

    .line 941
    .line 942
    :cond_36
    if-nez v3, :cond_37

    .line 943
    .line 944
    const/4 v8, 0x2

    .line 945
    aget-object v3, v4, v8

    .line 946
    .line 947
    :cond_37
    iget-object v8, v0, Lic;->d:Landroid/widget/TextView;

    .line 948
    .line 949
    if-ne v9, v7, :cond_38

    .line 950
    .line 951
    const/4 v7, 0x3

    .line 952
    aget-object v5, v4, v7

    .line 953
    .line 954
    :cond_38
    invoke-virtual {v8, v6, v2, v3, v5}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 955
    .line 956
    .line 957
    :cond_39
    :goto_16
    const/16 v2, 0xb

    .line 958
    .line 959
    invoke-virtual {v1, v2}, Liru;->q(I)Z

    .line 960
    .line 961
    .line 962
    move-result v3

    .line 963
    if-eqz v3, :cond_3a

    .line 964
    .line 965
    invoke-virtual {v1, v2}, Liru;->j(I)Landroid/content/res/ColorStateList;

    .line 966
    .line 967
    .line 968
    move-result-object v2

    .line 969
    iget-object v3, v0, Lic;->d:Landroid/widget/TextView;

    .line 970
    .line 971
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V

    .line 972
    .line 973
    .line 974
    :cond_3a
    const/16 v2, 0xc

    .line 975
    .line 976
    invoke-virtual {v1, v2}, Liru;->q(I)Z

    .line 977
    .line 978
    .line 979
    move-result v3

    .line 980
    if-eqz v3, :cond_3b

    .line 981
    .line 982
    const/4 v3, -0x1

    .line 983
    invoke-virtual {v1, v2, v3}, Liru;->f(II)I

    .line 984
    .line 985
    .line 986
    move-result v2

    .line 987
    sget-object v4, Lja;->a:Landroid/graphics/Rect;

    .line 988
    .line 989
    const/4 v4, 0x0

    .line 990
    invoke-static {v2, v4}, La;->f(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 991
    .line 992
    .line 993
    move-result-object v2

    .line 994
    iget-object v4, v0, Lic;->d:Landroid/widget/TextView;

    .line 995
    .line 996
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 997
    .line 998
    .line 999
    goto :goto_17

    .line 1000
    :cond_3b
    const/4 v3, -0x1

    .line 1001
    :goto_17
    const/16 v2, 0xf

    .line 1002
    .line 1003
    invoke-virtual {v1, v2, v3}, Liru;->e(II)I

    .line 1004
    .line 1005
    .line 1006
    move-result v4

    .line 1007
    const/16 v2, 0x12

    .line 1008
    .line 1009
    invoke-virtual {v1, v2, v3}, Liru;->e(II)I

    .line 1010
    .line 1011
    .line 1012
    move-result v2

    .line 1013
    const/16 v3, 0x13

    .line 1014
    .line 1015
    invoke-virtual {v1, v3}, Liru;->q(I)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v5

    .line 1019
    if-eqz v5, :cond_3d

    .line 1020
    .line 1021
    iget-object v5, v1, Liru;->a:Ljava/lang/Object;

    .line 1022
    .line 1023
    check-cast v5, Landroid/content/res/TypedArray;

    .line 1024
    .line 1025
    invoke-virtual {v5, v3}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v5

    .line 1029
    if-eqz v5, :cond_3c

    .line 1030
    .line 1031
    iget v6, v5, Landroid/util/TypedValue;->type:I

    .line 1032
    .line 1033
    const/4 v7, 0x5

    .line 1034
    if-ne v6, v7, :cond_3c

    .line 1035
    .line 1036
    iget v3, v5, Landroid/util/TypedValue;->data:I

    .line 1037
    .line 1038
    const/16 v6, 0xf

    .line 1039
    .line 1040
    and-int/2addr v3, v6

    .line 1041
    iget v5, v5, Landroid/util/TypedValue;->data:I

    .line 1042
    .line 1043
    invoke-static {v5}, Landroid/util/TypedValue;->complexToFloat(I)F

    .line 1044
    .line 1045
    .line 1046
    move-result v5

    .line 1047
    move v6, v3

    .line 1048
    move v3, v5

    .line 1049
    const/4 v5, -0x1

    .line 1050
    goto :goto_18

    .line 1051
    :cond_3c
    const/4 v5, -0x1

    .line 1052
    invoke-virtual {v1, v3, v5}, Liru;->e(II)I

    .line 1053
    .line 1054
    .line 1055
    move-result v3

    .line 1056
    int-to-float v3, v3

    .line 1057
    move v6, v5

    .line 1058
    goto :goto_18

    .line 1059
    :cond_3d
    const/4 v5, -0x1

    .line 1060
    move v6, v5

    .line 1061
    const/high16 v3, -0x40800000    # -1.0f

    .line 1062
    .line 1063
    :goto_18
    invoke-virtual {v1}, Liru;->o()V

    .line 1064
    .line 1065
    .line 1066
    if-eq v4, v5, :cond_3e

    .line 1067
    .line 1068
    iget-object v1, v0, Lic;->d:Landroid/widget/TextView;

    .line 1069
    .line 1070
    invoke-static {v4}, Lwl;->r(I)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setFirstBaselineToTopHeight(I)V

    .line 1074
    .line 1075
    .line 1076
    :cond_3e
    if-eq v2, v5, :cond_40

    .line 1077
    .line 1078
    iget-object v1, v0, Lic;->d:Landroid/widget/TextView;

    .line 1079
    .line 1080
    invoke-static {v2}, Lwl;->r(I)V

    .line 1081
    .line 1082
    .line 1083
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v4

    .line 1087
    invoke-virtual {v4}, Landroid/text/TextPaint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v4

    .line 1091
    invoke-virtual {v1}, Landroid/widget/TextView;->getIncludeFontPadding()Z

    .line 1092
    .line 1093
    .line 1094
    move-result v5

    .line 1095
    if-eqz v5, :cond_3f

    .line 1096
    .line 1097
    iget v4, v4, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 1098
    .line 1099
    goto :goto_19

    .line 1100
    :cond_3f
    iget v4, v4, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 1101
    .line 1102
    :goto_19
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 1103
    .line 1104
    .line 1105
    move-result v5

    .line 1106
    if-le v2, v5, :cond_40

    .line 1107
    .line 1108
    sub-int/2addr v2, v4

    .line 1109
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaddingLeft()I

    .line 1110
    .line 1111
    .line 1112
    move-result v4

    .line 1113
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaddingTop()I

    .line 1114
    .line 1115
    .line 1116
    move-result v5

    .line 1117
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaddingRight()I

    .line 1118
    .line 1119
    .line 1120
    move-result v7

    .line 1121
    invoke-virtual {v1, v4, v5, v7, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1122
    .line 1123
    .line 1124
    :cond_40
    const/high16 v1, -0x40800000    # -1.0f

    .line 1125
    .line 1126
    cmpl-float v1, v3, v1

    .line 1127
    .line 1128
    if-eqz v1, :cond_42

    .line 1129
    .line 1130
    const/4 v1, -0x1

    .line 1131
    if-ne v6, v1, :cond_41

    .line 1132
    .line 1133
    iget-object v0, v0, Lic;->d:Landroid/widget/TextView;

    .line 1134
    .line 1135
    float-to-int v1, v3

    .line 1136
    invoke-static {v0, v1}, Lwr;->c(Landroid/widget/TextView;I)V

    .line 1137
    .line 1138
    .line 1139
    return-void

    .line 1140
    :cond_41
    iget-object v0, v0, Lic;->d:Landroid/widget/TextView;

    .line 1141
    .line 1142
    invoke-virtual {v0, v6, v3}, Landroid/widget/TextView;->setLineHeight(IF)V

    .line 1143
    .line 1144
    .line 1145
    :cond_42
    return-void
.end method

.method final d(Landroid/content/Context;I)V
    .locals 3

    .line 1
    sget-object v0, Led;->w:[I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Liru;->r(Landroid/content/Context;I[I)Liru;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/16 v0, 0xe

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Liru;->q(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, v0, v2}, Liru;->p(IZ)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, Lic;->e(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p2, v2}, Liru;->q(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    invoke-virtual {p2, v2, v0}, Liru;->e(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lic;->d:Landroid/widget/TextView;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {v0, v2, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-direct {p0, p1, p2}, Lic;->i(Landroid/content/Context;Liru;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p2}, Liru;->o()V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, p1}, Lic;->h(Z)V

    .line 50
    .line 51
    .line 52
    return-void
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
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

.method final e(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lic;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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
