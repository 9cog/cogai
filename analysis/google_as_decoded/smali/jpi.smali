.class public final synthetic Ljpi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljpm;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljpm;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljpi;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljpi;->a:Ljpm;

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
    .locals 4

    .line 1
    iget v0, p0, Ljpi;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Llgq;

    .line 9
    .line 10
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object p0, p0, Ljpi;->a:Ljpm;

    .line 15
    .line 16
    iget-object v1, p0, Ljpm;->h:Ljoh;

    .line 17
    .line 18
    invoke-static {v1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v2, Ljpf;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Ljpf;-><init>(Ljoh;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Llgq;->d:I

    .line 31
    .line 32
    sget-object v1, Lled;->a:Lj$/util/stream/Collector;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Iterable;

    .line 39
    .line 40
    invoke-static {v0}, Lknj;->K(Ljava/lang/Iterable;)Lbdy;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ljpg;

    .line 45
    .line 46
    invoke-direct {v1, p1}, Ljpg;-><init>(Llgq;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Ljpm;->g:Lmaq;

    .line 50
    .line 51
    invoke-virtual {v0, v1, p0}, Lbdy;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 57
    .line 58
    iget-object p0, p0, Ljpi;->a:Ljpm;

    .line 59
    .line 60
    iget-object p1, p0, Ljpm;->e:Ljir;

    .line 61
    .line 62
    sget-object v0, Ljjc;->r:Ljjr;

    .line 63
    .line 64
    invoke-interface {p1, v0}, Ljir;->a(Ljjn;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Ljop;->a:Llph;

    .line 68
    .line 69
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Llpe;

    .line 74
    .line 75
    const-string v0, "getPendingLanguagePacks"

    .line 76
    .line 77
    const/16 v1, 0x53

    .line 78
    .line 79
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor"

    .line 80
    .line 81
    const-string v3, "MddLanguagePackMonitor.java"

    .line 82
    .line 83
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Llpe;

    .line 88
    .line 89
    const-string v0, "#getPendingPackages from MDD"

    .line 90
    .line 91
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Ljpm;->c:Ljop;

    .line 95
    .line 96
    const/4 p1, 0x3

    .line 97
    invoke-virtual {p0, p1}, Ljop;->c(I)Lman;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 103
    .line 104
    iget-object p0, p0, Ljpi;->a:Ljpm;

    .line 105
    .line 106
    iget-object p0, p0, Ljpm;->b:Ljpb;

    .line 107
    .line 108
    invoke-virtual {p0}, Ljpb;->b()Lman;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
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
