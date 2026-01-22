.class final Lj$/time/format/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/time/format/f;


# virtual methods
.method public final o(Lj$/time/format/z;Ljava/lang/StringBuilder;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    sget-object v1, Lj$/time/temporal/a;->INSTANT_SECONDS:Lj$/time/temporal/a;

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-virtual {v2, v1}, Lj$/time/format/z;->e(Lj$/time/temporal/o;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual/range {p1 .. p1}, Lj$/time/format/z;->d()Lj$/time/temporal/TemporalAccessor;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v4, Lj$/time/temporal/a;->NANO_OF_SECOND:Lj$/time/temporal/a;

    .line 16
    .line 17
    invoke-interface {v3, v4}, Lj$/time/temporal/TemporalAccessor;->g(Lj$/time/temporal/o;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Lj$/time/format/z;->d()Lj$/time/temporal/TemporalAccessor;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v2, v4}, Lj$/time/temporal/TemporalAccessor;->A(Lj$/time/temporal/o;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v2, 0x0

    .line 37
    :goto_0
    const/4 v3, 0x0

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    return v3

    .line 41
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const-wide/16 v1, 0x0

    .line 53
    .line 54
    :goto_1
    invoke-virtual {v4, v1, v2}, Lj$/time/temporal/a;->d0(J)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v2, 0x1

    .line 59
    const-wide v9, -0xe79747c00L

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    const-string v4, ":00"

    .line 65
    .line 66
    const-wide/16 v11, 0x1

    .line 67
    .line 68
    const-wide v13, 0xe79747c00L

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    const-wide v7, 0x497968bd80L

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    cmp-long v15, v5, v9

    .line 79
    .line 80
    if-ltz v15, :cond_4

    .line 81
    .line 82
    const-wide v9, 0x3afff44180L

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    sub-long/2addr v5, v9

    .line 88
    invoke-static {v5, v6, v7, v8}, Lj$/nio/file/attribute/p;->f(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v9

    .line 92
    add-long/2addr v9, v11

    .line 93
    invoke-static {v5, v6, v7, v8}, Lj$/nio/file/attribute/p;->g(JJ)J

    .line 94
    .line 95
    .line 96
    move-result-wide v5

    .line 97
    sub-long/2addr v5, v13

    .line 98
    sget-object v7, Lj$/time/ZoneOffset;->UTC:Lj$/time/ZoneOffset;

    .line 99
    .line 100
    invoke-static {v5, v6, v3, v7}, Lj$/time/LocalDateTime;->j0(JILj$/time/ZoneOffset;)Lj$/time/LocalDateTime;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const-wide/16 v6, 0x0

    .line 105
    .line 106
    cmp-long v8, v9, v6

    .line 107
    .line 108
    if-lez v8, :cond_3

    .line 109
    .line 110
    const/16 v6, 0x2b

    .line 111
    .line 112
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Lj$/time/LocalDateTime;->getSecond()I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_8

    .line 126
    .line 127
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    add-long/2addr v5, v13

    .line 132
    div-long v9, v5, v7

    .line 133
    .line 134
    rem-long/2addr v5, v7

    .line 135
    sub-long v7, v5, v13

    .line 136
    .line 137
    sget-object v13, Lj$/time/ZoneOffset;->UTC:Lj$/time/ZoneOffset;

    .line 138
    .line 139
    invoke-static {v7, v8, v3, v13}, Lj$/time/LocalDateTime;->j0(JILj$/time/ZoneOffset;)Lj$/time/LocalDateTime;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual/range {p2 .. p2}, Ljava/lang/StringBuilder;->length()I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v7}, Lj$/time/LocalDateTime;->getSecond()I

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    if-nez v13, :cond_5

    .line 155
    .line 156
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    :cond_5
    const-wide/16 v13, 0x0

    .line 160
    .line 161
    cmp-long v4, v9, v13

    .line 162
    .line 163
    if-gez v4, :cond_8

    .line 164
    .line 165
    invoke-virtual {v7}, Lj$/time/LocalDateTime;->getYear()I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    const/16 v7, -0x2710

    .line 170
    .line 171
    if-ne v4, v7, :cond_6

    .line 172
    .line 173
    add-int/lit8 v4, v8, 0x2

    .line 174
    .line 175
    sub-long/2addr v9, v11

    .line 176
    invoke-static {v9, v10}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-virtual {v0, v8, v4, v5}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_6
    cmp-long v4, v5, v13

    .line 185
    .line 186
    if-nez v4, :cond_7

    .line 187
    .line 188
    invoke-virtual {v0, v8, v9, v10}, Ljava/lang/StringBuilder;->insert(IJ)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_7
    add-int/2addr v8, v2

    .line 193
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(J)J

    .line 194
    .line 195
    .line 196
    move-result-wide v4

    .line 197
    invoke-virtual {v0, v8, v4, v5}, Ljava/lang/StringBuilder;->insert(IJ)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    :cond_8
    :goto_2
    if-gtz v1, :cond_9

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_9
    const/16 v4, 0x2e

    .line 204
    .line 205
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const v4, 0x5f5e100

    .line 209
    .line 210
    .line 211
    :goto_3
    if-gtz v1, :cond_b

    .line 212
    .line 213
    rem-int/lit8 v5, v3, 0x3

    .line 214
    .line 215
    if-nez v5, :cond_b

    .line 216
    .line 217
    const/4 v5, -0x2

    .line 218
    if-ge v3, v5, :cond_a

    .line 219
    .line 220
    goto :goto_5

    .line 221
    :cond_a
    :goto_4
    const/16 v1, 0x5a

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    return v2

    .line 227
    :cond_b
    :goto_5
    div-int v5, v1, v4

    .line 228
    .line 229
    add-int/lit8 v6, v5, 0x30

    .line 230
    .line 231
    int-to-char v6, v6

    .line 232
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    mul-int v5, v5, v4

    .line 236
    .line 237
    sub-int/2addr v1, v5

    .line 238
    div-int/lit8 v4, v4, 0xa

    .line 239
    .line 240
    add-int/lit8 v3, v3, 0x1

    .line 241
    .line 242
    goto :goto_3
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
.end method

.method public final r(Lj$/time/format/w;Ljava/lang/CharSequence;I)I
    .locals 19

    .line 1
    move/from16 v6, p3

    .line 2
    .line 3
    new-instance v0, Lj$/time/format/v;

    .line 4
    .line 5
    invoke-direct {v0}, Lj$/time/format/v;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lj$/time/format/DateTimeFormatter;->g:Lj$/time/format/DateTimeFormatter;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lj$/time/format/v;->a(Lj$/time/format/DateTimeFormatter;)V

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x54

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lj$/time/format/v;->e(C)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lj$/time/temporal/a;->HOUR_OF_DAY:Lj$/time/temporal/a;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-virtual {v0, v1, v2}, Lj$/time/format/v;->o(Lj$/time/temporal/o;I)V

    .line 22
    .line 23
    .line 24
    const/16 v3, 0x3a

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Lj$/time/format/v;->e(C)V

    .line 27
    .line 28
    .line 29
    sget-object v4, Lj$/time/temporal/a;->MINUTE_OF_HOUR:Lj$/time/temporal/a;

    .line 30
    .line 31
    invoke-virtual {v0, v4, v2}, Lj$/time/format/v;->o(Lj$/time/temporal/o;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v3}, Lj$/time/format/v;->e(C)V

    .line 35
    .line 36
    .line 37
    sget-object v3, Lj$/time/temporal/a;->SECOND_OF_MINUTE:Lj$/time/temporal/a;

    .line 38
    .line 39
    invoke-virtual {v0, v3, v2}, Lj$/time/format/v;->o(Lj$/time/temporal/o;I)V

    .line 40
    .line 41
    .line 42
    sget-object v7, Lj$/time/temporal/a;->NANO_OF_SECOND:Lj$/time/temporal/a;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    const/16 v5, 0x9

    .line 46
    .line 47
    const/4 v8, 0x1

    .line 48
    invoke-virtual {v0, v7, v2, v5, v8}, Lj$/time/format/v;->b(Lj$/time/temporal/a;IIZ)V

    .line 49
    .line 50
    .line 51
    const/16 v5, 0x5a

    .line 52
    .line 53
    invoke-virtual {v0, v5}, Lj$/time/format/v;->e(C)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lj$/time/format/v;->x()Lj$/time/format/DateTimeFormatter;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lj$/time/format/DateTimeFormatter;->g()Lj$/time/format/e;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual/range {p1 .. p1}, Lj$/time/format/w;->d()Lj$/time/format/w;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    move-object/from16 v9, p2

    .line 69
    .line 70
    invoke-virtual {v0, v5, v9, v6}, Lj$/time/format/e;->r(Lj$/time/format/w;Ljava/lang/CharSequence;I)I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-gez v9, :cond_0

    .line 75
    .line 76
    return v9

    .line 77
    :cond_0
    sget-object v0, Lj$/time/temporal/a;->YEAR:Lj$/time/temporal/a;

    .line 78
    .line 79
    invoke-virtual {v5, v0}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v10

    .line 87
    sget-object v0, Lj$/time/temporal/a;->MONTH_OF_YEAR:Lj$/time/temporal/a;

    .line 88
    .line 89
    invoke-virtual {v5, v0}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v13

    .line 97
    sget-object v0, Lj$/time/temporal/a;->DAY_OF_MONTH:Lj$/time/temporal/a;

    .line 98
    .line 99
    invoke-virtual {v5, v0}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v14

    .line 107
    invoke-virtual {v5, v1}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {v5, v4}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-virtual {v5, v3}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v5, v7}, Lj$/time/format/w;->j(Lj$/time/temporal/a;)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    if-eqz v3, :cond_1

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/Long;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    goto :goto_0

    .line 138
    :cond_1
    const/4 v3, 0x0

    .line 139
    :goto_0
    if-eqz v4, :cond_2

    .line 140
    .line 141
    invoke-virtual {v4}, Ljava/lang/Long;->intValue()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    move v5, v4

    .line 146
    goto :goto_1

    .line 147
    :cond_2
    const/4 v5, 0x0

    .line 148
    :goto_1
    const/16 v4, 0x18

    .line 149
    .line 150
    if-ne v0, v4, :cond_3

    .line 151
    .line 152
    if-nez v1, :cond_3

    .line 153
    .line 154
    if-nez v3, :cond_3

    .line 155
    .line 156
    if-nez v5, :cond_3

    .line 157
    .line 158
    move/from16 v17, v3

    .line 159
    .line 160
    const/4 v2, 0x1

    .line 161
    const/4 v15, 0x0

    .line 162
    goto :goto_2

    .line 163
    :cond_3
    const/16 v4, 0x17

    .line 164
    .line 165
    if-ne v0, v4, :cond_4

    .line 166
    .line 167
    const/16 v4, 0x3b

    .line 168
    .line 169
    if-ne v1, v4, :cond_4

    .line 170
    .line 171
    const/16 v8, 0x3c

    .line 172
    .line 173
    if-ne v3, v8, :cond_4

    .line 174
    .line 175
    invoke-virtual/range {p1 .. p1}, Lj$/time/format/w;->p()V

    .line 176
    .line 177
    .line 178
    move v15, v0

    .line 179
    const/16 v17, 0x3b

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_4
    move v15, v0

    .line 183
    move/from16 v17, v3

    .line 184
    .line 185
    :goto_2
    long-to-int v0, v10

    .line 186
    rem-int/lit16 v12, v0, 0x2710

    .line 187
    .line 188
    const/16 v18, 0x0

    .line 189
    .line 190
    move/from16 v16, v1

    .line 191
    .line 192
    :try_start_0
    invoke-static/range {v12 .. v18}, Lj$/time/LocalDateTime;->of(IIIIIII)Lj$/time/LocalDateTime;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    int-to-long v1, v2

    .line 197
    invoke-virtual {v0, v1, v2}, Lj$/time/LocalDateTime;->l0(J)Lj$/time/LocalDateTime;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    sget-object v1, Lj$/time/ZoneOffset;->UTC:Lj$/time/ZoneOffset;

    .line 202
    .line 203
    invoke-static {v0, v1}, Lj$/time/chrono/h;->n(Lj$/time/chrono/d;Lj$/time/ZoneOffset;)J

    .line 204
    .line 205
    .line 206
    move-result-wide v0

    .line 207
    const-wide/16 v2, 0x2710

    .line 208
    .line 209
    div-long/2addr v10, v2

    .line 210
    const-wide v2, 0x497968bd80L

    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    invoke-static {v10, v11, v2, v3}, Lj$/nio/channels/c;->l(JJ)J

    .line 216
    .line 217
    .line 218
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 219
    add-long/2addr v2, v0

    .line 220
    sget-object v1, Lj$/time/temporal/a;->INSTANT_SECONDS:Lj$/time/temporal/a;

    .line 221
    .line 222
    move-object/from16 v0, p1

    .line 223
    .line 224
    move/from16 v4, p3

    .line 225
    .line 226
    move v8, v5

    .line 227
    move v5, v9

    .line 228
    invoke-virtual/range {v0 .. v5}, Lj$/time/format/w;->o(Lj$/time/temporal/o;JII)I

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    int-to-long v2, v8

    .line 233
    move-object v1, v7

    .line 234
    invoke-virtual/range {v0 .. v5}, Lj$/time/format/w;->o(Lj$/time/temporal/o;JII)I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    return v0

    .line 239
    :catch_0
    not-int v0, v6

    .line 240
    return v0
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Instant()"

    .line 2
    .line 3
    return-object v0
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
.end method
