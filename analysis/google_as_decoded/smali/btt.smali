.class public abstract Lbtt;
.super Landroid/app/Service;
.source "PG"

# interfaces
.implements Lndy;


# instance fields
.field private volatile a:Lndr;

.field private final b:Ljava/lang/Object;

.field private c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lbtt;->b:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lbtt;->c:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic aV()Lndx;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbtt;->g()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    invoke-virtual {p0}, Lbtt;->g()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lndr;->bh()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final g()Lndr;
    .locals 2

    .line 1
    iget-object v0, p0, Lbtt;->a:Lndr;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lbtt;->b:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lbtt;->a:Lndr;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lndr;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lndr;-><init>(Landroid/app/Service;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lbtt;->a:Lndr;

    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Lbtt;->a:Lndr;

    .line 25
    .line 26
    return-object p0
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

.method public onCreate()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lbtt;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lbtt;->c:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lbtt;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 14
    .line 15
    check-cast v0, Lbkb;

    .line 16
    .line 17
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 18
    .line 19
    iget-object v2, v2, Lbkc;->F:Lneh;

    .line 20
    .line 21
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lhnd;

    .line 26
    .line 27
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 28
    .line 29
    iget-object v2, v2, Lbkc;->fZ:Lneh;

    .line 30
    .line 31
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lhdy;

    .line 36
    .line 37
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->b:Lhdy;

    .line 38
    .line 39
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 40
    .line 41
    iget-object v2, v2, Lbkc;->gd:Lneh;

    .line 42
    .line 43
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->d:Lnco;

    .line 48
    .line 49
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 50
    .line 51
    iget-object v2, v2, Lbkc;->ge:Lneh;

    .line 52
    .line 53
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e:Lnco;

    .line 58
    .line 59
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 60
    .line 61
    iget-object v2, v2, Lbkc;->o:Lneh;

    .line 62
    .line 63
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->f:Lnco;

    .line 68
    .line 69
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 70
    .line 71
    iget-object v2, v2, Lbkc;->gf:Lneh;

    .line 72
    .line 73
    invoke-static {v2}, Lnec;->b(Lneh;)Lnco;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->g:Lnco;

    .line 78
    .line 79
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 80
    .line 81
    iget-object v2, v2, Lbkc;->i:Lneh;

    .line 82
    .line 83
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lehd;

    .line 88
    .line 89
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->i:Lehd;

    .line 90
    .line 91
    invoke-static {}, Ldxc;->b()Lmar;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->j:Lmar;

    .line 96
    .line 97
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 98
    .line 99
    iget-object v2, v2, Lbkc;->gg:Lneh;

    .line 100
    .line 101
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Lhgz;

    .line 106
    .line 107
    iget-object v0, v0, Lbkb;->e:Lbkc;

    .line 108
    .line 109
    iget-object v0, v0, Lbkc;->cb:Lneh;

    .line 110
    .line 111
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Leqg;

    .line 116
    .line 117
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->k:Leqg;

    .line 118
    .line 119
    :cond_0
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 120
    .line 121
    .line 122
    return-void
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
