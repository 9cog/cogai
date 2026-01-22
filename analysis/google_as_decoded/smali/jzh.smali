.class public final synthetic Ljzh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljzi;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljzi;ILjava/util/List;I)V
    .locals 0

    .line 1
    iput p4, p0, Ljzh;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzh;->a:Ljzi;

    iput p2, p0, Ljzh;->b:I

    iput-object p3, p0, Ljzh;->c:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljzi;Ljava/util/List;II)V
    .locals 0

    .line 2
    iput p4, p0, Ljzh;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzh;->a:Ljzi;

    iput-object p2, p0, Ljzh;->c:Ljava/util/List;

    iput p3, p0, Ljzh;->b:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    iget v0, p0, Ljzh;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lmpk;

    .line 6
    .line 7
    iget-object v0, p0, Ljzh;->c:Ljava/util/List;

    .line 8
    .line 9
    iget v1, p0, Ljzh;->b:I

    .line 10
    .line 11
    invoke-static {v0}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Ljzg;

    .line 16
    .line 17
    iget-object p0, p0, Ljzh;->a:Ljzi;

    .line 18
    .line 19
    invoke-direct {v3, p0, p1, v1, v0}, Ljzg;-><init>(Ljzi;Lmpk;ILjava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3}, Lkwy;->b(Llzb;)Llzb;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Ljzi;->b:Ljava/util/concurrent/Executor;

    .line 27
    .line 28
    invoke-virtual {v2, p1, p0}, Lngw;->b(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 34
    .line 35
    iget v0, p0, Ljzh;->b:I

    .line 36
    .line 37
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    if-ge v1, v0, :cond_3

    .line 42
    .line 43
    iget-object v2, p0, Ljzh;->c:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/util/concurrent/Future;

    .line 50
    .line 51
    invoke-static {v2}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    iget-object v2, p0, Ljzh;->a:Ljzi;

    .line 64
    .line 65
    iget-object v2, v2, Ljzi;->a:Ljava/util/List;

    .line 66
    .line 67
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Lkac;

    .line 72
    .line 73
    iget-object v3, v2, Lkac;->d:Llab;

    .line 74
    .line 75
    invoke-interface {v3}, Llab;->a()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_1

    .line 86
    .line 87
    sget-object v2, Lmai;->a:Lman;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    new-instance v3, Ljzy;

    .line 91
    .line 92
    const/4 v4, 0x1

    .line 93
    invoke-direct {v3, v2, v4}, Ljzy;-><init>(Lkac;I)V

    .line 94
    .line 95
    .line 96
    iget-object v2, v2, Lkac;->b:Ljava/util/concurrent/Executor;

    .line 97
    .line 98
    invoke-static {v3, v2}, Lmgb;->M(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :goto_1
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    invoke-static {p1}, Lmgb;->U(Ljava/lang/Iterable;)Lngw;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    new-instance p1, Llzd;

    .line 113
    .line 114
    invoke-direct {p1}, Llzd;-><init>()V

    .line 115
    .line 116
    .line 117
    sget-object v0, Llzj;->a:Llzj;

    .line 118
    .line 119
    invoke-virtual {p0, p1, v0}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0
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
