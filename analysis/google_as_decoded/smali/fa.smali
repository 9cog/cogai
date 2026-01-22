.class public final Lfa;
.super Lfo;
.source "PG"

# interfaces
.implements Landroid/view/View$OnKeyListener;
.implements Landroid/widget/PopupWindow$OnDismissListener;
.implements Lfs;


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:Ljava/util/List;

.field final c:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field d:Landroid/view/View;

.field e:Landroid/view/ViewTreeObserver;

.field f:Z

.field private final h:Landroid/content/Context;

.field private final i:I

.field private final j:I

.field private final k:Z

.field private final l:Ljava/util/List;

.field private final m:Landroid/view/View$OnAttachStateChangeListener;

.field private final n:Lkf;

.field private o:I

.field private p:I

.field private q:Landroid/view/View;

.field private r:I

.field private s:Z

.field private t:Z

.field private u:I

.field private v:I

.field private w:Z

.field private x:Z

.field private y:Lfr;

.field private z:Landroid/widget/PopupWindow$OnDismissListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;IZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lfo;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lfa;->l:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Lew;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lew;-><init>(Lfa;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lfa;->c:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 24
    .line 25
    new-instance v0, Lex;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lex;-><init>(Lfa;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lfa;->m:Landroid/view/View$OnAttachStateChangeListener;

    .line 31
    .line 32
    new-instance v0, Lez;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lez;-><init>(Lfa;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lfa;->n:Lkf;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput v0, p0, Lfa;->o:I

    .line 41
    .line 42
    iput v0, p0, Lfa;->p:I

    .line 43
    .line 44
    iput-object p1, p0, Lfa;->h:Landroid/content/Context;

    .line 45
    .line 46
    iput-object p2, p0, Lfa;->q:Landroid/view/View;

    .line 47
    .line 48
    iput p3, p0, Lfa;->j:I

    .line 49
    .line 50
    iput-boolean p4, p0, Lfa;->k:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lfa;->w:Z

    .line 53
    .line 54
    invoke-direct {p0}, Lfa;->y()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iput p2, p0, Lfa;->r:I

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 69
    .line 70
    div-int/lit8 p2, p2, 0x2

    .line 71
    .line 72
    const p3, 0x7f070017

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput p1, p0, Lfa;->i:I

    .line 84
    .line 85
    new-instance p1, Landroid/os/Handler;

    .line 86
    .line 87
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, Lfa;->a:Landroid/os/Handler;

    .line 91
    .line 92
    return-void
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

.method private final y()I
    .locals 1

    .line 1
    iget-object p0, p0, Lfa;->q:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    return v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final z(Lfg;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lfa;->h:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-boolean v3, v0, Lfa;->k:Z

    .line 12
    .line 13
    new-instance v4, Lfd;

    .line 14
    .line 15
    const v5, 0x7f0d000b

    .line 16
    .line 17
    .line 18
    invoke-direct {v4, v1, v2, v3, v5}, Lfd;-><init>(Lfg;Landroid/view/LayoutInflater;ZI)V

    .line 19
    .line 20
    .line 21
    invoke-virtual/range {p0 .. p0}, Lfa;->u()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v5, 0x1

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    iget-boolean v3, v0, Lfa;->w:Z

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    iput-boolean v5, v4, Lfd;->b:Z

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lfa;->u()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-static/range {p1 .. p1}, Lfo;->w(Lfg;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    iput-boolean v3, v4, Lfd;->b:Z

    .line 46
    .line 47
    :cond_1
    :goto_0
    iget-object v3, v0, Lfa;->h:Landroid/content/Context;

    .line 48
    .line 49
    iget v6, v0, Lfa;->i:I

    .line 50
    .line 51
    invoke-static {v4, v3, v6}, Lfa;->x(Landroid/widget/ListAdapter;Landroid/content/Context;I)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget-object v6, v0, Lfa;->h:Landroid/content/Context;

    .line 56
    .line 57
    iget v7, v0, Lfa;->j:I

    .line 58
    .line 59
    new-instance v8, Lkh;

    .line 60
    .line 61
    invoke-direct {v8, v6, v7}, Lkh;-><init>(Landroid/content/Context;I)V

    .line 62
    .line 63
    .line 64
    iget-object v6, v0, Lfa;->n:Lkf;

    .line 65
    .line 66
    iput-object v6, v8, Lkh;->a:Lkf;

    .line 67
    .line 68
    iput-object v0, v8, Lke;->m:Landroid/widget/AdapterView$OnItemClickListener;

    .line 69
    .line 70
    invoke-virtual {v8, v0}, Lke;->v(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 71
    .line 72
    .line 73
    iget-object v6, v0, Lfa;->q:Landroid/view/View;

    .line 74
    .line 75
    iput-object v6, v8, Lke;->l:Landroid/view/View;

    .line 76
    .line 77
    iget v6, v0, Lfa;->p:I

    .line 78
    .line 79
    iput v6, v8, Lke;->j:I

    .line 80
    .line 81
    invoke-virtual {v8}, Lke;->y()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8}, Lke;->x()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8, v4}, Lke;->e(Landroid/widget/ListAdapter;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, v3}, Lke;->r(I)V

    .line 91
    .line 92
    .line 93
    iget v4, v0, Lfa;->p:I

    .line 94
    .line 95
    iput v4, v8, Lke;->j:I

    .line 96
    .line 97
    iget-object v4, v0, Lfa;->b:Ljava/util/List;

    .line 98
    .line 99
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    const/4 v6, -0x1

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v9, 0x0

    .line 106
    if-lez v4, :cond_b

    .line 107
    .line 108
    iget-object v4, v0, Lfa;->b:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    add-int/2addr v10, v6

    .line 115
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Lhla;

    .line 120
    .line 121
    iget-object v10, v4, Lhla;->b:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v10, Lfg;

    .line 124
    .line 125
    invoke-virtual {v10}, Lfg;->size()I

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    move v12, v9

    .line 130
    :goto_1
    if-ge v12, v11, :cond_3

    .line 131
    .line 132
    invoke-virtual {v10, v12}, Lfg;->getItem(I)Landroid/view/MenuItem;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    invoke-interface {v13}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 137
    .line 138
    .line 139
    move-result v14

    .line 140
    if-eqz v14, :cond_2

    .line 141
    .line 142
    invoke-interface {v13}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    .line 143
    .line 144
    .line 145
    move-result-object v14

    .line 146
    if-ne v1, v14, :cond_2

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_3
    move-object v13, v7

    .line 153
    :goto_2
    if-nez v13, :cond_5

    .line 154
    .line 155
    :cond_4
    :goto_3
    move-object v5, v7

    .line 156
    goto :goto_7

    .line 157
    :cond_5
    invoke-virtual {v4}, Lhla;->a()Landroid/widget/ListView;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    invoke-virtual {v10}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    instance-of v12, v11, Landroid/widget/HeaderViewListAdapter;

    .line 166
    .line 167
    if-eqz v12, :cond_6

    .line 168
    .line 169
    check-cast v11, Landroid/widget/HeaderViewListAdapter;

    .line 170
    .line 171
    invoke-virtual {v11}, Landroid/widget/HeaderViewListAdapter;->getHeadersCount()I

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    invoke-virtual {v11}, Landroid/widget/HeaderViewListAdapter;->getWrappedAdapter()Landroid/widget/ListAdapter;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    check-cast v11, Lfd;

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_6
    check-cast v11, Lfd;

    .line 183
    .line 184
    move v12, v9

    .line 185
    :goto_4
    invoke-virtual {v11}, Lfd;->getCount()I

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    move v15, v9

    .line 190
    :goto_5
    if-ge v15, v14, :cond_8

    .line 191
    .line 192
    invoke-virtual {v11, v15}, Lfd;->a(I)Lfi;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    if-ne v13, v5, :cond_7

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_7
    add-int/lit8 v15, v15, 0x1

    .line 200
    .line 201
    const/4 v5, 0x1

    .line 202
    goto :goto_5

    .line 203
    :cond_8
    move v15, v6

    .line 204
    :goto_6
    if-ne v15, v6, :cond_9

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_9
    add-int/2addr v15, v12

    .line 208
    invoke-virtual {v10}, Landroid/widget/ListView;->getFirstVisiblePosition()I

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    sub-int/2addr v15, v5

    .line 213
    if-ltz v15, :cond_4

    .line 214
    .line 215
    invoke-virtual {v10}, Landroid/widget/ListView;->getChildCount()I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-lt v15, v5, :cond_a

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_a
    invoke-virtual {v10, v15}, Landroid/widget/ListView;->getChildAt(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    goto :goto_7

    .line 227
    :cond_b
    move-object v4, v7

    .line 228
    move-object v5, v4

    .line 229
    :goto_7
    if-eqz v5, :cond_12

    .line 230
    .line 231
    iget-object v10, v8, Lkh;->r:Landroid/widget/PopupWindow;

    .line 232
    .line 233
    invoke-virtual {v10, v9}, Landroid/widget/PopupWindow;->setTouchModal(Z)V

    .line 234
    .line 235
    .line 236
    iget-object v10, v8, Lkh;->r:Landroid/widget/PopupWindow;

    .line 237
    .line 238
    invoke-virtual {v10, v7}, Landroid/widget/PopupWindow;->setEnterTransition(Landroid/transition/Transition;)V

    .line 239
    .line 240
    .line 241
    iget-object v10, v0, Lfa;->b:Ljava/util/List;

    .line 242
    .line 243
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 244
    .line 245
    .line 246
    move-result v11

    .line 247
    add-int/2addr v11, v6

    .line 248
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    check-cast v6, Lhla;

    .line 253
    .line 254
    invoke-virtual {v6}, Lhla;->a()Landroid/widget/ListView;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    const/4 v10, 0x2

    .line 259
    new-array v10, v10, [I

    .line 260
    .line 261
    invoke-virtual {v6, v10}, Landroid/widget/ListView;->getLocationOnScreen([I)V

    .line 262
    .line 263
    .line 264
    new-instance v11, Landroid/graphics/Rect;

    .line 265
    .line 266
    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    .line 267
    .line 268
    .line 269
    iget-object v12, v0, Lfa;->d:Landroid/view/View;

    .line 270
    .line 271
    invoke-virtual {v12, v11}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 272
    .line 273
    .line 274
    iget v12, v0, Lfa;->r:I

    .line 275
    .line 276
    const/4 v13, 0x1

    .line 277
    if-ne v12, v13, :cond_c

    .line 278
    .line 279
    aget v10, v10, v9

    .line 280
    .line 281
    invoke-virtual {v6}, Landroid/widget/ListView;->getWidth()I

    .line 282
    .line 283
    .line 284
    move-result v6

    .line 285
    add-int/2addr v10, v6

    .line 286
    add-int/2addr v10, v3

    .line 287
    iget v6, v11, Landroid/graphics/Rect;->right:I

    .line 288
    .line 289
    if-le v10, v6, :cond_d

    .line 290
    .line 291
    goto :goto_8

    .line 292
    :cond_c
    aget v6, v10, v9

    .line 293
    .line 294
    sub-int/2addr v6, v3

    .line 295
    if-gez v6, :cond_e

    .line 296
    .line 297
    :cond_d
    const/4 v13, 0x1

    .line 298
    goto :goto_9

    .line 299
    :cond_e
    :goto_8
    move v13, v9

    .line 300
    :goto_9
    iput v13, v0, Lfa;->r:I

    .line 301
    .line 302
    iput-object v5, v8, Lke;->l:Landroid/view/View;

    .line 303
    .line 304
    iget v6, v0, Lfa;->p:I

    .line 305
    .line 306
    const/4 v10, 0x5

    .line 307
    and-int/2addr v6, v10

    .line 308
    if-ne v6, v10, :cond_10

    .line 309
    .line 310
    if-eqz v13, :cond_f

    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_f
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    goto :goto_a

    .line 318
    :cond_10
    if-eqz v13, :cond_11

    .line 319
    .line 320
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    goto :goto_b

    .line 325
    :cond_11
    :goto_a
    neg-int v3, v3

    .line 326
    :goto_b
    iput v3, v8, Lke;->g:I

    .line 327
    .line 328
    const/4 v3, 0x1

    .line 329
    iput-boolean v3, v8, Lke;->i:Z

    .line 330
    .line 331
    iput-boolean v3, v8, Lke;->h:Z

    .line 332
    .line 333
    invoke-virtual {v8, v9}, Lke;->j(I)V

    .line 334
    .line 335
    .line 336
    goto :goto_c

    .line 337
    :cond_12
    iget-boolean v3, v0, Lfa;->s:Z

    .line 338
    .line 339
    if-eqz v3, :cond_13

    .line 340
    .line 341
    iget v3, v0, Lfa;->u:I

    .line 342
    .line 343
    iput v3, v8, Lke;->g:I

    .line 344
    .line 345
    :cond_13
    iget-boolean v3, v0, Lfa;->t:Z

    .line 346
    .line 347
    if-eqz v3, :cond_14

    .line 348
    .line 349
    iget v3, v0, Lfa;->v:I

    .line 350
    .line 351
    invoke-virtual {v8, v3}, Lke;->j(I)V

    .line 352
    .line 353
    .line 354
    :cond_14
    iget-object v3, v0, Lfo;->g:Landroid/graphics/Rect;

    .line 355
    .line 356
    invoke-virtual {v8, v3}, Lke;->t(Landroid/graphics/Rect;)V

    .line 357
    .line 358
    .line 359
    :goto_c
    new-instance v3, Lhla;

    .line 360
    .line 361
    iget v5, v0, Lfa;->r:I

    .line 362
    .line 363
    invoke-direct {v3, v8, v1, v5}, Lhla;-><init>(Lkh;Lfg;I)V

    .line 364
    .line 365
    .line 366
    iget-object v5, v0, Lfa;->b:Ljava/util/List;

    .line 367
    .line 368
    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    invoke-virtual {v8}, Lke;->s()V

    .line 372
    .line 373
    .line 374
    iget-object v3, v8, Lke;->e:Lje;

    .line 375
    .line 376
    invoke-virtual {v3, v0}, Landroid/widget/ListView;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 377
    .line 378
    .line 379
    if-nez v4, :cond_15

    .line 380
    .line 381
    iget-boolean v0, v0, Lfa;->x:Z

    .line 382
    .line 383
    if-eqz v0, :cond_15

    .line 384
    .line 385
    iget-object v0, v1, Lfg;->e:Ljava/lang/CharSequence;

    .line 386
    .line 387
    if-eqz v0, :cond_15

    .line 388
    .line 389
    const v0, 0x7f0d0012

    .line 390
    .line 391
    .line 392
    invoke-virtual {v2, v0, v3, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    check-cast v0, Landroid/widget/FrameLayout;

    .line 397
    .line 398
    const v2, 0x1020016

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    check-cast v2, Landroid/widget/TextView;

    .line 406
    .line 407
    invoke-virtual {v0, v9}, Landroid/widget/FrameLayout;->setEnabled(Z)V

    .line 408
    .line 409
    .line 410
    iget-object v1, v1, Lfg;->e:Ljava/lang/CharSequence;

    .line 411
    .line 412
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v3, v0, v7, v9}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v8}, Lke;->s()V

    .line 419
    .line 420
    .line 421
    :cond_15
    return-void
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
.end method


# virtual methods
.method public final aL()Landroid/widget/ListView;
    .locals 1

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object p0, p0, Lfa;->b:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lhla;

    .line 24
    .line 25
    invoke-virtual {p0}, Lhla;->a()Landroid/widget/ListView;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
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

.method public final c(Lfg;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    iget-object v3, p0, Lfa;->b:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lhla;

    .line 18
    .line 19
    iget-object v3, v3, Lhla;->b:Ljava/lang/Object;

    .line 20
    .line 21
    if-ne p1, v3, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, -0x1

    .line 28
    :goto_1
    if-gez v2, :cond_2

    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_2
    add-int/lit8 v0, v2, 0x1

    .line 33
    .line 34
    iget-object v3, p0, Lfa;->b:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-ge v0, v3, :cond_3

    .line 41
    .line 42
    iget-object v3, p0, Lfa;->b:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lhla;

    .line 49
    .line 50
    iget-object v0, v0, Lhla;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lfg;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lfg;->i(Z)V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lhla;

    .line 64
    .line 65
    iget-object v2, v0, Lhla;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, Lfg;

    .line 68
    .line 69
    invoke-virtual {v2, p0}, Lfg;->m(Lfs;)V

    .line 70
    .line 71
    .line 72
    iget-boolean v2, p0, Lfa;->f:Z

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    iget-object v2, v0, Lhla;->c:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v2, Lkh;

    .line 80
    .line 81
    iget-object v2, v2, Lkh;->r:Landroid/widget/PopupWindow;

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Landroid/widget/PopupWindow;->setExitTransition(Landroid/transition/Transition;)V

    .line 84
    .line 85
    .line 86
    iget-object v2, v0, Lhla;->c:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lke;

    .line 89
    .line 90
    iget-object v2, v2, Lke;->r:Landroid/widget/PopupWindow;

    .line 91
    .line 92
    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    iget-object v0, v0, Lhla;->c:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v0, Lke;

    .line 98
    .line 99
    invoke-virtual {v0}, Lke;->k()V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-lez v0, :cond_5

    .line 109
    .line 110
    iget-object v2, p0, Lfa;->b:Ljava/util/List;

    .line 111
    .line 112
    add-int/lit8 v4, v0, -0x1

    .line 113
    .line 114
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v2, Lhla;

    .line 119
    .line 120
    iget v2, v2, Lhla;->a:I

    .line 121
    .line 122
    iput v2, p0, Lfa;->r:I

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    invoke-direct {p0}, Lfa;->y()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    iput v2, p0, Lfa;->r:I

    .line 130
    .line 131
    :goto_2
    if-nez v0, :cond_9

    .line 132
    .line 133
    invoke-virtual {p0}, Lfa;->k()V

    .line 134
    .line 135
    .line 136
    iget-object p2, p0, Lfa;->y:Lfr;

    .line 137
    .line 138
    if-eqz p2, :cond_6

    .line 139
    .line 140
    const/4 v0, 0x1

    .line 141
    invoke-interface {p2, p1, v0}, Lfr;->a(Lfg;Z)V

    .line 142
    .line 143
    .line 144
    :cond_6
    iget-object p1, p0, Lfa;->e:Landroid/view/ViewTreeObserver;

    .line 145
    .line 146
    if-eqz p1, :cond_8

    .line 147
    .line 148
    invoke-virtual {p1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_7

    .line 153
    .line 154
    iget-object p1, p0, Lfa;->e:Landroid/view/ViewTreeObserver;

    .line 155
    .line 156
    iget-object p2, p0, Lfa;->c:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 159
    .line 160
    .line 161
    :cond_7
    iput-object v3, p0, Lfa;->e:Landroid/view/ViewTreeObserver;

    .line 162
    .line 163
    :cond_8
    iget-object p1, p0, Lfa;->d:Landroid/view/View;

    .line 164
    .line 165
    iget-object p2, p0, Lfa;->m:Landroid/view/View$OnAttachStateChangeListener;

    .line 166
    .line 167
    invoke-virtual {p1, p2}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 168
    .line 169
    .line 170
    iget-object p0, p0, Lfa;->z:Landroid/widget/PopupWindow$OnDismissListener;

    .line 171
    .line 172
    invoke-interface {p0}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_9
    if-eqz p2, :cond_a

    .line 177
    .line 178
    iget-object p0, p0, Lfa;->b:Ljava/util/List;

    .line 179
    .line 180
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Lhla;

    .line 185
    .line 186
    iget-object p0, p0, Lhla;->b:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast p0, Lfg;

    .line 189
    .line 190
    invoke-virtual {p0, v1}, Lfg;->i(Z)V

    .line 191
    .line 192
    .line 193
    :cond_a
    :goto_3
    return-void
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

.method public final d(Lfr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfa;->y:Lfr;

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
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

.method public final f(Lga;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lhla;

    .line 19
    .line 20
    iget-object v3, v1, Lhla;->b:Ljava/lang/Object;

    .line 21
    .line 22
    if-ne p1, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lhla;->a()Landroid/widget/ListView;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Landroid/widget/ListView;->requestFocus()Z

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :cond_1
    invoke-virtual {p1}, Lfg;->hasVisibleItems()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lfa;->j(Lfg;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lfa;->y:Lfr;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-interface {p0, p1}, Lfr;->b(Lfg;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    return v2

    .line 49
    :cond_3
    const/4 p0, 0x0

    .line 50
    return p0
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

.method public final i()V
    .locals 1

    .line 1
    iget-object p0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lhla;

    .line 18
    .line 19
    invoke-virtual {v0}, Lhla;->a()Landroid/widget/ListView;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lfa;->v(Landroid/widget/ListAdapter;)Lfd;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lfd;->notifyDataSetChanged()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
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

.method public final j(Lfg;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lfa;->h:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1, p0, v0}, Lfg;->h(Lfs;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lfa;->u()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lfa;->z(Lfg;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p0, Lfa;->l:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lfa;->b:Ljava/util/List;

    .line 10
    .line 11
    new-array v1, v0, [Lhla;

    .line 12
    .line 13
    invoke-interface {p0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, [Lhla;

    .line 18
    .line 19
    :cond_0
    :goto_0
    add-int/lit8 v0, v0, -0x1

    .line 20
    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    aget-object v1, p0, v0

    .line 24
    .line 25
    iget-object v2, v1, Lhla;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lke;

    .line 28
    .line 29
    invoke-virtual {v2}, Lke;->u()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    iget-object v1, v1, Lhla;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lke;

    .line 38
    .line 39
    invoke-virtual {v1}, Lke;->k()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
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

.method public final l(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lfa;->q:Landroid/view/View;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lfa;->q:Landroid/view/View;

    .line 6
    .line 7
    iget v0, p0, Lfa;->o:I

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {v0, p1}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lfa;->p:I

    .line 18
    .line 19
    :cond_0
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final m(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfa;->w:Z

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final n(I)V
    .locals 1

    .line 1
    iget v0, p0, Lfa;->o:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lfa;->o:I

    .line 6
    .line 7
    iget-object v0, p0, Lfa;->q:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lfa;->p:I

    .line 18
    .line 19
    :cond_0
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final o(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lfa;->s:Z

    .line 3
    .line 4
    iput p1, p0, Lfa;->u:I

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

.method public final onDismiss()V
    .locals 5

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    iget-object v3, p0, Lfa;->b:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lhla;

    .line 18
    .line 19
    iget-object v4, v3, Lhla;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Lke;

    .line 22
    .line 23
    invoke-virtual {v4}, Lke;->u()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x0

    .line 34
    :goto_1
    if-eqz v3, :cond_2

    .line 35
    .line 36
    iget-object p0, v3, Lhla;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lfg;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lfg;->i(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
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

.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p3, 0x1

    .line 6
    if-ne p1, p3, :cond_0

    .line 7
    .line 8
    const/16 p1, 0x52

    .line 9
    .line 10
    if-ne p2, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lfa;->k()V

    .line 13
    .line 14
    .line 15
    return p3

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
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
.end method

.method public final p(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfa;->z:Landroid/widget/PopupWindow$OnDismissListener;

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfa;->x:Z

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final r(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lfa;->t:Z

    .line 3
    .line 4
    iput p1, p0, Lfa;->v:I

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

.method public final s()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lfa;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lfa;->l:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lfg;

    .line 25
    .line 26
    invoke-direct {p0, v1}, Lfa;->z(Lfg;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Lfa;->l:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lfa;->q:Landroid/view/View;

    .line 36
    .line 37
    iput-object v0, p0, Lfa;->d:Landroid/view/View;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, Lfa;->e:Landroid/view/ViewTreeObserver;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lfa;->e:Landroid/view/ViewTreeObserver;

    .line 48
    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    iget-object v1, p0, Lfa;->c:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v0, p0, Lfa;->d:Landroid/view/View;

    .line 57
    .line 58
    iget-object p0, p0, Lfa;->m:Landroid/view/View$OnAttachStateChangeListener;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    return-void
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
.end method

.method protected final t()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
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

.method public final u()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lfa;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lfa;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lhla;

    .line 17
    .line 18
    iget-object p0, p0, Lhla;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lke;

    .line 21
    .line 22
    invoke-virtual {p0}, Lke;->u()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_0
    return v1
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
