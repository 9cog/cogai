.class final Lemd;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:I

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:J

.field final synthetic d:Leln;

.field final synthetic e:Lelp;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lelp;ILjava/lang/String;JLeln;Loei;I)V
    .locals 0

    .line 1
    iput p8, p0, Lemd;->f:I

    iput-object p1, p0, Lemd;->e:Lelp;

    iput p2, p0, Lemd;->a:I

    iput-object p3, p0, Lemd;->b:Ljava/lang/String;

    iput-wide p4, p0, Lemd;->c:J

    iput-object p6, p0, Lemd;->d:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lelp;ILjava/lang/String;JLeln;Loei;I[B)V
    .locals 0

    .line 2
    iput p8, p0, Lemd;->f:I

    iput-object p1, p0, Lemd;->e:Lelp;

    iput p2, p0, Lemd;->a:I

    iput-object p3, p0, Lemd;->b:Ljava/lang/String;

    iput-wide p4, p0, Lemd;->c:J

    iput-object p6, p0, Lemd;->d:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lemd;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Lemd;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lemd;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Lemd;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lemd;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lemd;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget p1, Leme;->a:I

    .line 9
    .line 10
    iget-wide v0, p0, Lemd;->c:J

    .line 11
    .line 12
    iget-object p1, p0, Lemd;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget v2, p0, Lemd;->a:I

    .line 15
    .line 16
    new-instance v3, Lelt;

    .line 17
    .line 18
    invoke-direct {v3, v2, p1, v0, v1}, Lelt;-><init>(ILjava/lang/String;J)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lemd;->d:Leln;

    .line 22
    .line 23
    iget-object p0, p0, Lemd;->e:Lelp;

    .line 24
    .line 25
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 26
    .line 27
    invoke-static {p0, v3, p1}, Leme;->a(Lftc;Lelw;Leln;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Locn;->a:Locn;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget p1, Leme;->a:I

    .line 37
    .line 38
    iget-wide v0, p0, Lemd;->c:J

    .line 39
    .line 40
    iget-object p1, p0, Lemd;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget v2, p0, Lemd;->a:I

    .line 43
    .line 44
    new-instance v3, Lelt;

    .line 45
    .line 46
    invoke-direct {v3, v2, p1, v0, v1}, Lelt;-><init>(ILjava/lang/String;J)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lemd;->d:Leln;

    .line 50
    .line 51
    iget-object p0, p0, Lemd;->e:Lelp;

    .line 52
    .line 53
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 54
    .line 55
    invoke-static {p0, v3, p1}, Leme;->b(Lftc;Lelw;Leln;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lemd;->f:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lemd;

    .line 8
    .line 9
    iget-object v3, v0, Lemd;->e:Lelp;

    .line 10
    .line 11
    iget v4, v0, Lemd;->a:I

    .line 12
    .line 13
    iget-object v5, v0, Lemd;->b:Ljava/lang/String;

    .line 14
    .line 15
    iget-wide v6, v0, Lemd;->c:J

    .line 16
    .line 17
    iget-object v8, v0, Lemd;->d:Leln;

    .line 18
    .line 19
    const/4 v10, 0x1

    .line 20
    const/4 v11, 0x0

    .line 21
    move-object v2, v1

    .line 22
    move-object/from16 v9, p2

    .line 23
    .line 24
    invoke-direct/range {v2 .. v11}, Lemd;-><init>(Lelp;ILjava/lang/String;JLeln;Loei;I[B)V

    .line 25
    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_0
    new-instance v1, Lemd;

    .line 29
    .line 30
    iget-object v13, v0, Lemd;->e:Lelp;

    .line 31
    .line 32
    iget v14, v0, Lemd;->a:I

    .line 33
    .line 34
    iget-object v15, v0, Lemd;->b:Ljava/lang/String;

    .line 35
    .line 36
    iget-wide v2, v0, Lemd;->c:J

    .line 37
    .line 38
    iget-object v0, v0, Lemd;->d:Leln;

    .line 39
    .line 40
    const/16 v20, 0x0

    .line 41
    .line 42
    move-object v12, v1

    .line 43
    move-wide/from16 v16, v2

    .line 44
    .line 45
    move-object/from16 v18, v0

    .line 46
    .line 47
    move-object/from16 v19, p2

    .line 48
    .line 49
    invoke-direct/range {v12 .. v20}, Lemd;-><init>(Lelp;ILjava/lang/String;JLeln;Loei;I)V

    .line 50
    .line 51
    .line 52
    return-object v1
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
