.class public Liuj;
.super Landroid/app/job/JobService;
.source "PG"


# instance fields
.field private jZ:Liuf;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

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

.method private static a(Landroid/app/job/JobParameters;)Limh;
    .locals 1

    .line 1
    invoke-static {}, Limh;->c()Limg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/app/job/JobParameters;->getJobId()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Liuw;->b(I)Limf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, v0, Limg;->a:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    invoke-virtual {v0, p0}, Limg;->b(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Limg;->a()Limh;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
    .line 24
    .line 25
.end method


# virtual methods
.method protected d()Lmar;
    .locals 0

    .line 1
    sget-object p0, Limk;->a:Lmar;

    .line 2
    .line 3
    return-object p0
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

.method protected e()Ljava/util/List;
    .locals 1

    .line 1
    new-instance v0, Liry;

    .line 2
    .line 3
    invoke-direct {v0}, Liry;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Liuj;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iput-object p0, v0, Liry;->a:Landroid/content/Context;

    .line 11
    .line 12
    sget-object p0, Liml;->a:Lmaq;

    .line 13
    .line 14
    iput-object p0, v0, Liry;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    invoke-virtual {v0}, Liry;->a()Lisc;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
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
.end method

.method protected i(Landroid/content/Context;)Livr;
    .locals 1

    .line 1
    sget v0, Liva;->a:I

    .line 2
    .line 3
    new-instance v0, Liuz;

    .line 4
    .line 5
    invoke-direct {v0}, Liuz;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Liuz;->b:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iput-object p0, v0, Liuz;->c:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-virtual {v0}, Liuz;->a()Liva;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method final j()Liuf;
    .locals 3

    .line 1
    iget-object v0, p0, Liuj;->jZ:Liuf;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Liuj;->k()Liuh;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Liui;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Liui;-><init>(Liuj;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Liuf;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, Liuf;-><init>(Liuh;Liug;)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Liuj;->jZ:Liuf;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Liuj;->jZ:Liuf;

    .line 22
    .line 23
    return-object p0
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
.end method

.method protected final k()Liuh;
    .locals 5

    .line 1
    invoke-virtual {p0}, Liuj;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Liuj;->d()Lmar;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p0}, Liuj;->e()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-static {v3, v1}, Lhgz;->o(Ljava/util/List;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v2, v1}, Lhgz;->n(Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/List;)Liri;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, v1, Liri;->d:Lilm;

    .line 26
    .line 27
    sget-object v3, Livl;->a:Lilm;

    .line 28
    .line 29
    new-instance v4, Liuu;

    .line 30
    .line 31
    invoke-direct {v4, v3}, Liuu;-><init>(Lilm;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v4}, Lilk;->a(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v2, Loto;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-direct {v2, v3}, Loto;-><init>([B)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lipi;->b(Landroid/content/Context;)Lipi;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    new-instance v4, Lidq;

    .line 48
    .line 49
    invoke-direct {v4, v3}, Lidq;-><init>(Liod;)V

    .line 50
    .line 51
    .line 52
    iput-object v4, v2, Loto;->a:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-virtual {p0}, Liuj;->d()Lmar;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v3}, Loto;->f(Lmar;)V

    .line 59
    .line 60
    .line 61
    sget-object v3, Livc;->a:Livc;

    .line 62
    .line 63
    iput-object v3, v2, Loto;->c:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Liuj;->i(Landroid/content/Context;)Livr;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {v2, p0}, Loto;->g(Livr;)V

    .line 70
    .line 71
    .line 72
    iput-object v1, v2, Loto;->d:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-virtual {v2}, Loto;->e()Liuh;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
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

.method public onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Liuj;->j()Liuf;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Liuj;->a(Landroid/app/job/JobParameters;)Limh;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Liuw;->c(I)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0, v0, v1, p1}, Liuf;->b(Limh;ZLjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Liuj;->j()Liuf;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Liuj;->a(Landroid/app/job/JobParameters;)Limh;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Liuf;->c(Limh;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0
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
