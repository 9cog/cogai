.class public final Lnzf;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    new-instance v0, Landroid/graphics/Paint;

    .line 2
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lnzf;->c:Ljava/lang/Object;

    new-instance v1, Landroid/graphics/Paint;

    .line 3
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lnzf;->b:Ljava/lang/Object;

    const/high16 v1, -0x1000000

    .line 4
    invoke-virtual {p0, v1}, Lnzf;->e(I)V

    move-object v1, v0

    check-cast v1, Landroid/graphics/Paint;

    const/4 v1, 0x0

    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x4

    .line 6
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lnzf;->d:Ljava/lang/Object;

    sget-object p0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    move-object v1, v0

    check-cast v1, Landroid/graphics/Paint;

    .line 7
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    new-instance p0, Landroid/graphics/Paint;

    move-object v1, v0

    check-cast v1, Landroid/graphics/Paint;

    .line 8
    invoke-direct {p0, v0}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    return-void
.end method

.method public constructor <init>(Lnzd;Lnzx;)V
    .locals 2

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnzf;->b:Ljava/lang/Object;

    const-string p1, "frameWriter"

    invoke-static {p2, p1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, p0, Lnzf;->c:Ljava/lang/Object;

    const p1, 0xffff

    iput p1, p0, Lnzf;->a:I

    new-instance p2, Lnzc;

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 10
    invoke-direct {p2, p0, v0, p1, v1}, Lnzc;-><init>(Lnzf;IILnzb;)V

    iput-object p2, p0, Lnzf;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(ZLnzc;Loyj;Z)V
    .locals 4

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p3, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lnzc;->b()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p2}, Lnzc;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-wide v2, p3, Loyj;->b:J

    .line 15
    .line 16
    long-to-int v2, v2

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    if-lt v0, v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2, p3, v2, p1}, Lnzc;->c(Loyj;IZ)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-nez v1, :cond_1

    .line 26
    .line 27
    if-lez v0, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p2, p3, v0, v1}, Lnzc;->c(Loyj;IZ)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-wide v0, p3, Loyj;->b:J

    .line 34
    .line 35
    long-to-int v0, v0

    .line 36
    iget-object v1, p2, Lnzc;->a:Loyj;

    .line 37
    .line 38
    int-to-long v2, v0

    .line 39
    invoke-virtual {v1, p3, v2, v3}, Loyj;->bV(Loyj;J)V

    .line 40
    .line 41
    .line 42
    iget-boolean p3, p2, Lnzc;->d:Z

    .line 43
    .line 44
    or-int/2addr p1, p3

    .line 45
    iput-boolean p1, p2, Lnzc;->d:Z

    .line 46
    .line 47
    :goto_0
    if-eqz p4, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lnzf;->b()V

    .line 50
    .line 51
    .line 52
    :cond_2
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final b()V
    .locals 1

    .line 1
    :try_start_0
    iget-object p0, p0, Lnzf;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lnzx;->c()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    new-instance v0, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()V
    .locals 9

    .line 1
    iget-object v0, p0, Lnzf;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Lnzd;->r()[Lnzc;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    array-length v1, v0

    .line 15
    iget-object v2, p0, Lnzf;->d:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lnzc;

    .line 18
    .line 19
    iget v2, v2, Lnzc;->b:I

    .line 20
    .line 21
    :goto_0
    const/4 v3, 0x0

    .line 22
    if-lez v1, :cond_3

    .line 23
    .line 24
    if-lez v2, :cond_3

    .line 25
    .line 26
    int-to-float v4, v2

    .line 27
    int-to-float v5, v1

    .line 28
    div-float/2addr v4, v5

    .line 29
    float-to-double v4, v4

    .line 30
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    double-to-int v4, v4

    .line 35
    move v5, v3

    .line 36
    :goto_1
    if-ge v5, v1, :cond_2

    .line 37
    .line 38
    if-lez v2, :cond_2

    .line 39
    .line 40
    aget-object v6, v0, v5

    .line 41
    .line 42
    invoke-virtual {v6}, Lnzc;->a()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    invoke-static {v7, v4}, Ljava/lang/Math;->min(II)I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-lez v7, :cond_0

    .line 55
    .line 56
    iget v8, v6, Lnzc;->c:I

    .line 57
    .line 58
    add-int/2addr v8, v7

    .line 59
    iput v8, v6, Lnzc;->c:I

    .line 60
    .line 61
    sub-int/2addr v2, v7

    .line 62
    :cond_0
    invoke-virtual {v6}, Lnzc;->a()I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-lez v7, :cond_1

    .line 67
    .line 68
    add-int/lit8 v7, v3, 0x1

    .line 69
    .line 70
    aput-object v6, v0, v3

    .line 71
    .line 72
    move v3, v7

    .line 73
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    move v1, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    new-instance v0, Lnze;

    .line 79
    .line 80
    invoke-direct {v0}, Lnze;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lnzf;->b:Ljava/lang/Object;

    .line 84
    .line 85
    invoke-interface {v1}, Lnzd;->r()[Lnzc;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    array-length v2, v1

    .line 90
    move v4, v3

    .line 91
    :goto_2
    if-ge v4, v2, :cond_4

    .line 92
    .line 93
    aget-object v5, v1, v4

    .line 94
    .line 95
    iget v6, v5, Lnzc;->c:I

    .line 96
    .line 97
    invoke-virtual {v5, v6, v0}, Lnzc;->e(ILnze;)V

    .line 98
    .line 99
    .line 100
    iput v3, v5, Lnzc;->c:I

    .line 101
    .line 102
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    invoke-virtual {v0}, Lnze;->a()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_5

    .line 110
    .line 111
    invoke-virtual {p0}, Lnzf;->b()V

    .line 112
    .line 113
    .line 114
    :cond_5
    return-void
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

.method public final d(Lnzc;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lnzf;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lnzc;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lnzc;->f(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lnzf;->c()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1, p2}, Lnzc;->f(I)V

    .line 15
    .line 16
    .line 17
    new-instance p2, Lnze;

    .line 18
    .line 19
    invoke-direct {p2}, Lnze;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lnzc;->b()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p1, v0, p2}, Lnzc;->e(ILnze;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Lnze;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lnzf;->b()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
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

.method public final e(I)V
    .locals 1

    .line 1
    const/16 v0, 0x44

    .line 2
    .line 3
    invoke-static {p1, v0}, Lul;->c(II)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lnzf;->a:I

    .line 8
    .line 9
    const/16 v0, 0x14

    .line 10
    .line 11
    invoke-static {p1, v0}, Lul;->c(II)I

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p1, v0}, Lul;->c(II)I

    .line 16
    .line 17
    .line 18
    iget p1, p0, Lnzf;->a:I

    .line 19
    .line 20
    iget-object p0, p0, Lnzf;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Landroid/graphics/Paint;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 25
    .line 26
    .line 27
    return-void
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
.end method
