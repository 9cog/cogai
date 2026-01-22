.class public final synthetic Ljov;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljpb;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljpb;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljov;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljov;->a:Ljpb;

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
    .locals 2

    .line 1
    iget v0, p0, Ljov;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Llgq;

    .line 12
    .line 13
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, Ljov;->a:Ljpb;

    .line 18
    .line 19
    iget-object p0, p0, Ljpb;->c:Ljlv;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ljlv;->d(Llhz;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    check-cast p1, Llhz;

    .line 27
    .line 28
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Ljow;

    .line 33
    .line 34
    iget-object p0, p0, Ljov;->a:Ljpb;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v0, p0, v1}, Ljow;-><init>(Ljpb;I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget v0, Llgq;->d:I

    .line 45
    .line 46
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 47
    .line 48
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Llgq;

    .line 53
    .line 54
    new-instance v0, Lbdy;

    .line 55
    .line 56
    invoke-static {p1}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-direct {v0, p1, v1}, Lbdy;-><init>(Ljava/lang/Object;[B)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Ljox;

    .line 65
    .line 66
    invoke-direct {p1}, Ljox;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Ljpb;->e:Lmaq;

    .line 70
    .line 71
    invoke-virtual {v0, p1, p0}, Lbdy;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_1
    check-cast p1, Llhz;

    .line 77
    .line 78
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    new-instance v0, Ljow;

    .line 83
    .line 84
    iget-object p0, p0, Ljov;->a:Ljpb;

    .line 85
    .line 86
    invoke-direct {v0, p0, v1}, Ljow;-><init>(Ljpb;I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget p1, Llgq;->d:I

    .line 94
    .line 95
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 96
    .line 97
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Ljava/lang/Iterable;

    .line 102
    .line 103
    invoke-static {p0}, Lmgb;->E(Ljava/lang/Iterable;)Lman;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_2
    check-cast p1, Llgq;

    .line 109
    .line 110
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iget-object p0, p0, Ljov;->a:Ljpb;

    .line 115
    .line 116
    iget-object p0, p0, Ljpb;->c:Ljlv;

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Ljlv;->c(Llhz;)Lman;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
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
