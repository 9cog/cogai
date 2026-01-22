.class public final Lnmg;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Lnit;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lnmf;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2}, Lnmf;-><init>(Landroid/os/Parcelable$Creator;Z)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lnmg;->a:Lnit;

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

.method public static a(Landroid/os/Parcel;Lnfs;)Lniy;
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p0, Lniy;

    .line 8
    .line 9
    invoke-direct {p0}, Lniy;-><init>()V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    add-int v1, v0, v0

    .line 14
    .line 15
    new-array v1, v1, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    move v4, v3

    .line 20
    :goto_0
    if-ge v2, v0, :cond_6

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    add-int/lit8 v3, v3, 0x4

    .line 27
    .line 28
    invoke-static {p0, v5, v3}, Lnmg;->c(Landroid/os/Parcel;II)[B

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    add-int/2addr v3, v5

    .line 33
    add-int v5, v2, v2

    .line 34
    .line 35
    aput-object v6, v1, v5

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    add-int/lit8 v3, v3, 0x4

    .line 42
    .line 43
    const/4 v7, -0x1

    .line 44
    if-ne v6, v7, :cond_4

    .line 45
    .line 46
    sget-object v6, Lnlp;->h:Lnfr;

    .line 47
    .line 48
    invoke-virtual {p1, v6}, Lnfs;->a(Lnfr;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, Lnkv;

    .line 53
    .line 54
    iget-boolean v7, v6, Lnkv;->b:Z

    .line 55
    .line 56
    if-eqz v7, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    :try_start_0
    const-class v8, Lnmg;

    .line 63
    .line 64
    invoke-virtual {v8}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {p0, v8}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    if-eqz v8, :cond_2

    .line 73
    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    sget-object v9, Lnmg;->a:Lnit;

    .line 77
    .line 78
    sget-object v10, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 79
    .line 80
    new-instance v10, Lmam;

    .line 81
    .line 82
    invoke-direct {v10, v9, v8}, Lmam;-><init>(Lnit;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    aput-object v10, v1, v5
    :try_end_0
    .catch Landroid/util/AndroidRuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    sub-int/2addr v5, v7

    .line 92
    add-int/2addr v4, v5

    .line 93
    iget v5, v6, Lnkv;->c:I

    .line 94
    .line 95
    const v5, 0x8000

    .line 96
    .line 97
    .line 98
    if-gt v4, v5, :cond_1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    sget-object p0, Lnkf;->g:Lnkf;

    .line 102
    .line 103
    const-string p1, "Inbound Parcelables too large according to policy (see InboundParcelablePolicy)"

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    new-instance p1, Lnkg;

    .line 110
    .line 111
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :cond_2
    :try_start_1
    sget-object p0, Lnkf;->j:Lnkf;

    .line 116
    .line 117
    const-string p1, "Read null parcelable in metadata"

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance p1, Lnkg;

    .line 124
    .line 125
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 126
    .line 127
    .line 128
    throw p1
    :try_end_1
    .catch Landroid/util/AndroidRuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 129
    :catch_0
    move-exception p0

    .line 130
    sget-object p1, Lnkf;->j:Lnkf;

    .line 131
    .line 132
    invoke-virtual {p1, p0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    const-string p1, "Failure reading parcelable in metadata"

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    new-instance p1, Lnkg;

    .line 143
    .line 144
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_3
    sget-object p0, Lnkf;->f:Lnkf;

    .line 149
    .line 150
    const-string p1, "Parcelable metadata values not allowed"

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance p1, Lnkg;

    .line 157
    .line 158
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :cond_4
    if-ltz v6, :cond_5

    .line 163
    .line 164
    add-int/lit8 v5, v5, 0x1

    .line 165
    .line 166
    invoke-static {p0, v6, v3}, Lnmg;->c(Landroid/os/Parcel;II)[B

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    add-int/2addr v3, v6

    .line 171
    aput-object v7, v1, v5

    .line 172
    .line 173
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_5
    sget-object p0, Lnkf;->j:Lnkf;

    .line 178
    .line 179
    const-string p1, "Unrecognized metadata sentinel"

    .line 180
    .line 181
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    new-instance p1, Lnkg;

    .line 186
    .line 187
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 188
    .line 189
    .line 190
    throw p1

    .line 191
    :cond_6
    sget-object p0, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 192
    .line 193
    new-instance p0, Lniy;

    .line 194
    .line 195
    invoke-direct {p0, v0, v1}, Lniy;-><init>(I[Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    return-object p0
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

.method public static b(Landroid/os/Parcel;Lniy;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    sget-object v1, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 5
    .line 6
    iget v1, p1, Lniy;->d:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    sget-object v2, Lnhq;->a:Ljava/nio/charset/Charset;

    .line 17
    .line 18
    invoke-virtual {p1}, Lniy;->a()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    new-array v2, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    move v3, v0

    .line 25
    :goto_1
    iget v4, p1, Lniy;->d:I

    .line 26
    .line 27
    if-ge v3, v4, :cond_3

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Lniy;->g(I)[B

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    add-int v5, v3, v3

    .line 34
    .line 35
    aput-object v4, v2, v5

    .line 36
    .line 37
    add-int/lit8 v5, v5, 0x1

    .line 38
    .line 39
    invoke-virtual {p1, v3}, Lniy;->c(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    instance-of v6, v4, [B

    .line 44
    .line 45
    if-nez v6, :cond_2

    .line 46
    .line 47
    check-cast v4, Lmam;

    .line 48
    .line 49
    invoke-virtual {v4}, Lmam;->c()Ljava/io/InputStream;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    :cond_2
    aput-object v4, v2, v5

    .line 54
    .line 55
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 59
    .line 60
    .line 61
    move p1, v0

    .line 62
    :goto_2
    if-ge p1, v1, :cond_a

    .line 63
    .line 64
    add-int v3, p1, p1

    .line 65
    .line 66
    aget-object v4, v2, v3

    .line 67
    .line 68
    check-cast v4, [B

    .line 69
    .line 70
    array-length v5, v4

    .line 71
    invoke-virtual {p0, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 75
    .line 76
    .line 77
    add-int/lit8 v3, v3, 0x1

    .line 78
    .line 79
    aget-object v3, v2, v3

    .line 80
    .line 81
    instance-of v4, v3, [B

    .line 82
    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    check-cast v3, [B

    .line 86
    .line 87
    array-length v4, v3

    .line 88
    invoke-virtual {p0, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v3}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 92
    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_4
    instance-of v4, v3, Lnmr;

    .line 96
    .line 97
    const/4 v5, -0x1

    .line 98
    if-eqz v4, :cond_5

    .line 99
    .line 100
    invoke-virtual {p0, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 101
    .line 102
    .line 103
    check-cast v3, Lnmr;

    .line 104
    .line 105
    invoke-virtual {v3, p0}, Lnmr;->a(Landroid/os/Parcel;)I

    .line 106
    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_5
    invoke-static {}, Lnlv;->b()[B

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    :try_start_0
    check-cast v3, Ljava/io/InputStream;

    .line 114
    .line 115
    move v6, v0

    .line 116
    :goto_3
    array-length v7, v4

    .line 117
    if-ge v6, v7, :cond_7

    .line 118
    .line 119
    sub-int v8, v7, v6

    .line 120
    .line 121
    invoke-virtual {v3, v4, v6, v8}, Ljava/io/InputStream;->read([BII)I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-ne v8, v5, :cond_6

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    add-int/2addr v6, v8

    .line 129
    goto :goto_3

    .line 130
    :cond_7
    :goto_4
    if-eq v6, v7, :cond_9

    .line 131
    .line 132
    invoke-virtual {p0, v6}, Landroid/os/Parcel;->writeInt(I)V

    .line 133
    .line 134
    .line 135
    if-lez v6, :cond_8

    .line 136
    .line 137
    invoke-virtual {p0, v4, v0, v6}, Landroid/os/Parcel;->writeByteArray([BII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    .line 139
    .line 140
    :cond_8
    invoke-static {v4}, Lnlv;->a([B)V

    .line 141
    .line 142
    .line 143
    :goto_5
    add-int/lit8 p1, p1, 0x1

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_9
    :try_start_1
    sget-object p0, Lnkf;->g:Lnkf;

    .line 147
    .line 148
    const-string p1, "Metadata value too large"

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    new-instance p1, Lnkg;

    .line 155
    .line 156
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 157
    .line 158
    .line 159
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 160
    :catchall_0
    move-exception p0

    .line 161
    invoke-static {v4}, Lnlv;->a([B)V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_a
    return-void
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

.method private static c(Landroid/os/Parcel;II)[B
    .locals 1

    .line 1
    add-int/2addr p2, p1

    .line 2
    const/16 v0, 0x2000

    .line 3
    .line 4
    if-gt p2, v0, :cond_1

    .line 5
    .line 6
    new-array p2, p1, [B

    .line 7
    .line 8
    if-lez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Landroid/os/Parcel;->readByteArray([B)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object p2

    .line 14
    :cond_1
    sget-object p0, Lnkf;->g:Lnkf;

    .line 15
    .line 16
    const-string p1, "Metadata too large"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, Lnkg;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Lnkg;-><init>(Lnkf;)V

    .line 25
    .line 26
    .line 27
    throw p1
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
