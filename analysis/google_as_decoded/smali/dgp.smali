.class public final synthetic Ldgp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ldgw;

.field public final synthetic b:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Ldgw;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldgp;->a:Ldgw;

    .line 5
    .line 6
    iput-object p2, p0, Ldgp;->b:Ljava/util/Set;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Ldgp;->a:Ldgw;

    .line 4
    .line 5
    iget-object v1, v0, Ldgw;->d:Ldgk;

    .line 6
    .line 7
    invoke-interface {v1}, Ldgk;->c()Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ldgv;

    .line 12
    .line 13
    invoke-direct {v2}, Ldgv;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, Ldgw;->b:Lmaq;

    .line 17
    .line 18
    invoke-static {v1, v2, v3}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, Ldgq;

    .line 26
    .line 27
    invoke-direct {v1}, Ldgq;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v1, Ldgr;

    .line 35
    .line 36
    invoke-direct {v1}, Ldgr;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v1, Ldgs;

    .line 44
    .line 45
    invoke-direct {v1}, Ldgs;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/util/Set;

    .line 57
    .line 58
    iget-object p0, p0, Ldgp;->b:Ljava/util/Set;

    .line 59
    .line 60
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Ldgt;

    .line 65
    .line 66
    invoke-direct {v2, p1}, Ldgt;-><init>(Ljava/util/Set;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v1, Ldgs;

    .line 74
    .line 75
    invoke-direct {v1}, Ldgs;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-static {v1}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Ljava/util/Set;

    .line 87
    .line 88
    sget-object v1, Ldgw;->a:Llph;

    .line 89
    .line 90
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Llpe;

    .line 95
    .line 96
    const-string v2, "processFetchResult"

    .line 97
    .line 98
    const/16 v3, 0x6e

    .line 99
    .line 100
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl"

    .line 101
    .line 102
    const-string v5, "TtsLangFetcherImpl.java"

    .line 103
    .line 104
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Llpe;

    .line 109
    .line 110
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    const-string v3, "TtsLangFetcherImpl::fetch(). Fetching %d lang packs is finished. Failures count: %s"

    .line 119
    .line 120
    invoke-interface {v1, v3, p0, v2}, Llpe;->x(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    iput-boolean p0, v0, Ldgw;->e:Z

    .line 128
    .line 129
    iget-boolean p0, v0, Ldgw;->e:Z

    .line 130
    .line 131
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0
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
