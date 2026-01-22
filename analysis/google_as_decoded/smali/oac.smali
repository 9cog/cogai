.class final Loac;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozi;


# instance fields
.field a:I

.field b:B

.field c:I

.field d:I

.field e:S

.field private final f:Loyl;


# direct methods
.method public constructor <init>(Loyl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loac;->f:Loyl;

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


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Loac;->f:Loyl;

    .line 2
    .line 3
    invoke-interface {p0}, Loyl;->a()Lozk;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final b(Loyj;J)J
    .locals 7

    .line 1
    :goto_0
    iget p2, p0, Loac;->d:I

    .line 2
    .line 3
    const-wide/16 v0, -0x1

    .line 4
    .line 5
    if-nez p2, :cond_4

    .line 6
    .line 7
    iget-object p2, p0, Loac;->f:Loyl;

    .line 8
    .line 9
    iget-short p3, p0, Loac;->e:S

    .line 10
    .line 11
    int-to-long v2, p3

    .line 12
    invoke-interface {p2, v2, v3}, Loyl;->y(J)V

    .line 13
    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    iput-short p2, p0, Loac;->e:S

    .line 17
    .line 18
    iget-byte p3, p0, Loac;->b:B

    .line 19
    .line 20
    and-int/lit8 p3, p3, 0x4

    .line 21
    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :cond_0
    iget p3, p0, Loac;->c:I

    .line 27
    .line 28
    iget-object v0, p0, Loac;->f:Loyl;

    .line 29
    .line 30
    invoke-static {v0}, Loag;->b(Loyl;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Loac;->d:I

    .line 35
    .line 36
    iput v0, p0, Loac;->a:I

    .line 37
    .line 38
    iget-object v0, p0, Loac;->f:Loyl;

    .line 39
    .line 40
    invoke-interface {v0}, Loyl;->d()B

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    and-int/lit16 v0, v0, 0xff

    .line 45
    .line 46
    iget-object v1, p0, Loac;->f:Loyl;

    .line 47
    .line 48
    invoke-interface {v1}, Loyl;->d()B

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    and-int/lit16 v1, v1, 0xff

    .line 53
    .line 54
    int-to-byte v1, v1

    .line 55
    iput-byte v1, p0, Loac;->b:B

    .line 56
    .line 57
    sget-object v1, Loag;->a:Ljava/util/logging/Logger;

    .line 58
    .line 59
    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    int-to-byte v0, v0

    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    sget-object v1, Loag;->a:Ljava/util/logging/Logger;

    .line 69
    .line 70
    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 71
    .line 72
    iget v3, p0, Loac;->c:I

    .line 73
    .line 74
    iget v4, p0, Loac;->a:I

    .line 75
    .line 76
    iget-byte v5, p0, Loac;->b:B

    .line 77
    .line 78
    const/4 v6, 0x1

    .line 79
    invoke-static {v6, v3, v4, v0, v5}, Load;->a(ZIIBB)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    const-string v4, "io.grpc.okhttp.internal.framed.Http2$ContinuationSource"

    .line 84
    .line 85
    const-string v5, "readContinuationHeader"

    .line 86
    .line 87
    invoke-virtual {v1, v2, v4, v5, v3}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v1, p0, Loac;->f:Loyl;

    .line 91
    .line 92
    invoke-interface {v1}, Loyl;->f()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const v2, 0x7fffffff

    .line 97
    .line 98
    .line 99
    and-int/2addr v1, v2

    .line 100
    iput v1, p0, Loac;->c:I

    .line 101
    .line 102
    const/16 v2, 0x9

    .line 103
    .line 104
    if-ne v0, v2, :cond_3

    .line 105
    .line 106
    if-ne v1, p3, :cond_2

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-array p0, p2, [Ljava/lang/Object;

    .line 110
    .line 111
    const-string p1, "TYPE_CONTINUATION streamId changed"

    .line 112
    .line 113
    invoke-static {p1, p0}, Loag;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    throw p0

    .line 118
    :cond_3
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    const-string p1, "%s != TYPE_CONTINUATION"

    .line 127
    .line 128
    invoke-static {p1, p0}, Loag;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    throw p0

    .line 133
    :cond_4
    iget-object p3, p0, Loac;->f:Loyl;

    .line 134
    .line 135
    const-wide/16 v2, 0x2000

    .line 136
    .line 137
    int-to-long v4, p2

    .line 138
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 139
    .line 140
    .line 141
    move-result-wide v2

    .line 142
    invoke-interface {p3, p1, v2, v3}, Loyl;->b(Loyj;J)J

    .line 143
    .line 144
    .line 145
    move-result-wide p1

    .line 146
    cmp-long p3, p1, v0

    .line 147
    .line 148
    if-eqz p3, :cond_5

    .line 149
    .line 150
    iget p3, p0, Loac;->d:I

    .line 151
    .line 152
    long-to-int v0, p1

    .line 153
    sub-int/2addr p3, v0

    .line 154
    iput p3, p0, Loac;->d:I

    .line 155
    .line 156
    return-wide p1

    .line 157
    :cond_5
    :goto_1
    return-wide v0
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

.method public final close()V
    .locals 0

    .line 1
    return-void
    .line 2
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
