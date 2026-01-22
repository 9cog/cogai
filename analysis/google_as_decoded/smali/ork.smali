.class public final Lork;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lorr;


# instance fields
.field public final b:Lojb;

.field private final c:I

.field private final d:Z

.field private final e:I

.field private final f:Lojc;

.field private final g:Lftc;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lorr;

    .line 2
    .line 3
    const-string v1, "REMOVE_FROZEN"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lorr;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lork;->a:Lorr;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(IZ)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lork;->c:I

    .line 5
    .line 6
    iput-boolean p2, p0, Lork;->d:Z

    .line 7
    .line 8
    add-int/lit8 p2, p1, -0x1

    .line 9
    .line 10
    iput p2, p0, Lork;->e:I

    .line 11
    .line 12
    sget-object v0, Lojd;->a:Lojd;

    .line 13
    .line 14
    new-instance v1, Lojc;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, v2, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lork;->f:Lojc;

    .line 21
    .line 22
    sget-object v0, Lojd;->a:Lojd;

    .line 23
    .line 24
    new-instance v1, Lojb;

    .line 25
    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    invoke-direct {v1, v2, v3, v0}, Lojb;-><init>(JLogl;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lork;->b:Lojb;

    .line 32
    .line 33
    new-instance v0, Lftc;

    .line 34
    .line 35
    invoke-direct {v0, p1}, Lftc;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lork;->g:Lftc;

    .line 39
    .line 40
    const p0, 0x3fffffff    # 1.9999999f

    .line 41
    .line 42
    .line 43
    const-string v0, "Check failed."

    .line 44
    .line 45
    if-gt p2, p0, :cond_1

    .line 46
    .line 47
    and-int p0, p1, p2

    .line 48
    .line 49
    if-nez p0, :cond_0

    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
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


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    :cond_0
    iget-object v2, v0, Lork;->b:Lojb;

    .line 6
    .line 7
    iget-wide v2, v2, Lojb;->b:J

    .line 8
    .line 9
    const-wide/high16 v4, 0x3000000000000000L    # 1.727233711018889E-77

    .line 10
    .line 11
    and-long/2addr v4, v2

    .line 12
    const-wide/16 v6, 0x0

    .line 13
    .line 14
    cmp-long v4, v4, v6

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    if-eqz v4, :cond_2

    .line 18
    .line 19
    const-wide/high16 v0, 0x2000000000000000L

    .line 20
    .line 21
    and-long/2addr v0, v2

    .line 22
    cmp-long v0, v0, v6

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    return v0

    .line 28
    :cond_1
    return v5

    .line 29
    :cond_2
    const-wide/32 v8, 0x3fffffff

    .line 30
    .line 31
    .line 32
    and-long/2addr v8, v2

    .line 33
    const-wide v10, 0xfffffffc0000000L

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    and-long v12, v2, v10

    .line 39
    .line 40
    iget v4, v0, Lork;->e:I

    .line 41
    .line 42
    const/16 v14, 0x1e

    .line 43
    .line 44
    shr-long/2addr v12, v14

    .line 45
    long-to-int v12, v12

    .line 46
    add-int/lit8 v13, v12, 0x2

    .line 47
    .line 48
    and-int/2addr v13, v4

    .line 49
    long-to-int v8, v8

    .line 50
    and-int v9, v8, v4

    .line 51
    .line 52
    if-ne v13, v9, :cond_3

    .line 53
    .line 54
    return v5

    .line 55
    :cond_3
    iget-boolean v9, v0, Lork;->d:Z

    .line 56
    .line 57
    const v13, 0x3fffffff    # 1.9999999f

    .line 58
    .line 59
    .line 60
    if-nez v9, :cond_5

    .line 61
    .line 62
    and-int v9, v12, v4

    .line 63
    .line 64
    iget-object v15, v0, Lork;->g:Lftc;

    .line 65
    .line 66
    invoke-virtual {v15, v9}, Lftc;->ac(I)Lojc;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    iget-object v9, v9, Lojc;->a:Ljava/lang/Object;

    .line 71
    .line 72
    if-eqz v9, :cond_5

    .line 73
    .line 74
    iget v2, v0, Lork;->c:I

    .line 75
    .line 76
    const/16 v3, 0x400

    .line 77
    .line 78
    if-lt v2, v3, :cond_4

    .line 79
    .line 80
    sub-int/2addr v12, v8

    .line 81
    and-int v3, v12, v13

    .line 82
    .line 83
    shr-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    if-le v3, v2, :cond_0

    .line 86
    .line 87
    :cond_4
    return v5

    .line 88
    :cond_5
    add-int/lit8 v5, v12, 0x1

    .line 89
    .line 90
    and-int/2addr v5, v13

    .line 91
    iget-object v8, v0, Lork;->b:Lojb;

    .line 92
    .line 93
    invoke-static {v2, v3, v10, v11}, Logy;->ac(JJ)J

    .line 94
    .line 95
    .line 96
    move-result-wide v9

    .line 97
    int-to-long v6, v5

    .line 98
    shl-long v5, v6, v14

    .line 99
    .line 100
    or-long/2addr v5, v9

    .line 101
    invoke-virtual {v8, v2, v3, v5, v6}, Lojb;->c(JJ)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_0

    .line 106
    .line 107
    and-int v2, v12, v4

    .line 108
    .line 109
    iget-object v3, v0, Lork;->g:Lftc;

    .line 110
    .line 111
    invoke-virtual {v3, v2}, Lftc;->ac(I)Lojc;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v2, v1}, Lojc;->c(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    iget-object v2, v0, Lork;->b:Lojb;

    .line 119
    .line 120
    iget-wide v2, v2, Lojb;->b:J

    .line 121
    .line 122
    const-wide/high16 v4, 0x1000000000000000L

    .line 123
    .line 124
    and-long/2addr v2, v4

    .line 125
    const-wide/16 v4, 0x0

    .line 126
    .line 127
    cmp-long v2, v2, v4

    .line 128
    .line 129
    if-eqz v2, :cond_8

    .line 130
    .line 131
    invoke-virtual {v0}, Lork;->c()Lork;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-object v2, v0, Lork;->g:Lftc;

    .line 136
    .line 137
    iget v3, v0, Lork;->e:I

    .line 138
    .line 139
    and-int/2addr v3, v12

    .line 140
    invoke-virtual {v2, v3}, Lftc;->ac(I)Lojc;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iget-object v2, v2, Lojc;->a:Ljava/lang/Object;

    .line 145
    .line 146
    instance-of v3, v2, Lorj;

    .line 147
    .line 148
    const/4 v6, 0x0

    .line 149
    if-eqz v3, :cond_7

    .line 150
    .line 151
    check-cast v2, Lorj;

    .line 152
    .line 153
    iget v2, v2, Lorj;->a:I

    .line 154
    .line 155
    if-ne v2, v12, :cond_7

    .line 156
    .line 157
    iget-object v2, v0, Lork;->g:Lftc;

    .line 158
    .line 159
    iget v3, v0, Lork;->e:I

    .line 160
    .line 161
    and-int/2addr v3, v12

    .line 162
    invoke-virtual {v2, v3}, Lftc;->ac(I)Lojc;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v2, v1}, Lojc;->c(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_7
    move-object v0, v6

    .line 171
    :goto_0
    if-nez v0, :cond_6

    .line 172
    .line 173
    :cond_8
    const/4 v0, 0x0

    .line 174
    return v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    :cond_0
    iget-object v1, v0, Lork;->b:Lojb;

    .line 4
    .line 5
    iget-wide v1, v1, Lojb;->b:J

    .line 6
    .line 7
    const-wide/high16 v3, 0x1000000000000000L

    .line 8
    .line 9
    and-long v5, v1, v3

    .line 10
    .line 11
    const-wide/16 v7, 0x0

    .line 12
    .line 13
    cmp-long v5, v5, v7

    .line 14
    .line 15
    if-eqz v5, :cond_1

    .line 16
    .line 17
    sget-object v0, Lork;->a:Lorr;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    const-wide/32 v5, 0x3fffffff

    .line 21
    .line 22
    .line 23
    and-long v9, v1, v5

    .line 24
    .line 25
    const-wide v11, 0xfffffffc0000000L

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr v11, v1

    .line 31
    iget v13, v0, Lork;->e:I

    .line 32
    .line 33
    const/16 v14, 0x1e

    .line 34
    .line 35
    shr-long/2addr v11, v14

    .line 36
    long-to-int v11, v11

    .line 37
    and-int/2addr v11, v13

    .line 38
    long-to-int v9, v9

    .line 39
    and-int v10, v9, v13

    .line 40
    .line 41
    const/4 v12, 0x0

    .line 42
    if-ne v11, v10, :cond_2

    .line 43
    .line 44
    return-object v12

    .line 45
    :cond_2
    iget-object v11, v0, Lork;->g:Lftc;

    .line 46
    .line 47
    invoke-virtual {v11, v10}, Lftc;->ac(I)Lojc;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    iget-object v10, v10, Lojc;->a:Ljava/lang/Object;

    .line 52
    .line 53
    if-nez v10, :cond_3

    .line 54
    .line 55
    iget-boolean v1, v0, Lork;->d:Z

    .line 56
    .line 57
    if-eqz v1, :cond_0

    .line 58
    .line 59
    return-object v12

    .line 60
    :cond_3
    instance-of v11, v10, Lorj;

    .line 61
    .line 62
    if-eqz v11, :cond_4

    .line 63
    .line 64
    return-object v12

    .line 65
    :cond_4
    add-int/lit8 v11, v9, 0x1

    .line 66
    .line 67
    iget-object v13, v0, Lork;->b:Lojb;

    .line 68
    .line 69
    const v14, 0x3fffffff    # 1.9999999f

    .line 70
    .line 71
    .line 72
    and-int/2addr v11, v14

    .line 73
    invoke-static {v1, v2, v11}, Logy;->ad(JI)J

    .line 74
    .line 75
    .line 76
    move-result-wide v14

    .line 77
    invoke-virtual {v13, v1, v2, v14, v15}, Lojb;->c(JJ)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    iget-object v1, v0, Lork;->g:Lftc;

    .line 84
    .line 85
    iget v0, v0, Lork;->e:I

    .line 86
    .line 87
    and-int/2addr v0, v9

    .line 88
    invoke-virtual {v1, v0}, Lftc;->ac(I)Lojc;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, v12}, Lojc;->c(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-object v10

    .line 96
    :cond_5
    iget-boolean v1, v0, Lork;->d:Z

    .line 97
    .line 98
    if-eqz v1, :cond_0

    .line 99
    .line 100
    move-object v1, v0

    .line 101
    :goto_0
    iget-object v2, v1, Lork;->b:Lojb;

    .line 102
    .line 103
    :goto_1
    iget-wide v13, v2, Lojb;->b:J

    .line 104
    .line 105
    and-long v7, v13, v5

    .line 106
    .line 107
    sget-boolean v0, Lokk;->a:Z

    .line 108
    .line 109
    and-long v17, v13, v3

    .line 110
    .line 111
    const-wide/16 v15, 0x0

    .line 112
    .line 113
    cmp-long v0, v17, v15

    .line 114
    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {v1}, Lork;->c()Lork;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    move-object v1, v0

    .line 122
    goto :goto_2

    .line 123
    :cond_6
    iget-object v0, v1, Lork;->b:Lojb;

    .line 124
    .line 125
    invoke-static {v13, v14, v11}, Logy;->ad(JI)J

    .line 126
    .line 127
    .line 128
    move-result-wide v3

    .line 129
    invoke-virtual {v0, v13, v14, v3, v4}, Lojb;->c(JJ)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_8

    .line 134
    .line 135
    long-to-int v0, v7

    .line 136
    iget-object v2, v1, Lork;->g:Lftc;

    .line 137
    .line 138
    iget v1, v1, Lork;->e:I

    .line 139
    .line 140
    and-int/2addr v0, v1

    .line 141
    invoke-virtual {v2, v0}, Lftc;->ac(I)Lojc;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0, v12}, Lojc;->c(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object v1, v12

    .line 149
    :goto_2
    if-nez v1, :cond_7

    .line 150
    .line 151
    return-object v10

    .line 152
    :cond_7
    move-wide v7, v15

    .line 153
    const-wide/high16 v3, 0x1000000000000000L

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_8
    move-wide v7, v15

    .line 157
    const-wide/high16 v3, 0x1000000000000000L

    .line 158
    .line 159
    goto :goto_1
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final c()Lork;
    .locals 13

    .line 1
    :cond_0
    iget-object v0, p0, Lork;->b:Lojb;

    .line 2
    .line 3
    iget-wide v1, v0, Lojb;->b:J

    .line 4
    .line 5
    const-wide/high16 v3, 0x1000000000000000L

    .line 6
    .line 7
    and-long v5, v1, v3

    .line 8
    .line 9
    const-wide/16 v7, 0x0

    .line 10
    .line 11
    cmp-long v5, v5, v7

    .line 12
    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    or-long v5, v1, v3

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v5, v6}, Lojb;->c(JJ)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move-wide v1, v5

    .line 25
    :goto_0
    iget-object v0, p0, Lork;->f:Lojc;

    .line 26
    .line 27
    :goto_1
    iget-object v5, v0, Lojc;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v5, Lork;

    .line 30
    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    return-object v5

    .line 34
    :cond_2
    iget-object v5, p0, Lork;->f:Lojc;

    .line 35
    .line 36
    iget v6, p0, Lork;->c:I

    .line 37
    .line 38
    iget-boolean v7, p0, Lork;->d:Z

    .line 39
    .line 40
    new-instance v8, Lork;

    .line 41
    .line 42
    add-int/2addr v6, v6

    .line 43
    invoke-direct {v8, v6, v7}, Lork;-><init>(IZ)V

    .line 44
    .line 45
    .line 46
    const-wide/32 v6, 0x3fffffff

    .line 47
    .line 48
    .line 49
    and-long/2addr v6, v1

    .line 50
    const-wide v9, 0xfffffffc0000000L

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    and-long/2addr v9, v1

    .line 56
    long-to-int v6, v6

    .line 57
    :goto_2
    const/16 v7, 0x1e

    .line 58
    .line 59
    shr-long v11, v9, v7

    .line 60
    .line 61
    iget v7, p0, Lork;->e:I

    .line 62
    .line 63
    long-to-int v11, v11

    .line 64
    and-int v12, v6, v7

    .line 65
    .line 66
    and-int/2addr v7, v11

    .line 67
    if-eq v12, v7, :cond_4

    .line 68
    .line 69
    iget-object v7, p0, Lork;->g:Lftc;

    .line 70
    .line 71
    invoke-virtual {v7, v12}, Lftc;->ac(I)Lojc;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    iget-object v7, v7, Lojc;->a:Ljava/lang/Object;

    .line 76
    .line 77
    if-nez v7, :cond_3

    .line 78
    .line 79
    new-instance v7, Lorj;

    .line 80
    .line 81
    invoke-direct {v7, v6}, Lorj;-><init>(I)V

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object v11, v8, Lork;->g:Lftc;

    .line 85
    .line 86
    iget v12, v8, Lork;->e:I

    .line 87
    .line 88
    and-int/2addr v12, v6

    .line 89
    invoke-virtual {v11, v12}, Lftc;->ac(I)Lojc;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    invoke-virtual {v11, v7}, Lojc;->c(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    iget-object v6, v8, Lork;->b:Lojb;

    .line 100
    .line 101
    invoke-static {v1, v2, v3, v4}, Logy;->ac(JJ)J

    .line 102
    .line 103
    .line 104
    move-result-wide v9

    .line 105
    iput-wide v9, v6, Lojb;->b:J

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-virtual {v5, v6, v8}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_1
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

.method public final d()Z
    .locals 11

    .line 1
    :cond_0
    iget-object v0, p0, Lork;->b:Lojb;

    .line 2
    .line 3
    iget-wide v1, v0, Lojb;->b:J

    .line 4
    .line 5
    const-wide/high16 v3, 0x2000000000000000L

    .line 6
    .line 7
    and-long v5, v1, v3

    .line 8
    .line 9
    const-wide/16 v7, 0x0

    .line 10
    .line 11
    cmp-long v5, v5, v7

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    if-eqz v5, :cond_1

    .line 15
    .line 16
    return v6

    .line 17
    :cond_1
    const-wide/high16 v9, 0x1000000000000000L

    .line 18
    .line 19
    and-long/2addr v9, v1

    .line 20
    cmp-long v5, v9, v7

    .line 21
    .line 22
    if-eqz v5, :cond_2

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_2
    or-long/2addr v3, v1

    .line 27
    invoke-virtual {v0, v1, v2, v3, v4}, Lojb;->c(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return v6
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

.method public final e()Z
    .locals 6

    .line 1
    iget-object p0, p0, Lork;->b:Lojb;

    .line 2
    .line 3
    iget-wide v0, p0, Lojb;->b:J

    .line 4
    .line 5
    const-wide/32 v2, 0x3fffffff

    .line 6
    .line 7
    .line 8
    and-long/2addr v2, v0

    .line 9
    const-wide v4, 0xfffffffc0000000L

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long/2addr v0, v4

    .line 15
    const/16 p0, 0x1e

    .line 16
    .line 17
    shr-long/2addr v0, p0

    .line 18
    long-to-int p0, v2

    .line 19
    long-to-int v0, v0

    .line 20
    if-ne p0, v0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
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
