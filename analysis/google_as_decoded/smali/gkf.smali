.class public final synthetic Lgkf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lgkj;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lgkj;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgkf;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgkf;->a:Lgkj;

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
    .locals 6

    .line 1
    iget v0, p0, Lgkf;->b:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x3

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lict;

    .line 9
    .line 10
    iget-object v0, p1, Lict;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lbjt;

    .line 13
    .line 14
    iget v0, v0, Lbjt;->c:I

    .line 15
    .line 16
    invoke-static {v0}, Lbjs;->b(I)Lbjs;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    sget-object v0, Lbjs;->a:Lbjs;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0}, Lbjs;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    if-eq v0, v2, :cond_2

    .line 31
    .line 32
    if-eq v0, v1, :cond_2

    .line 33
    .line 34
    if-eq v0, v3, :cond_3

    .line 35
    .line 36
    const/4 p0, 0x4

    .line 37
    if-eq v0, p0, :cond_1

    .line 38
    .line 39
    sget-object p0, Lgjv;->d:Lgjv;

    .line 40
    .line 41
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sget-object p0, Lgjv;->e:Lgjv;

    .line 47
    .line 48
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object p0, p0, Lgkf;->a:Lgkj;

    .line 54
    .line 55
    iget-object p1, p1, Lict;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lkzi;

    .line 58
    .line 59
    invoke-virtual {p1}, Lkzi;->b()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lman;

    .line 64
    .line 65
    new-instance v0, Lgkh;

    .line 66
    .line 67
    invoke-direct {v0}, Lgkh;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lgkj;->c:Lmar;

    .line 71
    .line 72
    invoke-static {p1, v0, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    sget-object p0, Lgjv;->c:Lgjv;

    .line 78
    .line 79
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :goto_0
    return-object p0

    .line 84
    :cond_4
    check-cast p1, Ljlg;

    .line 85
    .line 86
    iget-object v0, p1, Ljlg;->a:Llgq;

    .line 87
    .line 88
    sget-object v4, Ljlp;->a:Llph;

    .line 89
    .line 90
    invoke-static {v0}, Ljro;->k(Llgh;)Llhz;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object p0, p0, Lgkf;->a:Lgkj;

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Lgkj;->g(Llgh;)Lman;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v4, p1, Ljlg;->b:Llgq;

    .line 101
    .line 102
    invoke-virtual {p0, v4}, Lgkj;->g(Llgh;)Lman;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    iget-object p1, p1, Ljlg;->c:Llgq;

    .line 107
    .line 108
    invoke-static {p1}, Ljro;->k(Llgh;)Llhz;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p0, p1}, Lgkj;->g(Llgh;)Lman;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    new-array v3, v3, [Lman;

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    aput-object v0, v3, v5

    .line 120
    .line 121
    aput-object v4, v3, v2

    .line 122
    .line 123
    aput-object p1, v3, v1

    .line 124
    .line 125
    invoke-static {v3}, Lknj;->L([Lman;)Lbdy;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    new-instance v2, Lgkc;

    .line 130
    .line 131
    invoke-direct {v2, v0, v4, p1}, Lgkc;-><init>(Lman;Lman;Lman;)V

    .line 132
    .line 133
    .line 134
    iget-object p0, p0, Lgkj;->c:Lmar;

    .line 135
    .line 136
    invoke-virtual {v1, v2, p0}, Lbdy;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0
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
