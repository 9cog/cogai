.class public final synthetic Lgiw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Laqi;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Laqi;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgiw;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgiw;->a:Laqi;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 6

    .line 1
    iget v0, p0, Lgiw;->b:I

    .line 2
    .line 3
    const-string v1, "com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Ljava/lang/Void;

    .line 8
    .line 9
    new-instance p1, Laqe;

    .line 10
    .line 11
    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    const-class v2, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;

    .line 14
    .line 15
    const-wide/16 v3, 0x4

    .line 16
    .line 17
    invoke-direct {p1, v2, v3, v4, v0}, Laqe;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Laxv;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v0, v2}, Laxv;-><init>([B)V

    .line 24
    .line 25
    .line 26
    sget-object v2, Lapu;->a:Lapu;

    .line 27
    .line 28
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    invoke-static {v4, v0, v2, v5, v3}, Lxm;->g(ZLaxv;Lapu;ZLjava/util/Set;)Laow;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Laqj;->c(Laow;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Laqj;->d()Lnzn;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object p0, p0, Lgiw;->a:Laqi;

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-virtual {p0, v1, v0, p1}, Laqi;->b(Ljava/lang/String;ILnzn;)Lapz;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Laqa;

    .line 54
    .line 55
    iget-object p0, p0, Laqa;->c:Lman;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_0
    check-cast p1, Ljava/util/List;

    .line 59
    .line 60
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance v0, Lgiy;

    .line 65
    .line 66
    invoke-direct {v0}, Lgiy;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget v0, Llgq;->d:I

    .line 74
    .line 75
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 76
    .line 77
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Llgq;

    .line 82
    .line 83
    sget-object v0, Lfmb;->a:Llph;

    .line 84
    .line 85
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Llpe;

    .line 90
    .line 91
    const-string v2, "removeOldBackgroundTasks"

    .line 92
    .line 93
    const/16 v3, 0x75

    .line 94
    .line 95
    const-string v4, "com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler"

    .line 96
    .line 97
    const-string v5, "LanguagePackMddTaskScheduler.java"

    .line 98
    .line 99
    invoke-interface {v0, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Llpe;

    .line 104
    .line 105
    invoke-virtual {p1}, Llgq;->size()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    const-string v3, "Found %d pre-existing WorkInfos for LanguagePacks: %s"

    .line 110
    .line 111
    invoke-interface {v0, v3, v2, p1}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lgiw;->a:Laqi;

    .line 115
    .line 116
    invoke-virtual {p0, v1}, Laqi;->a(Ljava/lang/String;)Lapz;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Laqa;

    .line 121
    .line 122
    iget-object p0, p0, Laqa;->c:Lman;

    .line 123
    .line 124
    return-object p0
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
