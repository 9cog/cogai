.class final Lnxy;
.super Lnyb;
.source "PG"


# instance fields
.field final synthetic a:Lnyc;


# direct methods
.method public constructor <init>(Lnyc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnxy;->a:Lnyc;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lnyb;-><init>(Lnyc;)V

    .line 4
    .line 5
    .line 6
    sget p0, Lobq;->a:I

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
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    new-instance v0, Loyj;

    .line 2
    .line 3
    invoke-direct {v0}, Loyj;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Lobq;->a:I

    .line 7
    .line 8
    iget-object v1, p0, Lnxy;->a:Lnyc;

    .line 9
    .line 10
    iget-object v1, v1, Lnyc;->a:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget-object v2, p0, Lnxy;->a:Lnyc;

    .line 14
    .line 15
    iget-object v2, v2, Lnyc;->b:Loyj;

    .line 16
    .line 17
    invoke-virtual {v2}, Loyj;->g()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v0, v2, v3, v4}, Loyj;->bV(Loyj;J)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lnxy;->a:Lnyc;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    iput-boolean v3, v2, Lnyc;->d:Z

    .line 28
    .line 29
    iget v2, v2, Lnyc;->i:I

    .line 30
    .line 31
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 32
    iget-object v1, p0, Lnxy;->a:Lnyc;

    .line 33
    .line 34
    iget-object v1, v1, Lnyc;->f:Lozg;

    .line 35
    .line 36
    iget-wide v3, v0, Loyj;->b:J

    .line 37
    .line 38
    invoke-interface {v1, v0, v3, v4}, Lozg;->bV(Loyj;J)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lnxy;->a:Lnyc;

    .line 42
    .line 43
    iget-object v0, v0, Lnyc;->a:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v0

    .line 46
    :try_start_1
    iget-object p0, p0, Lnxy;->a:Lnyc;

    .line 47
    .line 48
    iget v1, p0, Lnyc;->i:I

    .line 49
    .line 50
    sub-int/2addr v1, v2

    .line 51
    iput v1, p0, Lnyc;->i:I

    .line 52
    .line 53
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p0

    .line 58
    :catchall_1
    move-exception p0

    .line 59
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    throw p0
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
