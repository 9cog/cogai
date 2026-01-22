.class public final synthetic Ljlx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljmd;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljmd;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljlx;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljlx;->a:Ljmd;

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
    iget v0, p0, Ljlx;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Llgq;

    .line 7
    .line 8
    sget-object v0, Ljmd;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Llpe;

    .line 15
    .line 16
    const-string v2, "purgeStalePacks"

    .line 17
    .line 18
    const/16 v3, 0x9a

    .line 19
    .line 20
    const-string v4, "com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance"

    .line 21
    .line 22
    const-string v5, "LanguagePackMaintenance.java"

    .line 23
    .line 24
    invoke-interface {v0, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Llpe;

    .line 29
    .line 30
    invoke-virtual {p1}, Llgq;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-static {p1}, Ljkw;->a(Ljava/util/Collection;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "Background deleting %d stale packs: %s"

    .line 39
    .line 40
    invoke-interface {v0, v4, v2, v3}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p0, p0, Ljlx;->a:Ljmd;

    .line 48
    .line 49
    iget-object p0, p0, Ljmd;->b:Ljkz;

    .line 50
    .line 51
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    new-instance v0, Ljmb;

    .line 55
    .line 56
    invoke-direct {v0, p0, v1}, Ljmb;-><init>(Ljkz;I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 64
    .line 65
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/Iterable;

    .line 70
    .line 71
    invoke-static {p0}, Lmgb;->E(Ljava/lang/Iterable;)Lman;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_0
    check-cast p1, Ljnl;

    .line 77
    .line 78
    sget v0, Llgq;->d:I

    .line 79
    .line 80
    sget-object v0, Llmc;->a:Llgq;

    .line 81
    .line 82
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v2, Ljnl;->b:Ljnl;

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Ljnl;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iget-object p0, p0, Ljlx;->a:Ljmd;

    .line 93
    .line 94
    const/4 v2, 0x2

    .line 95
    const/4 v3, 0x1

    .line 96
    if-nez p1, :cond_1

    .line 97
    .line 98
    iget-object p1, p0, Ljmd;->b:Ljkz;

    .line 99
    .line 100
    invoke-interface {p1}, Ljkz;->a()Lman;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p1}, Ljkz;->d()Lman;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-array v4, v2, [Lman;

    .line 109
    .line 110
    aput-object v0, v4, v1

    .line 111
    .line 112
    aput-object p1, v4, v3

    .line 113
    .line 114
    invoke-static {v4}, Lknj;->L([Lman;)Lbdy;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    new-instance v5, Ljly;

    .line 119
    .line 120
    invoke-direct {v5, p0, v0, p1}, Ljly;-><init>(Ljmd;Lman;Lman;)V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Ljmd;->e:Lmaq;

    .line 124
    .line 125
    invoke-virtual {v4, v5, p1}, Lbdy;->n(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    :cond_1
    iget-object p1, p0, Ljmd;->b:Ljkz;

    .line 130
    .line 131
    invoke-interface {p1}, Ljkz;->g()Lman;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    new-instance v4, Ljlx;

    .line 136
    .line 137
    invoke-direct {v4, p0, v3}, Ljlx;-><init>(Ljmd;I)V

    .line 138
    .line 139
    .line 140
    iget-object v5, p0, Ljmd;->e:Lmaq;

    .line 141
    .line 142
    invoke-static {p1, v4, v5}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    new-array v2, v2, [Lman;

    .line 147
    .line 148
    aput-object v0, v2, v1

    .line 149
    .line 150
    aput-object p1, v2, v3

    .line 151
    .line 152
    invoke-static {v2}, Lknj;->L([Lman;)Lbdy;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    new-instance v0, Ljlz;

    .line 157
    .line 158
    invoke-direct {v0}, Ljlz;-><init>()V

    .line 159
    .line 160
    .line 161
    iget-object p0, p0, Ljmd;->e:Lmaq;

    .line 162
    .line 163
    invoke-virtual {p1, v0, p0}, Lbdy;->n(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    return-object p0
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
