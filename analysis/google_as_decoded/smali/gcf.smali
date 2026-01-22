.class public final Lgcf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledk;


# static fields
.field public static final a:Lgcf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgcf;

    .line 2
    .line 3
    invoke-direct {v0}, Lgcf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgcf;->a:Lgcf;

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
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lftj;

    .line 4
    .line 5
    iget-boolean v1, v0, Lftj;->a:Z

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lnex;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-boolean v1, v2, Lnex;->n:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    move v6, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v6, v4

    .line 22
    :goto_0
    iget-boolean v7, v0, Lftj;->b:Z

    .line 23
    .line 24
    iget-boolean v8, v2, Lnex;->g:Z

    .line 25
    .line 26
    sget-object v1, Lgcu;->a:Lgcu;

    .line 27
    .line 28
    iget-boolean v1, v2, Lnex;->x:Z

    .line 29
    .line 30
    invoke-static {}, Lgcu;->a()Lgct;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    iget-wide v9, v2, Lnex;->z:J

    .line 35
    .line 36
    invoke-virtual {v4, v9, v10}, Lgct;->d(J)V

    .line 37
    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4, v3}, Lgct;->b(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4}, Lgct;->a()Lgcu;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-boolean v1, v2, Lnex;->i:Z

    .line 50
    .line 51
    invoke-virtual {v4, v1}, Lgct;->c(Z)V

    .line 52
    .line 53
    .line 54
    iget-boolean v1, v2, Lnex;->j:Z

    .line 55
    .line 56
    invoke-virtual {v4, v1}, Lgct;->e(Z)V

    .line 57
    .line 58
    .line 59
    iget-boolean v1, v2, Lnex;->l:Z

    .line 60
    .line 61
    invoke-virtual {v4, v1}, Lgct;->f(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Lgct;->a()Lgcu;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    :goto_1
    move-object v9, v1

    .line 69
    iget-boolean v10, v2, Lnex;->w:Z

    .line 70
    .line 71
    iget-boolean v11, v2, Lnex;->h:Z

    .line 72
    .line 73
    iget-boolean v12, v0, Lftj;->c:Z

    .line 74
    .line 75
    iget-boolean v13, v0, Lftj;->d:Z

    .line 76
    .line 77
    iget-boolean v14, v0, Lftj;->e:Z

    .line 78
    .line 79
    iget-boolean v15, v0, Lftj;->f:Z

    .line 80
    .line 81
    iget-boolean v1, v0, Lftj;->g:Z

    .line 82
    .line 83
    move/from16 v16, v1

    .line 84
    .line 85
    iget-boolean v1, v0, Lftj;->h:Z

    .line 86
    .line 87
    move/from16 v17, v1

    .line 88
    .line 89
    iget-boolean v1, v0, Lftj;->i:Z

    .line 90
    .line 91
    move/from16 v18, v1

    .line 92
    .line 93
    iget v1, v0, Lftj;->k:I

    .line 94
    .line 95
    move/from16 v19, v1

    .line 96
    .line 97
    iget v1, v0, Lftj;->l:I

    .line 98
    .line 99
    move/from16 v20, v1

    .line 100
    .line 101
    iget v0, v0, Lftj;->j:I

    .line 102
    .line 103
    move/from16 v21, v0

    .line 104
    .line 105
    iget-boolean v0, v2, Lnex;->d:Z

    .line 106
    .line 107
    move/from16 v22, v0

    .line 108
    .line 109
    iget-wide v0, v2, Lnex;->y:D

    .line 110
    .line 111
    double-to-float v0, v0

    .line 112
    move/from16 v23, v0

    .line 113
    .line 114
    iget-boolean v0, v2, Lnex;->e:Z

    .line 115
    .line 116
    move/from16 v24, v0

    .line 117
    .line 118
    iget-boolean v0, v2, Lnex;->f:Z

    .line 119
    .line 120
    move/from16 v25, v0

    .line 121
    .line 122
    iget-boolean v0, v2, Lnex;->b:Z

    .line 123
    .line 124
    move/from16 v26, v0

    .line 125
    .line 126
    iget-boolean v0, v2, Lnex;->c:Z

    .line 127
    .line 128
    move/from16 v27, v0

    .line 129
    .line 130
    new-instance v0, Lftd;

    .line 131
    .line 132
    move-object v5, v0

    .line 133
    invoke-direct/range {v5 .. v27}, Lftd;-><init>(ZZZLgcu;ZZZZZZZZZIIIZFZZZZ)V

    .line 134
    .line 135
    .line 136
    return-object v0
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
