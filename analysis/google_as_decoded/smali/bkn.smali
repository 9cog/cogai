.class public Lbkn;
.super Landroid/app/Application;
.source "PG"

# interfaces
.implements Lndy;


# instance fields
.field private a:Z

.field private final b:Lndh;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lbkn;->a:Z

    .line 6
    .line 7
    new-instance v0, Lndh;

    .line 8
    .line 9
    new-instance v1, Lpac;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Lndh;-><init>(Lpac;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lbkn;->b:Lndh;

    .line 19
    .line 20
    return-void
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
.end method


# virtual methods
.method public final synthetic aV()Lndx;
    .locals 0

    .line 1
    iget-object p0, p0, Lbkn;->b:Lndh;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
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
.end method

.method public final bh()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lbkn;->b:Lndh;

    .line 2
    .line 3
    invoke-virtual {p0}, Lndh;->bh()Ljava/lang/Object;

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

.method public onCreate()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lbkn;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lbkn;->a:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lbkn;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;

    .line 14
    .line 15
    new-instance v2, Lbjw;

    .line 16
    .line 17
    invoke-direct {v2}, Lbjw;-><init>()V

    .line 18
    .line 19
    .line 20
    check-cast v0, Lbkc;

    .line 21
    .line 22
    iget-object v3, v0, Lbkc;->D:Lneh;

    .line 23
    .line 24
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    iput-object v3, v2, Lbjw;->a:Lnco;

    .line 29
    .line 30
    sget-object v3, Lnei;->a:Lned;

    .line 31
    .line 32
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iput-object v3, v2, Lbjw;->b:Lnco;

    .line 37
    .line 38
    sget-object v3, Lnei;->a:Lned;

    .line 39
    .line 40
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iput-object v3, v2, Lbjw;->c:Lnco;

    .line 45
    .line 46
    iget-object v3, v0, Lbkc;->bU:Lneh;

    .line 47
    .line 48
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iput-object v3, v2, Lbjw;->d:Lnco;

    .line 53
    .line 54
    sget-object v3, Lnei;->a:Lned;

    .line 55
    .line 56
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iput-object v3, v2, Lbjw;->e:Lnco;

    .line 61
    .line 62
    iget-object v3, v0, Lbkc;->bY:Lneh;

    .line 63
    .line 64
    invoke-static {v3}, Lnec;->b(Lneh;)Lnco;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iput-object v3, v2, Lbjw;->f:Lnco;

    .line 69
    .line 70
    iget-object v3, v0, Lbkc;->cb:Lneh;

    .line 71
    .line 72
    invoke-interface {v3}, Lneh;->a()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Leqg;

    .line 77
    .line 78
    iput-object v3, v2, Lbjw;->g:Leqg;

    .line 79
    .line 80
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->a:Lbjw;

    .line 81
    .line 82
    new-instance v2, Lbke;

    .line 83
    .line 84
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-static {v3}, Logl;->V(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v4, v0, Lbkc;->cc:Lneh;

    .line 92
    .line 93
    invoke-static {v4}, Lnec;->b(Lneh;)Lnco;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    iget-object v5, v0, Lbkc;->ce:Lneh;

    .line 98
    .line 99
    invoke-interface {v5}, Lneh;->a()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    check-cast v5, Lhdy;

    .line 104
    .line 105
    invoke-virtual {v0}, Lbkc;->e()Leff;

    .line 106
    .line 107
    .line 108
    invoke-direct {v2, v3, v4, v5}, Lbke;-><init>(Ljava/lang/Thread$UncaughtExceptionHandler;Lnco;Lhdy;)V

    .line 109
    .line 110
    .line 111
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->b:Lbke;

    .line 112
    .line 113
    iget-object v2, v0, Lbkc;->cq:Lneh;

    .line 114
    .line 115
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Laql;

    .line 120
    .line 121
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->c:Laql;

    .line 122
    .line 123
    iget-object v2, v0, Lbkc;->cr:Lneh;

    .line 124
    .line 125
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->d:Lnco;

    .line 130
    .line 131
    iget-object v2, v0, Lbkc;->cs:Lneh;

    .line 132
    .line 133
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 134
    .line 135
    .line 136
    iget-object v2, v0, Lbkc;->cu:Lneh;

    .line 137
    .line 138
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Lhdy;

    .line 143
    .line 144
    iget-object v0, v0, Lbkc;->cy:Lneh;

    .line 145
    .line 146
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lftc;

    .line 151
    .line 152
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->e:Lftc;

    .line 153
    .line 154
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 155
    .line 156
    .line 157
    return-void
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
