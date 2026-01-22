.class public final synthetic Liah;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lial;Lhvw;Lhvy;I)V
    .locals 0

    .line 1
    iput p4, p0, Liah;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liah;->c:Ljava/lang/Object;

    iput-object p2, p0, Liah;->a:Ljava/lang/Object;

    iput-object p3, p0, Liah;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lial;Ligi;Ljava/util/Comparator;I)V
    .locals 0

    .line 2
    iput p4, p0, Liah;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liah;->a:Ljava/lang/Object;

    iput-object p2, p0, Liah;->b:Ljava/lang/Object;

    iput-object p3, p0, Liah;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 4

    .line 1
    iget v0, p0, Liah;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Liah;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lial;

    .line 11
    .line 12
    iget-object v2, v0, Lial;->c:Libn;

    .line 13
    .line 14
    check-cast p1, Ligi;

    .line 15
    .line 16
    iget-object v3, p0, Liah;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p0, p0, Liah;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lhvw;

    .line 21
    .line 22
    check-cast v3, Lhvy;

    .line 23
    .line 24
    invoke-virtual {v2, p0, v3}, Libn;->h(Lhvw;Lhvy;)Lman;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Lial;->b(Lman;)Lman;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance v2, Liae;

    .line 33
    .line 34
    invoke-direct {v2, v0, p1, v1}, Liae;-><init>(Lial;Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v0, Lial;->d:Ljava/util/concurrent/Executor;

    .line 38
    .line 39
    invoke-static {p0, v2, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    iget-object v0, p0, Liah;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lial;

    .line 47
    .line 48
    iget-object v2, v0, Lial;->c:Libn;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Boolean;

    .line 51
    .line 52
    iget-object v3, p0, Liah;->b:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object p0, p0, Liah;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p0, Lhvw;

    .line 57
    .line 58
    check-cast v3, Lhvy;

    .line 59
    .line 60
    invoke-virtual {v2, p0, v3}, Libn;->h(Lhvw;Lhvy;)Lman;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance v2, Liag;

    .line 65
    .line 66
    invoke-direct {v2, p1, v1}, Liag;-><init>(Ljava/lang/Boolean;I)V

    .line 67
    .line 68
    .line 69
    iget-object p1, v0, Lial;->d:Ljava/util/concurrent/Executor;

    .line 70
    .line 71
    invoke-static {p0, v2, p1}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_1
    iget-object v0, p0, Liah;->a:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, Lial;

    .line 79
    .line 80
    iget-object v1, v0, Lial;->e:Lhuz;

    .line 81
    .line 82
    check-cast p1, Ligi;

    .line 83
    .line 84
    invoke-interface {v1}, Lhuz;->D()V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Liah;->b:Ljava/lang/Object;

    .line 88
    .line 89
    const-wide/16 v2, 0x2710

    .line 90
    .line 91
    invoke-static {v2, v3}, Liey;->b(J)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    iget-object p0, p0, Liah;->c:Ljava/lang/Object;

    .line 98
    .line 99
    move-object v2, v1

    .line 100
    check-cast v2, Ligi;

    .line 101
    .line 102
    invoke-static {v2, p1, p0}, Ligi;->d(Ligi;Ligi;Ljava/util/Comparator;)Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eqz p0, :cond_2

    .line 107
    .line 108
    iget-object p0, v0, Lial;->a:Liet;

    .line 109
    .line 110
    const/16 p1, 0x452

    .line 111
    .line 112
    invoke-interface {p0, p1}, Liet;->p(I)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    iget-object p0, v0, Lial;->a:Liet;

    .line 117
    .line 118
    const/16 p1, 0x44f

    .line 119
    .line 120
    invoke-interface {p0, p1}, Liet;->p(I)V

    .line 121
    .line 122
    .line 123
    :cond_3
    :goto_0
    check-cast v1, Ligi;

    .line 124
    .line 125
    iget-boolean p0, v1, Ligi;->a:Z

    .line 126
    .line 127
    if-eqz p0, :cond_4

    .line 128
    .line 129
    invoke-virtual {v1}, Ligi;->a()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Ljava/util/List;

    .line 134
    .line 135
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    goto :goto_1

    .line 143
    :cond_4
    invoke-virtual {v1}, Ligi;->b()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    check-cast p0, Ljava/lang/Throwable;

    .line 151
    .line 152
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    :goto_1
    return-object p0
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
