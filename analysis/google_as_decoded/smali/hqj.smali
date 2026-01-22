.class public final Lhqj;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llgq;

.field public static final b:Llgq;

.field private static final c:Ljava/util/concurrent/atomic/AtomicReference;

.field private static final d:Llob;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lhqj;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    const-string v0, "com/google/android/libraries/assistant/soda/SodaJniLoader"

    .line 11
    .line 12
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lhqj;->d:Llob;

    .line 17
    .line 18
    const-string v0, "dps_soda_jni"

    .line 19
    .line 20
    const-string v1, "dps_soda_dev_jni"

    .line 21
    .line 22
    const-string v2, "dps_soda_pixel_s_jni"

    .line 23
    .line 24
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v15

    .line 28
    const-string v13, "soda_langid_jni"

    .line 29
    .line 30
    const-string v14, "soda_jni_waveform_aec"

    .line 31
    .line 32
    const-string v3, "google_speech_jni"

    .line 33
    .line 34
    const-string v4, "google_speech_with_aec_jni"

    .line 35
    .line 36
    const-string v5, "google_speech_sbg_jni"

    .line 37
    .line 38
    const-string v6, "soda_dev_jni"

    .line 39
    .line 40
    const-string v7, "soda_jni"

    .line 41
    .line 42
    const-string v8, "soda_jni_init_google"

    .line 43
    .line 44
    const-string v9, "soda_jni_wearos"

    .line 45
    .line 46
    const-string v10, "soda_jni_wearos_init_google"

    .line 47
    .line 48
    const-string v11, "soda_with_benchmark_jni"

    .line 49
    .line 50
    const-string v12, "soda_euphonia_jni"

    .line 51
    .line 52
    invoke-static/range {v3 .. v15}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Lhqj;->a:Llgq;

    .line 57
    .line 58
    const-string v0, "soda_jni_no_terse"

    .line 59
    .line 60
    const-string v1, "soda_jni_no_terse_init_google"

    .line 61
    .line 62
    invoke-static {v0, v1}, Llgq;->n(Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lhqj;->b:Llgq;

    .line 67
    .line 68
    return-void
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

.method public static a(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lhqj;->c(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lhqj;->d(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lhqj;->d:Llob;

    .line 14
    .line 15
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Llnz;

    .line 20
    .line 21
    const-string v0, "loadNativeLibrary"

    .line 22
    .line 23
    const/16 v1, 0x50

    .line 24
    .line 25
    const-string v2, "com/google/android/libraries/assistant/soda/SodaJniLoader"

    .line 26
    .line 27
    const-string v3, "SodaJniLoader.java"

    .line 28
    .line 29
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llnz;

    .line 34
    .line 35
    const-string v0, "Unable to load any SODA native library"

    .line 36
    .line 37
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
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

.method private static b(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lhqj;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "checkLoadedLibrary"

    .line 14
    .line 15
    const-string v3, "com/google/android/libraries/assistant/soda/SodaJniLoader"

    .line 16
    .line 17
    const-string v4, "SodaJniLoader.java"

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object p0, Lhqj;->d:Llob;

    .line 29
    .line 30
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Llnz;

    .line 35
    .line 36
    const/16 v1, 0x82

    .line 37
    .line 38
    invoke-interface {p0, v3, v2, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Llnz;

    .line 43
    .line 44
    const-string v1, "Different native libraries are loaded for the same process. Previously loaded: %s, currently loaded: %s. This may cause unexpected results. See go/odr-violations."

    .line 45
    .line 46
    invoke-interface {p0, v1, v0, p1}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    :goto_0
    sget-object v0, Lhqj;->d:Llob;

    .line 51
    .line 52
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Llnz;

    .line 57
    .line 58
    const/16 v1, 0x80

    .line 59
    .line 60
    invoke-interface {v0, v3, v2, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llnz;

    .line 65
    .line 66
    const-string v1, "Loaded SODA %s native library: %s"

    .line 67
    .line 68
    invoke-interface {v0, v1, p0, p1}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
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

.method private static c(Landroid/content/Context;)Z
    .locals 7

    .line 1
    sget-object v0, Lhqj;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    sget-object v1, Lhqj;->a:Llgq;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p0, Lhqj;->d:Llob;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llnz;

    .line 32
    .line 33
    const-string v1, "attemptToLoadFullNativeLibrary"

    .line 34
    .line 35
    const/16 v3, 0x57

    .line 36
    .line 37
    const-string v4, "com/google/android/libraries/assistant/soda/SodaJniLoader"

    .line 38
    .line 39
    const-string v5, "SodaJniLoader.java"

    .line 40
    .line 41
    invoke-interface {p0, v4, v1, v3, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llnz;

    .line 46
    .line 47
    const-string v1, "Loaded SODA Full native library: %s previously; skipping new attempt."

    .line 48
    .line 49
    invoke-interface {p0, v1, v0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return v2

    .line 53
    :cond_1
    :goto_0
    sget-object v0, Lhqj;->a:Llgq;

    .line 54
    .line 55
    move-object v1, v0

    .line 56
    check-cast v1, Llmc;

    .line 57
    .line 58
    iget v1, v1, Llmc;->c:I

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    move v4, v3

    .line 62
    :goto_1
    if-ge v4, v1, :cond_2

    .line 63
    .line 64
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Ljava/lang/String;

    .line 69
    .line 70
    :try_start_0
    invoke-static {p0, v5}, Lwp;->l(Landroid/content/Context;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v6, "Full"

    .line 74
    .line 75
    invoke-static {v6, v5}, Lhqj;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lbjh; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    return v2

    .line 79
    :catch_0
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    return v3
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
.end method

.method private static d(Landroid/content/Context;)Z
    .locals 7

    .line 1
    sget-object v0, Lhqj;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    sget-object v1, Lhqj;->b:Llgq;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p0, Lhqj;->d:Llob;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llnz;

    .line 32
    .line 33
    const-string v1, "attemptToLoadHotwordNativeLibrary"

    .line 34
    .line 35
    const/16 v3, 0x6b

    .line 36
    .line 37
    const-string v4, "com/google/android/libraries/assistant/soda/SodaJniLoader"

    .line 38
    .line 39
    const-string v5, "SodaJniLoader.java"

    .line 40
    .line 41
    invoke-interface {p0, v4, v1, v3, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llnz;

    .line 46
    .line 47
    const-string v1, "Loaded SODA Hotword native library: %s previously; skipping new attempt."

    .line 48
    .line 49
    invoke-interface {p0, v1, v0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return v2

    .line 53
    :cond_1
    :goto_0
    sget-object v0, Lhqj;->b:Llgq;

    .line 54
    .line 55
    move-object v1, v0

    .line 56
    check-cast v1, Llmc;

    .line 57
    .line 58
    iget v1, v1, Llmc;->c:I

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    move v4, v3

    .line 62
    :goto_1
    if-ge v4, v1, :cond_2

    .line 63
    .line 64
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Ljava/lang/String;

    .line 69
    .line 70
    :try_start_0
    invoke-static {p0, v5}, Lwp;->l(Landroid/content/Context;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v6, "Hotword"

    .line 74
    .line 75
    invoke-static {v6, v5}, Lhqj;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lbjh; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    return v2

    .line 79
    :catch_0
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    return v3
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
.end method
