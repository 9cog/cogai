.class public final Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;
.super Landroidx/work/Worker;
.source "PG"


# static fields
.field private static final a:Llph;


# instance fields
.field private final f:Ljmd;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "LPAutoUpdateWorker"

    .line 2
    .line 3
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Ljmd;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;->f:Ljmd;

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
.method public final b()Lyf;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "doWork"

    .line 10
    .line 11
    const/16 v2, 0x21

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker"

    .line 14
    .line 15
    const-string v4, "LanguagePackAutoUpdateWorker.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "#doWork"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;->f:Ljmd;

    .line 29
    .line 30
    iget-object v0, p0, Ljmd;->d:Ljir;

    .line 31
    .line 32
    sget-object v1, Ljjc;->H:Ljjr;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljir;->a(Ljjn;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Ljmd;->c:Ljky;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljky;->a()Lman;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lkxc;->d(Lman;)Lkxc;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Ljlx;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-direct {v1, p0, v2}, Ljlx;-><init>(Ljmd;I)V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Ljmd;->e:Lmaq;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Lkxc;->f(Llzc;Ljava/util/concurrent/Executor;)Lkxc;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Ljmc;

    .line 60
    .line 61
    invoke-direct {v1, p0}, Ljmc;-><init>(Ljmd;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Ljmd;->e:Lmaq;

    .line 65
    .line 66
    invoke-virtual {v0, v1, p0}, Lkxc;->g(Lmaa;Ljava/util/concurrent/Executor;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, Lapr;

    .line 70
    .line 71
    invoke-direct {p0}, Lapr;-><init>()V

    .line 72
    .line 73
    .line 74
    return-object p0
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
