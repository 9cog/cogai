.class final Lggy;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I

.field private static final b:Lmjx;

.field private static final c:Lmjx;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkze;

    .line 2
    .line 3
    const-string v1, ";"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkze;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lmjx;->f(Ljava/lang/String;)Lmjx;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lggy;->b:Lmjx;

    .line 13
    .line 14
    new-instance v0, Lkze;

    .line 15
    .line 16
    const-string v1, "|"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lkze;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Lmjx;->f(Ljava/lang/String;)Lmjx;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lggy;->c:Lmjx;

    .line 26
    .line 27
    return-void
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

.method public static a(Ljava/lang/String;)Llgq;
    .locals 11

    .line 1
    const-string v0, "Chunk [%s] is not a valid entry"

    .line 2
    .line 3
    invoke-static {p0}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget p0, Llgq;->d:I

    .line 10
    .line 11
    sget-object p0, Llmc;->a:Llgq;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v1, Llgl;

    .line 15
    .line 16
    invoke-direct {v1}, Llgl;-><init>()V

    .line 17
    .line 18
    .line 19
    :try_start_0
    sget-object v2, Lggy;->b:Lmjx;

    .line 20
    .line 21
    const-string v3, "="

    .line 22
    .line 23
    invoke-static {v3}, Lmjx;->f(Ljava/lang/String;)Lmjx;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p0}, Lmjx;->a(Ljava/lang/CharSequence;)Ljava/lang/Iterable;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const/4 v6, 0x1

    .line 45
    if-eqz v5, :cond_1

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v3, v5}, Lmjx;->b(Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    invoke-static {v8, v0, v5}, Lhgz;->af(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Ljava/lang/String;

    .line 69
    .line 70
    invoke-interface {v4, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    xor-int/2addr v9, v6

    .line 75
    const-string v10, "Duplicate key [%s] found."

    .line 76
    .line 77
    invoke-static {v9, v10, v8}, Lhgz;->af(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    invoke-static {v9, v0, v5}, Lhgz;->af(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    check-cast v9, Ljava/lang/String;

    .line 92
    .line 93
    invoke-interface {v4, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    xor-int/2addr v6, v7

    .line 101
    invoke-static {v6, v0, v5}, Lhgz;->af(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    invoke-static {v4}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    new-instance v2, Lggx;

    .line 118
    .line 119
    invoke-direct {v2, v6}, Lggx;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v2, Lggv;

    .line 127
    .line 128
    invoke-direct {v2, v1}, Lggv;-><init>(Llgl;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, Llgl;->g()Llgq;

    .line 135
    .line 136
    .line 137
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    return-object p0

    .line 139
    :catch_0
    sget-object v0, Lfli;->a:Llph;

    .line 140
    .line 141
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Llpe;

    .line 146
    .line 147
    const-string v1, "disassembleBreakpointIndexInfo"

    .line 148
    .line 149
    const/16 v2, 0x63

    .line 150
    .line 151
    const-string v3, "com/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/DbTypeConverters"

    .line 152
    .line 153
    const-string v4, "DbTypeConverters.java"

    .line 154
    .line 155
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Llpe;

    .line 160
    .line 161
    const-string v1, "EchoSearch: DbTypeConverter found non-integer index for token info:[%s]."

    .line 162
    .line 163
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    sget p0, Llgq;->d:I

    .line 167
    .line 168
    sget-object p0, Llmc;->a:Llgq;

    .line 169
    .line 170
    return-object p0
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public static b(Ljava/lang/String;)Llgq;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget p0, Llgq;->d:I

    .line 8
    .line 9
    sget-object p0, Llmc;->a:Llgq;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object v0, Lggy;->b:Lmjx;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lmjx;->a(Ljava/lang/CharSequence;)Ljava/lang/Iterable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Llgq;->i(Ljava/lang/Iterable;)Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method

.method public static c(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget p0, Llgq;->d:I

    .line 8
    .line 9
    sget-object p0, Llmc;->a:Llgq;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lggy;->c:Lmjx;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lmjx;->a(Ljava/lang/CharSequence;)Ljava/lang/Iterable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lj$/lang/Iterable$-EL;->spliterator(Ljava/lang/Iterable;)Lj$/util/Spliterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p0, v0}, Lj$/util/stream/StreamSupport;->stream(Lj$/util/Spliterator;Z)Lj$/util/stream/Stream;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v1, Lggw;

    .line 28
    .line 29
    invoke-direct {v1}, Lggw;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, v1}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v1, Lggx;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Lggx;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget v0, Llgq;->d:I

    .line 46
    .line 47
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 48
    .line 49
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Llgq;

    .line 54
    .line 55
    return-void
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
