.class public final synthetic Lhzk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lhzv;Lhvs;I)V
    .locals 0

    .line 1
    iput p3, p0, Lhzk;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzk;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhzk;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lman;Lman;I)V
    .locals 0

    .line 2
    iput p3, p0, Lhzk;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzk;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhzk;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Lman;
    .locals 5

    .line 1
    iget v0, p0, Lhzk;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lhzk;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lhzk;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lhzv;

    .line 10
    .line 11
    check-cast v0, Lhvs;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v0, v1}, Lhzv;->g(Lhvs;Z)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-virtual {p0, v0, v3}, Lhzv;->g(Lhvs;Z)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v4, 0x2

    .line 24
    new-array v4, v4, [Lman;

    .line 25
    .line 26
    aput-object v2, v4, v1

    .line 27
    .line 28
    aput-object v0, v4, v3

    .line 29
    .line 30
    invoke-static {v4}, Lgsc;->I([Lman;)Lggp;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    new-instance v4, Lhzk;

    .line 35
    .line 36
    invoke-direct {v4, v2, v0, v1}, Lhzk;-><init>(Lman;Lman;I)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 40
    .line 41
    invoke-virtual {v3, v4, p0}, Lggp;->n(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    iget-object v0, p0, Lhzk;->a:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lhvj;

    .line 53
    .line 54
    iget-object p0, p0, Lhzk;->b:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-static {p0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lhvj;

    .line 61
    .line 62
    new-instance v1, Licn;

    .line 63
    .line 64
    invoke-direct {v1, v0, p0}, Licn;-><init>(Lhvj;Lhvj;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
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
