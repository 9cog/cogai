.class final Lopt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loob;


# instance fields
.field final synthetic a:Lond;

.field final synthetic b:I


# direct methods
.method public constructor <init>(Lond;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lopt;->a:Lond;

    .line 2
    .line 3
    iput p2, p0, Lopt;->b:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Object;Loei;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Lops;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lops;

    .line 7
    .line 8
    iget v1, v0, Lops;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lops;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lops;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lops;-><init>(Lopt;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lops;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Lops;->c:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-static {p2}, Lobr;->k(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p2, p0, Lopt;->a:Lond;

    .line 60
    .line 61
    iget p0, p0, Lopt;->b:I

    .line 62
    .line 63
    new-instance v2, Lodg;

    .line 64
    .line 65
    invoke-direct {v2, p0, p1}, Lodg;-><init>(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iput v4, v0, Lops;->c:I

    .line 69
    .line 70
    invoke-interface {p2, v2, v0}, Lond;->f(Ljava/lang/Object;Loei;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eq p0, v1, :cond_e

    .line 75
    .line 76
    :goto_1
    iput v3, v0, Lops;->c:I

    .line 77
    .line 78
    invoke-interface {v0}, Loei;->e()Loeo;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-static {p0}, Lokl;->l(Loeo;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v0}, Logl;->I(Loei;)Loei;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    instance-of p2, p1, Lkotlinx/coroutines/internal/DispatchedContinuation;

    .line 90
    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    check-cast p1, Lkotlinx/coroutines/internal/DispatchedContinuation;

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    const/4 p1, 0x0

    .line 97
    :goto_2
    if-nez p1, :cond_5

    .line 98
    .line 99
    sget-object p0, Locn;->a:Locn;

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_5
    iget-object p2, p1, Lkotlinx/coroutines/internal/DispatchedContinuation;->a:Lokd;

    .line 103
    .line 104
    invoke-virtual {p2, p0}, Lokd;->b(Loeo;)Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_6

    .line 109
    .line 110
    sget-object p2, Locn;->a:Locn;

    .line 111
    .line 112
    invoke-virtual {p1, p0, p2}, Lkotlinx/coroutines/internal/DispatchedContinuation;->a(Loeo;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_6
    new-instance p2, Lomo;

    .line 117
    .line 118
    invoke-direct {p2}, Lomo;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-interface {p0, p2}, Loeo;->plus(Loeo;)Loeo;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    sget-object v2, Locn;->a:Locn;

    .line 126
    .line 127
    invoke-virtual {p1, p0, v2}, Lkotlinx/coroutines/internal/DispatchedContinuation;->a(Loeo;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-boolean p0, p2, Lomo;->b:Z

    .line 131
    .line 132
    if-eqz p0, :cond_a

    .line 133
    .line 134
    sget-object p0, Locn;->a:Locn;

    .line 135
    .line 136
    sget-boolean p2, Lokk;->a:Z

    .line 137
    .line 138
    sget-object p2, Lomh;->a:Ljava/lang/ThreadLocal;

    .line 139
    .line 140
    invoke-static {}, Lomh;->a()Loky;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-virtual {p2}, Loky;->p()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_7

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    invoke-virtual {p2}, Loky;->o()Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-eqz v2, :cond_8

    .line 156
    .line 157
    iput-object p0, p1, Lkotlinx/coroutines/internal/DispatchedContinuation;->c:Ljava/lang/Object;

    .line 158
    .line 159
    iput v4, p1, Lkotlinx/coroutines/internal/DispatchedContinuation;->e:I

    .line 160
    .line 161
    invoke-virtual {p2, p1}, Loky;->m(Lkotlinx/coroutines/DispatchedTask;)V

    .line 162
    .line 163
    .line 164
    sget-object p0, Loeq;->a:Loeq;

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_8
    invoke-virtual {p2, v4}, Loky;->n(Z)V

    .line 168
    .line 169
    .line 170
    :try_start_0
    invoke-virtual {p1}, Lkotlinx/coroutines/DispatchedTask;->run()V

    .line 171
    .line 172
    .line 173
    :cond_9
    invoke-virtual {p2}, Loky;->q()Z

    .line 174
    .line 175
    .line 176
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 177
    if-nez p0, :cond_9

    .line 178
    .line 179
    :goto_3
    invoke-virtual {p2, v4}, Loky;->l(Z)V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :catchall_0
    move-exception p0

    .line 184
    :try_start_1
    invoke-virtual {p1, p0}, Lkotlinx/coroutines/DispatchedTask;->F(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :goto_4
    sget-object p0, Locn;->a:Locn;

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :catchall_1
    move-exception p0

    .line 192
    invoke-virtual {p2, v4}, Loky;->l(Z)V

    .line 193
    .line 194
    .line 195
    throw p0

    .line 196
    :cond_a
    :goto_5
    sget-object p0, Loeq;->a:Loeq;

    .line 197
    .line 198
    :goto_6
    sget-object p1, Loeq;->a:Loeq;

    .line 199
    .line 200
    if-ne p0, p1, :cond_b

    .line 201
    .line 202
    invoke-static {v0}, Logl;->F(Loei;)V

    .line 203
    .line 204
    .line 205
    :cond_b
    sget-object p1, Loeq;->a:Loeq;

    .line 206
    .line 207
    if-eq p0, p1, :cond_c

    .line 208
    .line 209
    sget-object p0, Locn;->a:Locn;

    .line 210
    .line 211
    :cond_c
    if-ne p0, v1, :cond_d

    .line 212
    .line 213
    goto :goto_8

    .line 214
    :cond_d
    :goto_7
    sget-object p0, Locn;->a:Locn;

    .line 215
    .line 216
    return-object p0

    .line 217
    :cond_e
    :goto_8
    return-object v1
    .line 218
    .line 219
    .line 220
    .line 221
.end method
