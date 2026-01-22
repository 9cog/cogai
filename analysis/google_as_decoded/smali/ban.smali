.class public final Lban;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbau;
.implements Lbbc;
.implements Lbas;


# instance fields
.field private final a:Landroid/graphics/Path;

.field private final b:Ljava/lang/String;

.field private final c:Lazw;

.field private final d:Lbbh;

.field private final e:Lbbh;

.field private final f:Lbcv;

.field private g:Z

.field private final h:Lbdx;


# direct methods
.method public constructor <init>(Lazw;Lbdl;Lbcv;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lban;->a:Landroid/graphics/Path;

    .line 10
    .line 11
    new-instance v0, Lbdx;

    .line 12
    .line 13
    invoke-direct {v0}, Lbdx;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lban;->h:Lbdx;

    .line 17
    .line 18
    iget-object v0, p3, Lbcv;->a:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lban;->b:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p1, p0, Lban;->c:Lazw;

    .line 23
    .line 24
    iget-object p1, p3, Lbcv;->c:Lbcn;

    .line 25
    .line 26
    invoke-virtual {p1}, Lbcn;->a()Lbbh;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lban;->d:Lbbh;

    .line 31
    .line 32
    iget-object v0, p3, Lbcv;->b:Lbct;

    .line 33
    .line 34
    invoke-interface {v0}, Lbct;->a()Lbbh;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lban;->e:Lbbh;

    .line 39
    .line 40
    iput-object p3, p0, Lban;->f:Lbcv;

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Lbdl;->i(Lbbh;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, v0}, Lbdl;->i(Lbbh;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0}, Lbbh;->h(Lbbc;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p0}, Lbbh;->h(Lbbc;)V

    .line 52
    .line 53
    .line 54
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;Lbga;)V
    .locals 1

    .line 1
    sget-object v0, Lbaa;->k:Landroid/graphics/PointF;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lban;->d:Lbbh;

    .line 6
    .line 7
    :goto_0
    iput-object p2, p0, Lbbh;->d:Lbga;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lbaa;->n:Landroid/graphics/PointF;

    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lban;->e:Lbbh;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    return-void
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

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lban;->g:Z

    .line 3
    .line 4
    iget-object p0, p0, Lban;->c:Lazw;

    .line 5
    .line 6
    invoke-virtual {p0}, Lazw;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final e(Lbce;ILjava/util/List;Lbce;)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4, p0}, Lbfs;->d(Lbce;ILjava/util/List;Lbce;Lbas;)V

    .line 2
    .line 3
    .line 4
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final f(Ljava/util/List;Ljava/util/List;)V
    .locals 3

    .line 1
    const/4 p2, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p2, v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lbak;

    .line 13
    .line 14
    instance-of v1, v0, Lbbb;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lbbb;

    .line 19
    .line 20
    iget v1, v0, Lbbb;->e:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v1, v2, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lban;->h:Lbdx;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lbdx;->d(Lbbb;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p0}, Lbbb;->a(Lbbc;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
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

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lban;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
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

.method public final i()Landroid/graphics/Path;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lban;->g:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lban;->a:Landroid/graphics/Path;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v1, v0, Lban;->a:Landroid/graphics/Path;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lban;->f:Lbcv;

    .line 16
    .line 17
    iget-boolean v1, v1, Lbcv;->e:Z

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iput-boolean v2, v0, Lban;->g:Z

    .line 23
    .line 24
    iget-object v0, v0, Lban;->a:Landroid/graphics/Path;

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    iget-object v1, v0, Lban;->d:Lbbh;

    .line 28
    .line 29
    invoke-virtual {v1}, Lbbh;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/graphics/PointF;

    .line 34
    .line 35
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 36
    .line 37
    const/high16 v4, 0x40000000    # 2.0f

    .line 38
    .line 39
    div-float/2addr v3, v4

    .line 40
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 41
    .line 42
    div-float/2addr v1, v4

    .line 43
    iget-object v4, v0, Lban;->a:Landroid/graphics/Path;

    .line 44
    .line 45
    invoke-virtual {v4}, Landroid/graphics/Path;->reset()V

    .line 46
    .line 47
    .line 48
    iget-object v4, v0, Lban;->f:Lbcv;

    .line 49
    .line 50
    const v5, 0x3f0d6239    # 0.55228f

    .line 51
    .line 52
    .line 53
    mul-float v6, v1, v5

    .line 54
    .line 55
    neg-float v14, v3

    .line 56
    neg-float v15, v6

    .line 57
    const/4 v7, 0x0

    .line 58
    add-float v16, v6, v7

    .line 59
    .line 60
    mul-float/2addr v5, v3

    .line 61
    neg-float v6, v5

    .line 62
    add-float v17, v5, v7

    .line 63
    .line 64
    iget-boolean v4, v4, Lbcv;->d:Z

    .line 65
    .line 66
    neg-float v5, v1

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    iget-object v4, v0, Lban;->a:Landroid/graphics/Path;

    .line 70
    .line 71
    invoke-virtual {v4, v7, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 72
    .line 73
    .line 74
    iget-object v7, v0, Lban;->a:Landroid/graphics/Path;

    .line 75
    .line 76
    const/4 v13, 0x0

    .line 77
    move v8, v6

    .line 78
    move v9, v5

    .line 79
    move v10, v14

    .line 80
    move v11, v15

    .line 81
    move v12, v14

    .line 82
    invoke-virtual/range {v7 .. v13}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 83
    .line 84
    .line 85
    iget-object v4, v0, Lban;->a:Landroid/graphics/Path;

    .line 86
    .line 87
    const/4 v10, 0x0

    .line 88
    move v13, v5

    .line 89
    move-object v5, v4

    .line 90
    move v4, v6

    .line 91
    move v6, v14

    .line 92
    move/from16 v7, v16

    .line 93
    .line 94
    move v8, v4

    .line 95
    move v9, v1

    .line 96
    move v11, v1

    .line 97
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 98
    .line 99
    .line 100
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    move/from16 v6, v17

    .line 104
    .line 105
    move v7, v1

    .line 106
    move v8, v3

    .line 107
    move/from16 v9, v16

    .line 108
    .line 109
    move v10, v3

    .line 110
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 111
    .line 112
    .line 113
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 114
    .line 115
    const/4 v10, 0x0

    .line 116
    move v6, v3

    .line 117
    move v7, v15

    .line 118
    move/from16 v8, v17

    .line 119
    .line 120
    move v9, v13

    .line 121
    move v11, v13

    .line 122
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    move v13, v5

    .line 127
    move v4, v6

    .line 128
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 129
    .line 130
    invoke-virtual {v5, v7, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 131
    .line 132
    .line 133
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 134
    .line 135
    const/4 v11, 0x0

    .line 136
    move/from16 v6, v17

    .line 137
    .line 138
    move v7, v13

    .line 139
    move v8, v3

    .line 140
    move v9, v15

    .line 141
    move v10, v3

    .line 142
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 143
    .line 144
    .line 145
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 146
    .line 147
    const/4 v10, 0x0

    .line 148
    move v6, v3

    .line 149
    move/from16 v7, v16

    .line 150
    .line 151
    move/from16 v8, v17

    .line 152
    .line 153
    move v9, v1

    .line 154
    move v11, v1

    .line 155
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 156
    .line 157
    .line 158
    iget-object v5, v0, Lban;->a:Landroid/graphics/Path;

    .line 159
    .line 160
    const/4 v11, 0x0

    .line 161
    move v6, v4

    .line 162
    move v7, v1

    .line 163
    move v8, v14

    .line 164
    move/from16 v9, v16

    .line 165
    .line 166
    move v10, v14

    .line 167
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 168
    .line 169
    .line 170
    iget-object v7, v0, Lban;->a:Landroid/graphics/Path;

    .line 171
    .line 172
    const/4 v12, 0x0

    .line 173
    move v9, v15

    .line 174
    move v10, v4

    .line 175
    move v11, v13

    .line 176
    invoke-virtual/range {v7 .. v13}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 177
    .line 178
    .line 179
    :goto_0
    iget-object v1, v0, Lban;->e:Lbbh;

    .line 180
    .line 181
    invoke-virtual {v1}, Lbbh;->e()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Landroid/graphics/PointF;

    .line 186
    .line 187
    iget-object v3, v0, Lban;->a:Landroid/graphics/Path;

    .line 188
    .line 189
    iget v4, v1, Landroid/graphics/PointF;->x:F

    .line 190
    .line 191
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 192
    .line 193
    invoke-virtual {v3, v4, v1}, Landroid/graphics/Path;->offset(FF)V

    .line 194
    .line 195
    .line 196
    iget-object v1, v0, Lban;->a:Landroid/graphics/Path;

    .line 197
    .line 198
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 199
    .line 200
    .line 201
    iget-object v1, v0, Lban;->h:Lbdx;

    .line 202
    .line 203
    iget-object v3, v0, Lban;->a:Landroid/graphics/Path;

    .line 204
    .line 205
    invoke-virtual {v1, v3}, Lbdx;->e(Landroid/graphics/Path;)V

    .line 206
    .line 207
    .line 208
    iput-boolean v2, v0, Lban;->g:Z

    .line 209
    .line 210
    iget-object v0, v0, Lban;->a:Landroid/graphics/Path;

    .line 211
    .line 212
    return-object v0
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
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
.end method
