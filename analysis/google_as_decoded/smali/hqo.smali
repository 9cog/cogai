.class public final Lhqo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:J

.field final synthetic b:J

.field final synthetic c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;


# direct methods
.method public constructor <init>(Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;JJ)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lhqo;->a:J

    .line 2
    .line 3
    iput-wide p4, p0, Lhqo;->b:J

    .line 4
    .line 5
    iput-object p1, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Lmzg;->a:Lmzg;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lmze;->a:Lmze;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 18
    .line 19
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lmns;->o()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 29
    .line 30
    check-cast v3, Lmze;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget v4, v3, Lmze;->b:I

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    or-int/2addr v4, v5

    .line 39
    iput v4, v3, Lmze;->b:I

    .line 40
    .line 41
    iput-object v2, v3, Lmze;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 44
    .line 45
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0}, Lmns;->o()V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 55
    .line 56
    check-cast v2, Lmzg;

    .line 57
    .line 58
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lmze;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iput-object v1, v2, Lmzg;->c:Ljava/lang/Object;

    .line 68
    .line 69
    iput v5, v2, Lmzg;->b:I

    .line 70
    .line 71
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lmzg;

    .line 76
    .line 77
    iget-object v1, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 78
    .line 79
    iget-object v1, v1, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 86
    .line 87
    .line 88
    :try_start_0
    iget-object v2, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 89
    .line 90
    iget-boolean v1, v2, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->c:Z

    .line 91
    .line 92
    if-nez v1, :cond_2

    .line 93
    .line 94
    iget-wide v3, p0, Lhqo;->a:J

    .line 95
    .line 96
    iget-wide v5, p0, Lhqo;->b:J

    .line 97
    .line 98
    invoke-virtual {v0}, Lmmh;->toByteArray()[B

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual/range {v2 .. v7}, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->nativeHandleDataResponse(JJ[B)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    sget-object v0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->a:Llob;

    .line 107
    .line 108
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Llnz;

    .line 113
    .line 114
    const-string v1, "com/google/android/libraries/assistant/soda/data/SodaDataProviderJni$1"

    .line 115
    .line 116
    const-string v2, "onFailure"

    .line 117
    .line 118
    const-string v3, "SodaDataProviderJni.java"

    .line 119
    .line 120
    const/16 v4, 0x3e

    .line 121
    .line 122
    invoke-interface {v0, v1, v2, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Llnz;

    .line 127
    .line 128
    const-string v1, "Ignoring failed DataResponse because SODA has shut down. Failure reason: %s"

    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-interface {v0, v1, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    :goto_0
    iget-object p0, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 138
    .line 139
    iget-object p0, p0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 140
    .line 141
    invoke-interface {p0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-interface {p0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :catchall_0
    move-exception p1

    .line 150
    iget-object p0, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 151
    .line 152
    iget-object p0, p0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 153
    .line 154
    invoke-interface {p0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-interface {p0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 159
    .line 160
    .line 161
    throw p1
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lmzg;

    .line 2
    .line 3
    iget-object v0, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v1, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 15
    .line 16
    iget-boolean v0, v1, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->c:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-wide v2, p0, Lhqo;->a:J

    .line 21
    .line 22
    iget-wide v4, p0, Lhqo;->b:J

    .line 23
    .line 24
    invoke-virtual {p1}, Lmmh;->toByteArray()[B

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual/range {v1 .. v6}, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->nativeHandleDataResponse(JJ[B)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object p1, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->a:Llob;

    .line 33
    .line 34
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Llnz;

    .line 39
    .line 40
    const-string v0, "com/google/android/libraries/assistant/soda/data/SodaDataProviderJni$1"

    .line 41
    .line 42
    const-string v1, "onSuccess"

    .line 43
    .line 44
    const-string v2, "SodaDataProviderJni.java"

    .line 45
    .line 46
    const/16 v3, 0x2c

    .line 47
    .line 48
    invoke-interface {p1, v0, v1, v3, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Llnz;

    .line 53
    .line 54
    const-string v0, "Ignoring DataResponse because SODA has shut down."

    .line 55
    .line 56
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    :goto_0
    iget-object p0, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 60
    .line 61
    iget-object p0, p0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 62
    .line 63
    invoke-interface {p0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    iget-object p0, p0, Lhqo;->c:Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;

    .line 73
    .line 74
    iget-object p0, p0, Lcom/google/android/libraries/assistant/soda/data/SodaDataProviderJni;->b:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 75
    .line 76
    invoke-interface {p0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {p0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 81
    .line 82
    .line 83
    throw p1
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
