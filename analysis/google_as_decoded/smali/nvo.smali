.class final Lnvo;
.super Lngc;
.source "PG"


# instance fields
.field b:J

.field final synthetic c:Lnvy;

.field private final d:Lnvw;


# direct methods
.method public constructor <init>(Lnvy;Lnvw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnvo;->c:Lnvy;

    .line 2
    .line 3
    invoke-direct {p0}, Lngc;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lnvo;->d:Lnvw;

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
.method public final W(J)V
    .locals 8

    .line 1
    iget-object v0, p0, Lnvo;->c:Lnvy;

    .line 2
    .line 3
    iget-object v0, v0, Lnvy;->q:Lnvs;

    .line 4
    .line 5
    iget-object v0, v0, Lnvs;->f:Lnvw;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget-object v0, p0, Lnvo;->c:Lnvy;

    .line 11
    .line 12
    iget-object v0, v0, Lnvy;->l:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    iget-object v1, p0, Lnvo;->c:Lnvy;

    .line 16
    .line 17
    iget-object v1, v1, Lnvy;->q:Lnvs;

    .line 18
    .line 19
    iget-object v1, v1, Lnvs;->f:Lnvw;

    .line 20
    .line 21
    if-nez v1, :cond_7

    .line 22
    .line 23
    iget-object v1, p0, Lnvo;->d:Lnvw;

    .line 24
    .line 25
    iget-boolean v2, v1, Lnvw;->b:Z

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    iget-wide v2, p0, Lnvo;->b:J

    .line 31
    .line 32
    add-long/2addr v2, p1

    .line 33
    iput-wide v2, p0, Lnvo;->b:J

    .line 34
    .line 35
    iget-object p1, p0, Lnvo;->c:Lnvy;

    .line 36
    .line 37
    iget-wide v4, p1, Lnvy;->u:J

    .line 38
    .line 39
    cmp-long p2, v2, v4

    .line 40
    .line 41
    if-gtz p2, :cond_2

    .line 42
    .line 43
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :cond_2
    iget-wide v6, p1, Lnvy;->m:J

    .line 46
    .line 47
    cmp-long p2, v2, v6

    .line 48
    .line 49
    const/4 v6, 0x1

    .line 50
    if-lez p2, :cond_3

    .line 51
    .line 52
    iput-boolean v6, v1, Lnvw;->c:Z

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    iget-object p1, p1, Lnvy;->F:Lnzl;

    .line 56
    .line 57
    sub-long/2addr v2, v4

    .line 58
    invoke-virtual {p1, v2, v3}, Lnzl;->a(J)J

    .line 59
    .line 60
    .line 61
    move-result-wide p1

    .line 62
    iget-object v1, p0, Lnvo;->c:Lnvy;

    .line 63
    .line 64
    iget-wide v2, p0, Lnvo;->b:J

    .line 65
    .line 66
    iput-wide v2, v1, Lnvy;->u:J

    .line 67
    .line 68
    iget-wide v1, v1, Lnvy;->n:J

    .line 69
    .line 70
    cmp-long p1, p1, v1

    .line 71
    .line 72
    if-lez p1, :cond_4

    .line 73
    .line 74
    iget-object p1, p0, Lnvo;->d:Lnvw;

    .line 75
    .line 76
    iput-boolean v6, p1, Lnvw;->c:Z

    .line 77
    .line 78
    :cond_4
    :goto_0
    iget-object p1, p0, Lnvo;->d:Lnvw;

    .line 79
    .line 80
    iget-boolean p2, p1, Lnvw;->c:Z

    .line 81
    .line 82
    if-eqz p2, :cond_5

    .line 83
    .line 84
    iget-object p0, p0, Lnvo;->c:Lnvy;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lnvy;->q(Lnvw;)Ljava/lang/Runnable;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    goto :goto_1

    .line 91
    :cond_5
    const/4 p0, 0x0

    .line 92
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    if-eqz p0, :cond_6

    .line 94
    .line 95
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 96
    .line 97
    .line 98
    :cond_6
    :goto_2
    return-void

    .line 99
    :cond_7
    :goto_3
    :try_start_1
    monitor-exit v0

    .line 100
    return-void

    .line 101
    :catchall_0
    move-exception p0

    .line 102
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    throw p0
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
