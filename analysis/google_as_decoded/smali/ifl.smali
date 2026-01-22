.class public final synthetic Lifl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lifl;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lifl;->b:Ljava/util/concurrent/atomic/AtomicReference;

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
    .locals 8

    .line 1
    check-cast p1, Lhvv;

    .line 2
    .line 3
    invoke-static {}, Lhfc;->j()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, Lkyi;->a:Lkyi;

    .line 8
    .line 9
    iget-object v3, p1, Lhvv;->g:Lmpf;

    .line 10
    .line 11
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, Lifl;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-interface {v3, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    iget-object v2, p1, Lhvv;->g:Lmpf;

    .line 24
    .line 25
    invoke-static {v2}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lmqg;

    .line 34
    .line 35
    invoke-static {v2}, Lmrc;->a(Lmqg;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    :cond_0
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, v1}, Lmrc;->b(J)Lmqg;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object v5, p1, Lmns;->b:Lmnz;

    .line 59
    .line 60
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-nez v5, :cond_1

    .line 65
    .line 66
    invoke-virtual {p1}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v5, p1, Lmns;->b:Lmnz;

    .line 70
    .line 71
    check-cast v5, Lhvv;

    .line 72
    .line 73
    iget-object v6, v5, Lhvv;->g:Lmpf;

    .line 74
    .line 75
    iget-boolean v7, v6, Lmpf;->b:Z

    .line 76
    .line 77
    if-nez v7, :cond_2

    .line 78
    .line 79
    invoke-virtual {v6}, Lmpf;->a()Lmpf;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    iput-object v6, v5, Lhvv;->g:Lmpf;

    .line 84
    .line 85
    :cond_2
    iget-object v5, v5, Lhvv;->g:Lmpf;

    .line 86
    .line 87
    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 91
    .line 92
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-nez v3, :cond_3

    .line 97
    .line 98
    invoke-virtual {p1}, Lmns;->o()V

    .line 99
    .line 100
    .line 101
    :cond_3
    iget-object v3, p1, Lmns;->b:Lmnz;

    .line 102
    .line 103
    check-cast v3, Lhvv;

    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    iput-object v4, v3, Lhvv;->c:Lmqg;

    .line 107
    .line 108
    iget v4, v3, Lhvv;->b:I

    .line 109
    .line 110
    and-int/lit8 v4, v4, -0x2

    .line 111
    .line 112
    iput v4, v3, Lhvv;->b:I

    .line 113
    .line 114
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lhvv;

    .line 119
    .line 120
    invoke-virtual {v2}, Lkzi;->e()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_4

    .line 125
    .line 126
    iget-object p0, p0, Lifl;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 127
    .line 128
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 129
    .line 130
    invoke-virtual {v2}, Lkzi;->b()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Ljava/lang/Long;

    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 137
    .line 138
    .line 139
    move-result-wide v4

    .line 140
    sub-long/2addr v0, v4

    .line 141
    invoke-virtual {v3, v0, v1}, Ljava/util/concurrent/TimeUnit;->toHours(J)J

    .line 142
    .line 143
    .line 144
    move-result-wide v0

    .line 145
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-static {v0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_4
    return-object p1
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
