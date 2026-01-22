.class public final Ljzi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljzi;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Ljzi;->b:Ljava/util/concurrent/Executor;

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
.method public final bridge synthetic a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    iget-object v0, p0, Ljzi;->a:Ljava/util/List;

    .line 2
    .line 3
    check-cast p1, Lpac;

    .line 4
    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    check-cast v0, Llmc;

    .line 8
    .line 9
    iget v0, v0, Llmc;->c:I

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Ljzi;->a:Ljava/util/List;

    .line 15
    .line 16
    check-cast v2, Llgq;

    .line 17
    .line 18
    invoke-virtual {v2}, Llgq;->D()Llnr;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lkac;

    .line 34
    .line 35
    new-instance v5, Ljzy;

    .line 36
    .line 37
    invoke-direct {v5, v3, v4}, Ljzy;-><init>(Lkac;I)V

    .line 38
    .line 39
    .line 40
    iget-object v3, v3, Lkac;->b:Ljava/util/concurrent/Executor;

    .line 41
    .line 42
    invoke-static {v5, v3}, Lmgb;->M(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v2, Ljzh;

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    invoke-direct {v2, p0, v1, v0, v3}, Ljzh;-><init>(Ljzi;Ljava/util/List;II)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, Lkwy;->c(Llzc;)Llzc;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v3, p1, Lpac;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v3, Lkas;

    .line 63
    .line 64
    iget-object v3, v3, Lkas;->c:Lkvd;

    .line 65
    .line 66
    sget-object v5, Llzj;->a:Llzj;

    .line 67
    .line 68
    invoke-virtual {v3}, Lkvd;->c()Lman;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v3}, Lmgb;->J(Lman;)Lman;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    new-instance v6, Lkar;

    .line 77
    .line 78
    invoke-direct {v6, p1, v2, v5, v4}, Lkar;-><init>(Ljava/lang/Object;Llzc;Ljava/util/concurrent/Executor;I)V

    .line 79
    .line 80
    .line 81
    invoke-static {v6}, Lkwy;->c(Llzc;)Llzc;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object v2, Llzj;->a:Llzj;

    .line 86
    .line 87
    invoke-static {v3, p1, v2}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Lhfc;->z(Lman;)Lman;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance v2, Ljzh;

    .line 96
    .line 97
    invoke-direct {v2, p0, v0, v1, v4}, Ljzh;-><init>(Ljzi;ILjava/util/List;I)V

    .line 98
    .line 99
    .line 100
    invoke-static {v2}, Lkwy;->c(Llzc;)Llzc;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    sget-object v0, Llzj;->a:Llzj;

    .line 105
    .line 106
    invoke-static {p1, p0, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0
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
