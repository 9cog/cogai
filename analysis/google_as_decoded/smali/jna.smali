.class public final Ljna;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llob;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljna;->a:Llob;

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

.method public static a(Lmdc;)Llgy;
    .locals 7

    .line 1
    sget-object v0, Llmh;->a:Llgy;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lmdc;->j:Lmoo;

    .line 4
    .line 5
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljmu;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, v3}, Ljmu;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v4, Ljmu;

    .line 16
    .line 17
    const/4 v5, 0x2

    .line 18
    invoke-direct {v4, v5}, Ljmu;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v5, Ljmv;

    .line 22
    .line 23
    invoke-direct {v5}, Ljmv;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {v2, v4, v5}, Lled;->b(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;)Lj$/util/stream/Collector;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Llgy;

    .line 35
    .line 36
    new-instance v2, Lmon;

    .line 37
    .line 38
    iget-object v4, p0, Lmdc;->k:Lmpf;

    .line 39
    .line 40
    sget-object v5, Lmdc;->l:Lmoj;

    .line 41
    .line 42
    invoke-direct {v2, v4, v5}, Lmon;-><init>(Ljava/util/Map;Lmoj;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v2}, Lluq;->e(Ljava/util/Map;)Lluq;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v4, Ljmw;

    .line 54
    .line 55
    invoke-direct {v4, p0, v3}, Ljmw;-><init>(Lmdc;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v4}, Lluq;->c(Ljava/util/function/Predicate;)Lluq;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    new-instance v3, Ljmx;

    .line 63
    .line 64
    invoke-direct {v3, v1, p0}, Ljmx;-><init>(Llgy;Lmdc;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v3}, Lluq;->d(Ljava/util/function/Predicate;)Lluq;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Ljmy;

    .line 72
    .line 73
    invoke-direct {v3}, Ljmy;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v4, Ljmz;

    .line 77
    .line 78
    invoke-direct {v4, v1}, Ljmz;-><init>(Llgy;)V

    .line 79
    .line 80
    .line 81
    move-object v1, v2

    .line 82
    check-cast v1, Llun;

    .line 83
    .line 84
    iget-object v1, v1, Llun;->a:Lj$/util/stream/Stream;

    .line 85
    .line 86
    new-instance v5, Llup;

    .line 87
    .line 88
    invoke-direct {v5, v2, v3}, Llup;-><init>(Lluq;Ljava/util/function/BiFunction;)V

    .line 89
    .line 90
    .line 91
    new-instance v3, Llup;

    .line 92
    .line 93
    invoke-direct {v3, v2, v4}, Llup;-><init>(Lluq;Ljava/util/function/BiFunction;)V

    .line 94
    .line 95
    .line 96
    new-instance v2, Lluq;

    .line 97
    .line 98
    invoke-direct {v2, v1, v5, v3}, Lluq;-><init>(Lj$/util/stream/Stream;Ljava/util/function/Function;Ljava/util/function/Function;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, Lluk;

    .line 102
    .line 103
    invoke-direct {v1}, Lluk;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v1}, Lluq;->j(Llue;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Llgy;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    return-object v1

    .line 113
    :catch_0
    move-exception v1

    .line 114
    sget-object v2, Ljna;->a:Llob;

    .line 115
    .line 116
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    sget-object v3, Llpi;->a:Llot;

    .line 121
    .line 122
    const-string v4, "VoiceSearchConfigUtils"

    .line 123
    .line 124
    invoke-interface {v2, v3, v4}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Llnz;

    .line 129
    .line 130
    invoke-interface {v2, v1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Llnz;

    .line 135
    .line 136
    const-string v3, "parseDomainToFeatureIndex"

    .line 137
    .line 138
    const/16 v4, 0x4b

    .line 139
    .line 140
    const-string v5, "com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils"

    .line 141
    .line 142
    const-string v6, "VoiceSearchConfigProtoUtils.java"

    .line 143
    .line 144
    invoke-interface {v2, v5, v3, v4, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    check-cast v2, Llnz;

    .line 149
    .line 150
    iget-object v3, p0, Lmdc;->d:Ljava/lang/String;

    .line 151
    .line 152
    iget p0, p0, Lmdc;->f:I

    .line 153
    .line 154
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {v1}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const-string v4, "Failed to parse domain to feature index for [%s, %d], Reason: %s"

    .line 163
    .line 164
    invoke-interface {v2, v4, v3, p0, v1}, Llnz;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    return-object v0
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public static b(Lmdc;)Llhz;
    .locals 3

    .line 1
    iget-object v0, p0, Lmdc;->k:Lmpf;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmpf;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lmon;

    .line 10
    .line 11
    iget-object v1, p0, Lmdc;->k:Lmpf;

    .line 12
    .line 13
    sget-object v2, Lmdc;->l:Lmoj;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lmon;-><init>(Ljava/util/Map;Lmoj;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Ljmw;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, p0, v2}, Ljmw;-><init>(Lmdc;I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance v0, Ljmu;

    .line 41
    .line 42
    invoke-direct {v0, v2}, Ljmu;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p0}, Lj$/util/stream/Stream;->distinct()Lj$/util/stream/Stream;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sget-object v0, Lled;->b:Lj$/util/stream/Collector;

    .line 54
    .line 55
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Llhz;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    new-instance v0, Lmoh;

    .line 63
    .line 64
    iget-object p0, p0, Lmdc;->i:Lmof;

    .line 65
    .line 66
    sget-object v1, Lmdc;->a:Lmog;

    .line 67
    .line 68
    invoke-direct {v0, p0, v1}, Lmoh;-><init>(Lmof;Lmog;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :goto_0
    return-object p0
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
.end method

.method public static c(Lmdc;)Lmdc;
    .locals 3

    .line 1
    iget v0, p0, Lmdc;->f:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lmnz;->toBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/16 v2, 0x13b2

    .line 8
    .line 9
    if-lt v0, v2, :cond_0

    .line 10
    .line 11
    sget-object v0, Lmxu;->k:Lmxu;

    .line 12
    .line 13
    invoke-static {v1, p0, v0}, Ljna;->e(Lmns;Lmdc;Lmxu;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lmxu;->j:Lmxu;

    .line 17
    .line 18
    invoke-static {v1, p0, v0}, Ljna;->e(Lmns;Lmdc;Lmxu;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/16 v2, 0xbb8

    .line 23
    .line 24
    if-lt v0, v2, :cond_1

    .line 25
    .line 26
    sget-object v0, Lmxu;->k:Lmxu;

    .line 27
    .line 28
    invoke-static {v1, p0, v0}, Ljna;->e(Lmns;Lmdc;Lmxu;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Lmdc;

    .line 36
    .line 37
    return-object p0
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
.end method

.method public static d(ILjava/lang/String;I)Z
    .locals 5

    .line 1
    invoke-static {p0}, Lmxu;->b(I)Lmxu;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ljna;->a:Llob;

    .line 8
    .line 9
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Llpi;->a:Llot;

    .line 14
    .line 15
    const-string v2, "VoiceSearchConfigUtils"

    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "isCastableToDomainId"

    .line 24
    .line 25
    const/16 v2, 0x68

    .line 26
    .line 27
    const-string v3, "com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils"

    .line 28
    .line 29
    const-string v4, "VoiceSearchConfigProtoUtils.java"

    .line 30
    .line 31
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llnz;

    .line 36
    .line 37
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v1, "Unrecognized domain ID for [%s, %d]: %d. Ignoring this domain and its associated features."

    .line 46
    .line 47
    invoke-interface {v0, v1, p1, p2, p0}, Llnz;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    return p0

    .line 52
    :cond_0
    const/4 p0, 0x1

    .line 53
    return p0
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

.method private static e(Lmns;Lmdc;Lmxu;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lmdc;->k:Lmpf;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmpf;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_3

    .line 8
    .line 9
    iget v0, p2, Lmxu;->m:I

    .line 10
    .line 11
    iget-object v1, p1, Lmdc;->k:Lmpf;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Lmpf;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    :try_start_0
    sget-object v0, Lmxu;->c:Lmxu;

    .line 24
    .line 25
    iget v0, v0, Lmxu;->m:I

    .line 26
    .line 27
    iget-object v1, p1, Lmdc;->k:Lmpf;

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    sget-object v2, Lmdc;->l:Lmoj;

    .line 40
    .line 41
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Lmoj;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lmxo;

    .line 52
    .line 53
    iget v1, p2, Lmxu;->m:I

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 59
    .line 60
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_0

    .line 65
    .line 66
    invoke-virtual {p0}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_0
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 70
    .line 71
    check-cast v2, Lmdc;

    .line 72
    .line 73
    new-instance v3, Lmon;

    .line 74
    .line 75
    iget-object v4, v2, Lmdc;->k:Lmpf;

    .line 76
    .line 77
    iget-boolean v5, v4, Lmpf;->b:Z

    .line 78
    .line 79
    if-nez v5, :cond_1

    .line 80
    .line 81
    invoke-virtual {v4}, Lmpf;->a()Lmpf;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    iput-object v4, v2, Lmdc;->k:Lmpf;

    .line 86
    .line 87
    :cond_1
    iget-object v2, v2, Lmdc;->k:Lmpf;

    .line 88
    .line 89
    sget-object v4, Lmdc;->l:Lmoj;

    .line 90
    .line 91
    invoke-direct {v3, v2, v4}, Lmon;-><init>(Ljava/util/Map;Lmoj;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 105
    .line 106
    .line 107
    throw v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    :catch_0
    move-exception v0

    .line 109
    sget-object v1, Ljna;->a:Llob;

    .line 110
    .line 111
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    sget-object v2, Llpi;->a:Llot;

    .line 116
    .line 117
    const-string v3, "VoiceSearchConfigUtils"

    .line 118
    .line 119
    invoke-interface {v1, v2, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Llnz;

    .line 124
    .line 125
    invoke-interface {v1, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Llnz;

    .line 130
    .line 131
    const-string v1, "addDomain"

    .line 132
    .line 133
    const/16 v2, 0x96

    .line 134
    .line 135
    const-string v3, "com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils"

    .line 136
    .line 137
    const-string v4, "VoiceSearchConfigProtoUtils.java"

    .line 138
    .line 139
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Llnz;

    .line 144
    .line 145
    const-string v1, "DomainToRecognizer map exists, but does not contain recognizer for DEFAULT_CONTINUOUS. This is unexpected. Recognizer selection may not behave as expected."

    .line 146
    .line 147
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_3
    :goto_0
    iget-object v0, p1, Lmdc;->i:Lmof;

    .line 151
    .line 152
    invoke-interface {v0}, Lmof;->size()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-lez v0, :cond_6

    .line 157
    .line 158
    new-instance v0, Lmoh;

    .line 159
    .line 160
    iget-object p1, p1, Lmdc;->i:Lmof;

    .line 161
    .line 162
    sget-object v1, Lmdc;->a:Lmog;

    .line 163
    .line 164
    invoke-direct {v0, p1, v1}, Lmoh;-><init>(Lmof;Lmog;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-nez p1, :cond_6

    .line 172
    .line 173
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 174
    .line 175
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-nez p1, :cond_4

    .line 180
    .line 181
    invoke-virtual {p0}, Lmns;->o()V

    .line 182
    .line 183
    .line 184
    :cond_4
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 185
    .line 186
    check-cast p0, Lmdc;

    .line 187
    .line 188
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    iget-object p1, p0, Lmdc;->i:Lmof;

    .line 192
    .line 193
    invoke-interface {p1}, Lmof;->c()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-nez v0, :cond_5

    .line 198
    .line 199
    invoke-static {p1}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    iput-object p1, p0, Lmdc;->i:Lmof;

    .line 204
    .line 205
    :cond_5
    iget-object p0, p0, Lmdc;->i:Lmof;

    .line 206
    .line 207
    iget p1, p2, Lmxu;->m:I

    .line 208
    .line 209
    invoke-interface {p0, p1}, Lmof;->g(I)V

    .line 210
    .line 211
    .line 212
    :cond_6
    return-void
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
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
.end method
