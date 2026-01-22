.class public Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llob;


# instance fields
.field private final b:Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportFactory;

.field private c:Lhqs;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/assistant/soda/s3client/SodaTransportSession"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->a:Llob;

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

.method public constructor <init>(Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportFactory;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->b:Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportFactory;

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
.method public final sendRequest([B)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->c:Lhqs;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lmxp;->a:Lmxp;

    .line 11
    .line 12
    invoke-static {v1, p1, v0}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lmxp;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->c:Lhqs;

    .line 19
    .line 20
    invoke-interface {p0}, Lhqs;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    sget-object p1, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->a:Llob;

    .line 26
    .line 27
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Llnz;

    .line 32
    .line 33
    invoke-interface {p1, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Llnz;

    .line 38
    .line 39
    const-string p1, "sendRequest"

    .line 40
    .line 41
    const/16 v0, 0x5c

    .line 42
    .line 43
    const-string v1, "com/google/android/libraries/assistant/soda/s3client/SodaTransportSession"

    .line 44
    .line 45
    const-string v2, "SodaTransportSession.java"

    .line 46
    .line 47
    invoke-interface {p0, v1, p1, v0, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Llnz;

    .line 52
    .line 53
    const-string p1, "S3Request parsing failed."

    .line 54
    .line 55
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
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

.method public final start(J[B)Z
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    :try_start_0
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v0, Lnah;->a:Lnah;

    .line 13
    .line 14
    invoke-static {v0, p3, p1}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lnah;

    .line 19
    .line 20
    iget-object p1, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->b:Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportFactory;

    .line 21
    .line 22
    invoke-interface {p1}, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportFactory;->a()Lhqs;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->c:Lhqs;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-interface {p1}, Lhqs;->c()Z

    .line 31
    .line 32
    .line 33
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return p0

    .line 35
    :cond_0
    return p2

    .line 36
    :catch_0
    move-exception p0

    .line 37
    sget-object p1, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->a:Llob;

    .line 38
    .line 39
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Llnz;

    .line 44
    .line 45
    invoke-interface {p1, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Llnz;

    .line 50
    .line 51
    const-string p1, "start"

    .line 52
    .line 53
    const/16 p3, 0x4d

    .line 54
    .line 55
    const-string v0, "com/google/android/libraries/assistant/soda/s3client/SodaTransportSession"

    .line 56
    .line 57
    const-string v1, "SodaTransportSession.java"

    .line 58
    .line 59
    invoke-interface {p0, v0, p1, p3, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llnz;

    .line 64
    .line 65
    const-string p1, "SodaS3TransportConfig parsing failed."

    .line 66
    .line 67
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return p2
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

.method public final stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->c:Lhqs;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Lhqs;->a()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/google/android/libraries/assistant/soda/s3client/SodaTransportSession;->c:Lhqs;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
