.class public final Lexj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnv;
.implements Lhel;


# static fields
.field private static final a:Llhz;

.field private static final b:Llhz;

.field private static final c:Llic;


# instance fields
.field private final d:Ljava/util/Map;

.field private final e:Lhdy;

.field private final f:Lofi;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v0, "overview"

    .line 2
    .line 3
    const-string v1, "OVERVIEW_GEL"

    .line 4
    .line 5
    const-string v2, "home"

    .line 6
    .line 7
    const-string v3, "GEL"

    .line 8
    .line 9
    invoke-static {v2, v3, v0, v1}, Llhz;->L(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lexj;->a:Llhz;

    .line 14
    .line 15
    new-instance v1, Llhx;

    .line 16
    .line 17
    invoke-direct {v1}, Llhx;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "share"

    .line 24
    .line 25
    const-string v3, "search"

    .line 26
    .line 27
    const-string v4, "hotseat"

    .line 28
    .line 29
    const-string v5, "HOTSEAT_GEL"

    .line 30
    .line 31
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Llhx;->h([Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Llhx;->g()Llhz;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sput-object v1, Lexj;->b:Llhz;

    .line 43
    .line 44
    new-instance v2, Llia;

    .line 45
    .line 46
    invoke-direct {v2}, Llia;-><init>()V

    .line 47
    .line 48
    .line 49
    sget-object v3, Lbnu;->a:Lbnu;

    .line 50
    .line 51
    invoke-virtual {v2, v3, v0}, Llia;->i(Ljava/lang/Object;Ljava/lang/Iterable;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lbnu;->b:Lbnu;

    .line 55
    .line 56
    invoke-virtual {v2, v0, v1}, Llia;->i(Ljava/lang/Object;Ljava/lang/Iterable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Llia;->a()Llic;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lexj;->c:Llic;

    .line 64
    .line 65
    return-void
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

.method public constructor <init>(Lhdy;Lofi;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/ArrayMap;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lexj;->d:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p1, p0, Lexj;->e:Lhdy;

    .line 12
    .line 13
    iput-object p2, p0, Lexj;->f:Lofi;

    .line 14
    .line 15
    sget-object p2, Lexj;->b:Llhz;

    .line 16
    .line 17
    new-instance v0, Lexh;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lexh;-><init>(Lexj;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p2, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, p0}, Lhdy;->g(Lhel;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lexj;->c()V

    .line 29
    .line 30
    .line 31
    return-void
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
.method public final b()Llgy;
    .locals 0

    .line 1
    iget-object p0, p0, Lexj;->d:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lexj;->e:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lexb;

    .line 8
    .line 9
    iget-object v1, p0, Lexj;->f:Lofi;

    .line 10
    .line 11
    invoke-interface {v1}, Lofi;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, Lexb;->d:Lbnu;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v0, Lbnu;->b:Lbnu;

    .line 27
    .line 28
    :goto_0
    sget-object v1, Lexj;->a:Llhz;

    .line 29
    .line 30
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lexi;

    .line 35
    .line 36
    invoke-direct {v2, p0, v0}, Lexi;-><init>(Lexj;Lbnu;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final d(Ljava/lang/String;Lbnu;)V
    .locals 1

    .line 1
    sget-object v0, Lexj;->c:Llic;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p1}, Llhp;->w(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lexj;->d:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method public final bridge synthetic m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lexb;

    .line 2
    .line 3
    check-cast p2, Lexb;

    .line 4
    .line 5
    iget-object p2, p2, Lexb;->d:Lbnu;

    .line 6
    .line 7
    iget-object p1, p1, Lexb;->d:Lbnu;

    .line 8
    .line 9
    if-eq p2, p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lexj;->c()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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
