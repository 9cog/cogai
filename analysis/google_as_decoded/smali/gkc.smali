.class public final synthetic Lgkc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lman;

.field public final synthetic b:Lman;

.field public final synthetic c:Lman;


# direct methods
.method public synthetic constructor <init>(Lman;Lman;Lman;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgkc;->a:Lman;

    .line 5
    .line 6
    iput-object p2, p0, Lgkc;->b:Lman;

    .line 7
    .line 8
    iput-object p3, p0, Lgkc;->c:Lman;

    .line 9
    .line 10
    return-void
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
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lgkj;->a:Llph;

    .line 2
    .line 3
    sget-object v0, Lgkm;->a:Lgkm;

    .line 4
    .line 5
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lgkc;->a:Lman;

    .line 10
    .line 11
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Iterable;

    .line 16
    .line 17
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 18
    .line 19
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lmns;->o()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 29
    .line 30
    check-cast v2, Lgkm;

    .line 31
    .line 32
    iget-object v3, v2, Lgkm;->b:Lmoo;

    .line 33
    .line 34
    invoke-interface {v3}, Lmoo;->c()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    invoke-static {v3}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iput-object v3, v2, Lgkm;->b:Lmoo;

    .line 45
    .line 46
    :cond_1
    iget-object v3, p0, Lgkc;->b:Lman;

    .line 47
    .line 48
    iget-object v2, v2, Lgkm;->b:Lmoo;

    .line 49
    .line 50
    invoke-static {v1, v2}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v3}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Ljava/lang/Iterable;

    .line 58
    .line 59
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 60
    .line 61
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    invoke-virtual {v0}, Lmns;->o()V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 71
    .line 72
    check-cast v2, Lgkm;

    .line 73
    .line 74
    iget-object v3, v2, Lgkm;->c:Lmoo;

    .line 75
    .line 76
    invoke-interface {v3}, Lmoo;->c()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_3

    .line 81
    .line 82
    invoke-static {v3}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iput-object v3, v2, Lgkm;->c:Lmoo;

    .line 87
    .line 88
    :cond_3
    iget-object p0, p0, Lgkc;->c:Lman;

    .line 89
    .line 90
    iget-object v2, v2, Lgkm;->c:Lmoo;

    .line 91
    .line 92
    invoke-static {v1, v2}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljava/lang/Iterable;

    .line 100
    .line 101
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 102
    .line 103
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_4

    .line 108
    .line 109
    invoke-virtual {v0}, Lmns;->o()V

    .line 110
    .line 111
    .line 112
    :cond_4
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 113
    .line 114
    check-cast v1, Lgkm;

    .line 115
    .line 116
    iget-object v2, v1, Lgkm;->d:Lmoo;

    .line 117
    .line 118
    invoke-interface {v2}, Lmoo;->c()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-nez v3, :cond_5

    .line 123
    .line 124
    invoke-static {v2}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    iput-object v2, v1, Lgkm;->d:Lmoo;

    .line 129
    .line 130
    :cond_5
    iget-object v1, v1, Lgkm;->d:Lmoo;

    .line 131
    .line 132
    invoke-static {p0, v1}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Lgkm;

    .line 140
    .line 141
    return-object p0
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
