.class public abstract Lium;
.super Litw;
.source "PG"


# instance fields
.field private a:Liuf;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Litw;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method protected d()Lmar;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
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

.method protected e()Ljava/util/List;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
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

.method protected f()Livr;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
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

.method protected final i()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lium;->m()Liuf;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Liun;->a:Limh;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, v0, v1, v2}, Liuf;->b(Limh;ZLjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final l()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lium;->m()Liuf;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Liun;->a:Limh;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Liuf;->c(Limh;)V

    .line 8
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
.end method

.method final m()Liuf;
    .locals 5

    .line 1
    iget-object v0, p0, Lium;->a:Liuf;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lium;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lium;->d()Lmar;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Lium;->e()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3, v1}, Lhgz;->o(Ljava/util/List;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v2, v1}, Lhgz;->n(Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/List;)Liri;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, v1, Liri;->d:Lilm;

    .line 30
    .line 31
    sget-object v3, Livl;->a:Lilm;

    .line 32
    .line 33
    new-instance v4, Liuu;

    .line 34
    .line 35
    invoke-direct {v4, v3}, Liuu;-><init>(Lilm;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v2, v4}, Lilk;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Loto;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-direct {v2, v3}, Loto;-><init>([B)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Lipi;->b(Landroid/content/Context;)Lipi;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v4, Lidq;

    .line 52
    .line 53
    invoke-direct {v4, v0}, Lidq;-><init>(Liod;)V

    .line 54
    .line 55
    .line 56
    iput-object v4, v2, Loto;->a:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-virtual {p0}, Lium;->d()Lmar;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v2, v0}, Loto;->f(Lmar;)V

    .line 63
    .line 64
    .line 65
    iput-object v3, v2, Loto;->c:Ljava/lang/Object;

    .line 66
    .line 67
    invoke-virtual {p0}, Lium;->f()Livr;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v2, v0}, Loto;->g(Livr;)V

    .line 72
    .line 73
    .line 74
    iput-object v1, v2, Loto;->d:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-virtual {v2}, Loto;->e()Liuh;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    new-instance v1, Liul;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Liul;-><init>(Lium;)V

    .line 83
    .line 84
    .line 85
    new-instance v2, Liuf;

    .line 86
    .line 87
    invoke-direct {v2, v0, v1}, Liuf;-><init>(Liuh;Liug;)V

    .line 88
    .line 89
    .line 90
    iput-object v2, p0, Lium;->a:Liuf;

    .line 91
    .line 92
    :cond_0
    iget-object p0, p0, Lium;->a:Liuf;

    .line 93
    .line 94
    return-object p0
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
