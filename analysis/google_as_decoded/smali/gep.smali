.class public final Lgep;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llph;

.field private static final b:Lkru;

.field private static final c:Ljava/util/regex/Pattern;


# instance fields
.field private final d:Landroid/content/Context;

.field private final e:Lhdy;

.field private final f:Lmar;

.field private g:Ljava/security/PrivateKey;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgep;->a:Llph;

    .line 4
    .line 5
    new-instance v0, Lkru;

    .line 6
    .line 7
    invoke-direct {v0}, Lkru;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "RS256"

    .line 11
    .line 12
    iput-object v1, v0, Lkru;->algorithm:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, "JWT"

    .line 15
    .line 16
    iput-object v1, v0, Lkrv;->type:Ljava/lang/String;

    .line 17
    .line 18
    sput-object v0, Lgep;->b:Lkru;

    .line 19
    .line 20
    const-string v0, "^0+"

    .line 21
    .line 22
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lgep;->c:Ljava/util/regex/Pattern;

    .line 27
    .line 28
    return-void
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
.end method

.method public constructor <init>(Landroid/content/Context;Lhdy;Lmar;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgep;->d:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lgep;->e:Lhdy;

    .line 7
    .line 8
    iput-object p3, p0, Lgep;->f:Lmar;

    .line 9
    .line 10
    invoke-interface {p2}, Lhdy;->f()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lgem;

    .line 15
    .line 16
    iget-boolean p1, p1, Lgem;->i:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    new-instance p1, Lgeo;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lgeo;-><init>(Lgep;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3, p1}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lgep;->g:Ljava/security/PrivateKey;

    .line 29
    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    sget-object p0, Lgep;->a:Llph;

    .line 33
    .line 34
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Llpe;

    .line 39
    .line 40
    const-string p1, "<init>"

    .line 41
    .line 42
    const/16 p2, 0x162

    .line 43
    .line 44
    const-string p3, "com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent"

    .line 45
    .line 46
    const-string v0, "GPayIntent.java"

    .line 47
    .line 48
    invoke-interface {p0, p3, p1, p2, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    const-string p1, "Successfully loaded private keys."

    .line 55
    .line 56
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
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

.method private static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lgep;->c:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, ""

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceFirst(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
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

.method private final declared-synchronized d()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lgep;->g:Ljava/security/PrivateKey;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lgep;->d:Landroid/content/Context;

    .line 7
    .line 8
    const-string v1, "PKCS12"

    .line 9
    .line 10
    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v2, "gpap-flights-0d5cb188abd7.p12"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "notasecret"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 25
    .line 26
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/String;->toCharArray()[C

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v0, v2}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 34
    .line 35
    .line 36
    const-string v0, "notasecret"

    .line 37
    .line 38
    const-string v2, "privatekey"

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v1, v2, v0}, Ljava/security/KeyStore;->getKey(Ljava/lang/String;[C)Ljava/security/Key;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/security/PrivateKey;

    .line 49
    .line 50
    iput-object v0, p0, Lgep;->g:Ljava/security/PrivateKey;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :catchall_0
    move-exception v1

    .line 55
    :try_start_3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 56
    .line 57
    .line 58
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    :cond_0
    monitor-exit p0

    .line 60
    return-void

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    throw v0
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
.end method

.method private static e(Lmgw;Lmlx;Lj$/time/LocalDate;)Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p1, Lmlx;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lgbr;->d(Lmgw;Lmlx;Lj$/time/LocalDate;)Lj$/time/LocalDate;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lj$/time/LocalDate;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p2, v1

    .line 19
    :goto_0
    iget-object v0, p0, Lmgw;->c:Lmlw;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    sget-object v0, Lmlw;->a:Lmlw;

    .line 24
    .line 25
    :cond_1
    iget v0, v0, Lmlw;->b:I

    .line 26
    .line 27
    and-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget-object p0, p0, Lmgw;->c:Lmlw;

    .line 32
    .line 33
    if-nez p0, :cond_2

    .line 34
    .line 35
    sget-object p0, Lmlw;->a:Lmlw;

    .line 36
    .line 37
    :cond_2
    iget-object p0, p0, Lmlw;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_3
    iget-object p0, p1, Lmlx;->f:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v0, p1, Lmlx;->d:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v2, p1, Lmlx;->e:Ljava/lang/String;

    .line 52
    .line 53
    iget-object p1, p1, Lmlx;->g:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p1}, Lgep;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v4, "3375174582043162302."

    .line 62
    .line 63
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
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
.method public final declared-synchronized a(JLmgw;)Landroid/content/Intent;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p3, Lmgw;->c:Lmlw;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lmlw;->a:Lmlw;

    .line 7
    .line 8
    :cond_0
    iget-object v0, v0, Lmlw;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_10

    .line 16
    .line 17
    iget-boolean v0, p3, Lmgw;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-object v1

    .line 23
    :cond_1
    :try_start_1
    invoke-static {p3}, Lgbr;->c(Lmgw;)Lmlx;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_f

    .line 28
    .line 29
    iget-object v2, v0, Lmlx;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_f

    .line 36
    .line 37
    iget-object v2, v0, Lmlx;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_f

    .line 44
    .line 45
    iget-object v2, v0, Lmlx;->e:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_f

    .line 52
    .line 53
    iget-object v2, v0, Lmlx;->f:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_f

    .line 60
    .line 61
    iget-object v2, v0, Lmlx;->g:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v2}, Lgep;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    if-nez v2, :cond_f

    .line 72
    .line 73
    :try_start_2
    invoke-static {}, Lj$/time/ZoneId;->systemDefault()Lj$/time/ZoneId;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v2}, Lj$/time/LocalDate;->now(Lj$/time/ZoneId;)Lj$/time/LocalDate;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v3, Lktp;

    .line 82
    .line 83
    invoke-direct {v3}, Lktp;-><init>()V

    .line 84
    .line 85
    .line 86
    iget-object v4, v0, Lmlx;->f:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v4, v3, Lktp;->issuerName:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {p3, v0, v2}, Lgep;->e(Lmgw;Lmlx;Lj$/time/LocalDate;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iput-object v5, v3, Lktp;->id:Ljava/lang/String;

    .line 95
    .line 96
    const-string v5, "underReview"

    .line 97
    .line 98
    iput-object v5, v3, Lktp;->reviewStatus:Ljava/lang/String;

    .line 99
    .line 100
    new-instance v5, Lksx;

    .line 101
    .line 102
    invoke-direct {v5}, Lksx;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-object v6, v0, Lmlx;->d:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v6, v5, Lksx;->airportIataCode:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v5, v3, Lktp;->origin:Lksx;

    .line 110
    .line 111
    new-instance v5, Lksx;

    .line 112
    .line 113
    invoke-direct {v5}, Lksx;-><init>()V

    .line 114
    .line 115
    .line 116
    iget-object v6, v0, Lmlx;->e:Ljava/lang/String;

    .line 117
    .line 118
    iput-object v6, v5, Lksx;->airportIataCode:Ljava/lang/String;

    .line 119
    .line 120
    iput-object v5, v3, Lktp;->destination:Lksx;

    .line 121
    .line 122
    new-instance v5, Lktq;

    .line 123
    .line 124
    invoke-direct {v5}, Lktq;-><init>()V

    .line 125
    .line 126
    .line 127
    iget-object v6, v0, Lmlx;->g:Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v6}, Lgep;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    iput-object v6, v5, Lktq;->flightNumber:Ljava/lang/String;

    .line 134
    .line 135
    new-instance v6, Lkto;

    .line 136
    .line 137
    invoke-direct {v6}, Lkto;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    const/4 v8, 0x2

    .line 145
    if-ne v7, v8, :cond_2

    .line 146
    .line 147
    iput-object v4, v6, Lkto;->carrierIataCode:Ljava/lang/String;

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_2
    iput-object v4, v6, Lkto;->carrierIcaoCode:Ljava/lang/String;

    .line 151
    .line 152
    :goto_0
    iput-object v6, v5, Lktq;->carrier:Lkto;

    .line 153
    .line 154
    iput-object v5, v3, Lktp;->flightHeader:Lktq;

    .line 155
    .line 156
    invoke-static {p3}, Lgbr;->c(Lmgw;)Lmlx;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    if-eqz v4, :cond_5

    .line 161
    .line 162
    iget v5, v4, Lmlx;->b:I

    .line 163
    .line 164
    and-int/lit8 v5, v5, 0x20

    .line 165
    .line 166
    if-eqz v5, :cond_5

    .line 167
    .line 168
    invoke-static {p3, v4, v2}, Lgbr;->d(Lmgw;Lmlx;Lj$/time/LocalDate;)Lj$/time/LocalDate;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    iget v5, p3, Lmgw;->b:I

    .line 173
    .line 174
    and-int/lit8 v6, v5, 0x40

    .line 175
    .line 176
    if-eqz v6, :cond_3

    .line 177
    .line 178
    invoke-static {p3}, Lgbr;->f(Lmgw;)Lj$/time/LocalTime;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    goto :goto_1

    .line 183
    :cond_3
    and-int/lit16 v5, v5, 0x80

    .line 184
    .line 185
    if-eqz v5, :cond_4

    .line 186
    .line 187
    invoke-static {p3}, Lgbr;->e(Lmgw;)Lj$/time/LocalTime;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    goto :goto_1

    .line 192
    :cond_4
    sget-object v5, Lj$/time/LocalTime;->NOON:Lj$/time/LocalTime;

    .line 193
    .line 194
    :goto_1
    invoke-static {v4, v5}, Lgbr;->g(Lj$/time/LocalDate;Lj$/time/LocalTime;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    goto :goto_2

    .line 199
    :cond_5
    move-object v4, v1

    .line 200
    :goto_2
    if-eqz v4, :cond_6

    .line 201
    .line 202
    iput-object v4, v3, Lktp;->localScheduledDepartureDateTime:Ljava/lang/String;

    .line 203
    .line 204
    :cond_6
    iget v4, p3, Lmgw;->b:I

    .line 205
    .line 206
    and-int/lit16 v4, v4, 0x80

    .line 207
    .line 208
    if-eqz v4, :cond_8

    .line 209
    .line 210
    invoke-static {p3}, Lgbr;->c(Lmgw;)Lmlx;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    if-eqz v4, :cond_8

    .line 215
    .line 216
    iget v5, v4, Lmlx;->b:I

    .line 217
    .line 218
    and-int/lit8 v5, v5, 0x20

    .line 219
    .line 220
    if-eqz v5, :cond_8

    .line 221
    .line 222
    invoke-static {p3, v4, v2}, Lgbr;->d(Lmgw;Lmlx;Lj$/time/LocalDate;)Lj$/time/LocalDate;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-static {p3}, Lgbr;->e(Lmgw;)Lj$/time/LocalTime;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-static {p3}, Lgbr;->f(Lmgw;)Lj$/time/LocalTime;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    if-eqz v4, :cond_7

    .line 235
    .line 236
    invoke-virtual {v2}, Lj$/time/LocalTime;->getHour()I

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    const/16 v6, 0x17

    .line 241
    .line 242
    if-ne v5, v6, :cond_7

    .line 243
    .line 244
    invoke-virtual {v4}, Lj$/time/LocalTime;->getHour()I

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    if-nez v4, :cond_7

    .line 249
    .line 250
    const-wide/16 v4, 0x1

    .line 251
    .line 252
    invoke-virtual {v1, v4, v5}, Lj$/time/LocalDate;->minusDays(J)Lj$/time/LocalDate;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    :cond_7
    invoke-static {v1, v2}, Lgbr;->g(Lj$/time/LocalDate;Lj$/time/LocalTime;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    :cond_8
    if-eqz v1, :cond_9

    .line 261
    .line 262
    iput-object v1, v3, Lktp;->localBoardingDateTime:Ljava/lang/String;

    .line 263
    .line 264
    :cond_9
    new-instance v1, Lktr;

    .line 265
    .line 266
    invoke-direct {v1}, Lktr;-><init>()V

    .line 267
    .line 268
    .line 269
    invoke-static {}, Lj$/time/ZoneId;->systemDefault()Lj$/time/ZoneId;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-static {v2}, Lj$/time/LocalDate;->now(Lj$/time/ZoneId;)Lj$/time/LocalDate;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-static {p3, v0, v2}, Lgep;->e(Lmgw;Lmlx;Lj$/time/LocalDate;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    iget-object v4, p3, Lmgw;->c:Lmlw;

    .line 282
    .line 283
    if-nez v4, :cond_a

    .line 284
    .line 285
    sget-object v4, Lmlw;->a:Lmlw;

    .line 286
    .line 287
    :cond_a
    iget-object v4, v4, Lmlw;->c:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    iget-object v5, v0, Lmlx;->j:Ljava/lang/String;

    .line 294
    .line 295
    invoke-static {v5}, Lgep;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    new-instance v6, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    const-string v2, "_"

    .line 308
    .line 309
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    const-string v2, "_"

    .line 316
    .line 317
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    iput-object v2, v1, Lktr;->id:Ljava/lang/String;

    .line 328
    .line 329
    iget-object v2, v3, Lktp;->id:Ljava/lang/String;

    .line 330
    .line 331
    iput-object v2, v1, Lktr;->classId:Ljava/lang/String;

    .line 332
    .line 333
    iput-object v3, v1, Lktr;->classReference:Lktp;

    .line 334
    .line 335
    const-string v2, "active"

    .line 336
    .line 337
    iput-object v2, v1, Lktr;->state:Ljava/lang/String;

    .line 338
    .line 339
    new-instance v2, Lktb;

    .line 340
    .line 341
    invoke-direct {v2}, Lktb;-><init>()V

    .line 342
    .line 343
    .line 344
    iget-object v4, p3, Lmgw;->d:Ljava/lang/String;

    .line 345
    .line 346
    iput-object v4, v2, Lktb;->type:Ljava/lang/String;

    .line 347
    .line 348
    iget-object v4, p3, Lmgw;->e:Ljava/lang/String;

    .line 349
    .line 350
    iput-object v4, v2, Lktb;->value:Ljava/lang/String;

    .line 351
    .line 352
    iput-object v2, v1, Lktr;->barcode:Lktb;

    .line 353
    .line 354
    new-instance v2, Lktd;

    .line 355
    .line 356
    invoke-direct {v2}, Lktd;-><init>()V

    .line 357
    .line 358
    .line 359
    iget-object v4, v0, Lmlx;->j:Ljava/lang/String;

    .line 360
    .line 361
    invoke-static {v4}, Lgep;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    iput-object v4, v2, Lktd;->seatNumber:Ljava/lang/String;

    .line 366
    .line 367
    iget v4, p3, Lmgw;->b:I

    .line 368
    .line 369
    and-int/lit16 v4, v4, 0x200

    .line 370
    .line 371
    if-eqz v4, :cond_b

    .line 372
    .line 373
    iget-object v4, p3, Lmgw;->l:Ljava/lang/String;

    .line 374
    .line 375
    iput-object v4, v2, Lktd;->boardingGroup:Ljava/lang/String;

    .line 376
    .line 377
    :cond_b
    iput-object v2, v1, Lktr;->boardingAndSeatingInfo:Lktd;

    .line 378
    .line 379
    iget-object v2, p3, Lmgw;->c:Lmlw;

    .line 380
    .line 381
    if-nez v2, :cond_c

    .line 382
    .line 383
    sget-object v2, Lmlw;->a:Lmlw;

    .line 384
    .line 385
    :cond_c
    iget-object v2, v2, Lmlw;->c:Ljava/lang/String;

    .line 386
    .line 387
    iput-object v2, v1, Lktr;->passengerName:Ljava/lang/String;

    .line 388
    .line 389
    new-instance v2, Lkui;

    .line 390
    .line 391
    invoke-direct {v2}, Lkui;-><init>()V

    .line 392
    .line 393
    .line 394
    iget-object v0, v0, Lmlx;->c:Ljava/lang/String;

    .line 395
    .line 396
    iput-object v0, v2, Lkui;->confirmationCode:Ljava/lang/String;

    .line 397
    .line 398
    iput-object v2, v1, Lktr;->reservationInfo:Lkui;

    .line 399
    .line 400
    iget-object v0, p0, Lgep;->e:Lhdy;

    .line 401
    .line 402
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, Lgem;

    .line 407
    .line 408
    iget-object v0, v0, Lgem;->b:Ljava/lang/String;

    .line 409
    .line 410
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    if-nez v2, :cond_e

    .line 415
    .line 416
    iget p3, p3, Lmgw;->k:I

    .line 417
    .line 418
    invoke-static {p3}, La;->A(I)I

    .line 419
    .line 420
    .line 421
    move-result p3

    .line 422
    if-nez p3, :cond_d

    .line 423
    .line 424
    goto :goto_3

    .line 425
    :cond_d
    if-ne p3, v8, :cond_e

    .line 426
    .line 427
    sget-object p3, Lgep;->a:Llph;

    .line 428
    .line 429
    invoke-virtual {p3}, Llpf;->l()Lloq;

    .line 430
    .line 431
    .line 432
    move-result-object p3

    .line 433
    const-string v2, "com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent"

    .line 434
    .line 435
    const-string v4, "createFlightObject"

    .line 436
    .line 437
    const-string v5, "GPayIntent.java"

    .line 438
    .line 439
    const/16 v6, 0x147

    .line 440
    .line 441
    invoke-interface {p3, v2, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 442
    .line 443
    .line 444
    move-result-object p3

    .line 445
    check-cast p3, Llpe;

    .line 446
    .line 447
    const-string v2, "Setting TSA Precheck URL: %s"

    .line 448
    .line 449
    invoke-interface {p3, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    new-instance p3, Lkty;

    .line 453
    .line 454
    invoke-direct {p3}, Lkty;-><init>()V

    .line 455
    .line 456
    .line 457
    iput-object v0, p3, Lkty;->uri:Ljava/lang/String;

    .line 458
    .line 459
    new-instance v0, Lktw;

    .line 460
    .line 461
    invoke-direct {v0}, Lktw;-><init>()V

    .line 462
    .line 463
    .line 464
    iput-object p3, v0, Lktw;->sourceUri:Lkty;

    .line 465
    .line 466
    iput-object v0, v1, Lktr;->securityProgramLogo:Lktw;

    .line 467
    .line 468
    :cond_e
    :goto_3
    invoke-direct {p0}, Lgep;->d()V

    .line 469
    .line 470
    .line 471
    iget-object p3, p0, Lgep;->g:Ljava/security/PrivateKey;

    .line 472
    .line 473
    invoke-static {p3}, Lhgz;->at(Ljava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    new-instance v0, Lkrw;

    .line 477
    .line 478
    invoke-direct {v0}, Lkrw;-><init>()V

    .line 479
    .line 480
    .line 481
    const-string v2, "flightObjects"

    .line 482
    .line 483
    invoke-static {v1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    invoke-virtual {v0, v2, v1}, Lkrw;->f(Ljava/lang/String;Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    const-string v1, "flightClasses"

    .line 491
    .line 492
    invoke-static {v3}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    invoke-virtual {v0, v1, v2}, Lkrw;->f(Ljava/lang/String;Ljava/lang/Object;)V

    .line 497
    .line 498
    .line 499
    new-instance v1, Lkrw;

    .line 500
    .line 501
    invoke-direct {v1}, Lkrw;-><init>()V

    .line 502
    .line 503
    .line 504
    const-string v2, "screenshot-intelligence@gpap-flights.iam.gserviceaccount.com"

    .line 505
    .line 506
    iput-object v2, v1, Lkrw;->issuer:Ljava/lang/String;

    .line 507
    .line 508
    const-string v2, "google"

    .line 509
    .line 510
    iput-object v2, v1, Lkrw;->audience:Ljava/lang/Object;

    .line 511
    .line 512
    const-string v2, "savetogooglepay"

    .line 513
    .line 514
    iput-object v2, v1, Lkrw;->type:Ljava/lang/String;

    .line 515
    .line 516
    const-wide/16 v2, 0x3e8

    .line 517
    .line 518
    div-long/2addr p1, v2

    .line 519
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 520
    .line 521
    .line 522
    move-result-object p1

    .line 523
    iput-object p1, v1, Lkrw;->issuedAtTimeSeconds:Ljava/lang/Long;

    .line 524
    .line 525
    const-string p1, "payload"

    .line 526
    .line 527
    invoke-virtual {v1, p1, v0}, Lkrw;->f(Ljava/lang/String;Ljava/lang/Object;)V

    .line 528
    .line 529
    .line 530
    const-string p1, "origins"

    .line 531
    .line 532
    sget-object p2, Llmc;->a:Llgq;

    .line 533
    .line 534
    invoke-virtual {v1, p1, p2}, Lkrw;->f(Ljava/lang/String;Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    sget-object p1, Lgep;->b:Lkru;

    .line 538
    .line 539
    invoke-static {p1}, Lkjt;->s(Ljava/lang/Object;)[B

    .line 540
    .line 541
    .line 542
    move-result-object p1

    .line 543
    invoke-static {p1}, Lksb;->a([B)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object p1

    .line 547
    invoke-static {v1}, Lkjt;->s(Ljava/lang/Object;)[B

    .line 548
    .line 549
    .line 550
    move-result-object p2

    .line 551
    invoke-static {p2}, Lksb;->a([B)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object p2

    .line 555
    new-instance v0, Ljava/lang/StringBuilder;

    .line 556
    .line 557
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    const-string p1, "."

    .line 564
    .line 565
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    sget p2, Lksr;->a:I

    .line 576
    .line 577
    sget-object p2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 578
    .line 579
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 580
    .line 581
    .line 582
    move-result-object p2

    .line 583
    const-string v0, "SHA256withRSA"

    .line 584
    .line 585
    invoke-static {v0}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    invoke-virtual {v0, p3}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v0, p2}, Ljava/security/Signature;->update([B)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v0}, Ljava/security/Signature;->sign()[B

    .line 596
    .line 597
    .line 598
    move-result-object p2

    .line 599
    invoke-static {p2}, Lksb;->a([B)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object p2

    .line 603
    new-instance p3, Ljava/lang/StringBuilder;

    .line 604
    .line 605
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 606
    .line 607
    .line 608
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 609
    .line 610
    .line 611
    const-string p1, "."

    .line 612
    .line 613
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 614
    .line 615
    .line 616
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object p1

    .line 623
    const-string p2, "https://pay.google.com/gp/v/save/"

    .line 624
    .line 625
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object p1

    .line 629
    new-instance p2, Landroid/content/Intent;

    .line 630
    .line 631
    const-string p3, "android.intent.action.VIEW"

    .line 632
    .line 633
    invoke-direct {p2, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 634
    .line 635
    .line 636
    const/high16 p3, 0x10000000

    .line 637
    .line 638
    invoke-virtual {p2, p3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 639
    .line 640
    .line 641
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 642
    .line 643
    .line 644
    move-result-object p1

    .line 645
    invoke-virtual {p2, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 646
    .line 647
    .line 648
    monitor-exit p0

    .line 649
    return-object p2

    .line 650
    :catch_0
    move-exception p1

    .line 651
    :try_start_3
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 652
    .line 653
    const-string p3, "Failed to create boarding pass intent"

    .line 654
    .line 655
    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 656
    .line 657
    .line 658
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 659
    :cond_f
    monitor-exit p0

    .line 660
    return-object v1

    .line 661
    :cond_10
    monitor-exit p0

    .line 662
    return-object v1

    .line 663
    :catchall_0
    move-exception p1

    .line 664
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 665
    throw p1
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method public final synthetic b()V
    .locals 7

    .line 1
    :try_start_0
    invoke-direct {p0}, Lgep;->d()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p0

    .line 6
    move-object v6, p0

    .line 7
    sget-object p0, Lgep;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v3, "loadPrivateKeys"

    .line 14
    .line 15
    const/16 v4, 0x123

    .line 16
    .line 17
    const-string v1, "Failed to load private keys"

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent"

    .line 20
    .line 21
    const-string v5, "GPayIntent.java"

    .line 22
    .line 23
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method
