.class final Lcbc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcam;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lcak;->a:Lcak;

    .line 2
    .line 3
    sget-object v1, Lcak;->b:Lcak;

    .line 4
    .line 5
    invoke-static {v0, v1}, Llhz;->J(Ljava/lang/Object;Ljava/lang/Object;)Llhz;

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
.end method

.method public constructor <init>()V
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
.method public final a(Lbnz;Ljava/lang/String;)Lcal;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v0, v0, Lbnz;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, Lwr;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static/range {p2 .. p2}, Lwr;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    if-nez v2, :cond_7

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    goto :goto_4

    .line 28
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    add-int/lit8 v6, v5, 0x1

    .line 37
    .line 38
    new-array v7, v6, [I

    .line 39
    .line 40
    new-array v6, v6, [I

    .line 41
    .line 42
    move v8, v4

    .line 43
    move v9, v8

    .line 44
    move v10, v9

    .line 45
    :goto_0
    if-ge v8, v2, :cond_6

    .line 46
    .line 47
    move v11, v4

    .line 48
    :goto_1
    add-int/lit8 v12, v8, 0x1

    .line 49
    .line 50
    if-ge v11, v5, :cond_5

    .line 51
    .line 52
    add-int/lit8 v13, v11, 0x1

    .line 53
    .line 54
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v14

    .line 58
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 59
    .line 60
    .line 61
    move-result v15

    .line 62
    if-ne v14, v15, :cond_3

    .line 63
    .line 64
    aget v11, v7, v11

    .line 65
    .line 66
    add-int/2addr v11, v3

    .line 67
    aput v11, v6, v13

    .line 68
    .line 69
    if-le v11, v10, :cond_4

    .line 70
    .line 71
    if-eq v11, v2, :cond_2

    .line 72
    .line 73
    if-ne v11, v5, :cond_1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    move v10, v11

    .line 77
    move v9, v12

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    :goto_2
    sub-int v2, v12, v11

    .line 80
    .line 81
    invoke-virtual {v0, v2, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    goto :goto_5

    .line 86
    :cond_3
    aput v4, v6, v13

    .line 87
    .line 88
    :cond_4
    :goto_3
    move v11, v13

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    move v8, v12

    .line 91
    move-object/from16 v16, v7

    .line 92
    .line 93
    move-object v7, v6

    .line 94
    move-object/from16 v6, v16

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_6
    sub-int v2, v9, v10

    .line 98
    .line 99
    invoke-virtual {v0, v2, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    goto :goto_5

    .line 104
    :cond_7
    :goto_4
    const-string v2, ""

    .line 105
    .line 106
    :goto_5
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v0, :cond_a

    .line 119
    .line 120
    if-nez v1, :cond_8

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_8
    int-to-double v5, v2

    .line 124
    int-to-double v7, v0

    .line 125
    const-wide v9, 0x3feccccccccccccdL    # 0.9

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    mul-double/2addr v9, v7

    .line 131
    cmpl-double v0, v5, v9

    .line 132
    .line 133
    if-ltz v0, :cond_9

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_9
    move v3, v4

    .line 137
    :goto_6
    new-instance v0, Limg;

    .line 138
    .line 139
    invoke-direct {v0}, Limg;-><init>()V

    .line 140
    .line 141
    .line 142
    div-double v7, v5, v7

    .line 143
    .line 144
    int-to-double v1, v1

    .line 145
    div-double/2addr v5, v1

    .line 146
    sget-object v1, Lcak;->a:Lcak;

    .line 147
    .line 148
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    sget-object v4, Lcak;->b:Lcak;

    .line 153
    .line 154
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-static {v1, v2, v4, v5}, Llgy;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Limg;->h(Llgy;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v3}, Limg;->g(Z)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0}, Limg;->f()Lcal;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    return-object v0

    .line 173
    :cond_a
    :goto_7
    new-instance v0, Limg;

    .line 174
    .line 175
    invoke-direct {v0}, Limg;-><init>()V

    .line 176
    .line 177
    .line 178
    sget-object v1, Lcak;->a:Lcak;

    .line 179
    .line 180
    const-wide/16 v2, 0x0

    .line 181
    .line 182
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    sget-object v3, Lcak;->b:Lcak;

    .line 187
    .line 188
    invoke-static {v1, v2, v3, v2}, Llgy;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v1}, Limg;->h(Llgy;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v4}, Limg;->g(Z)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, Limg;->f()Lcal;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    return-object v0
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
