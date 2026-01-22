.class public final synthetic Lhws;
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
.method public synthetic constructor <init>(Lhxj;Lhvb;Lhvs;I)V
    .locals 0

    .line 1
    iput p4, p0, Lhws;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhws;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhws;->b:Ljava/lang/Object;

    iput-object p3, p0, Lhws;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhxj;Lhvs;Lkzi;I)V
    .locals 0

    .line 2
    iput p4, p0, Lhws;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhws;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhws;->b:Ljava/lang/Object;

    iput-object p3, p0, Lhws;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lhxj;Licm;Lhvd;I)V
    .locals 0

    .line 3
    iput p4, p0, Lhws;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhws;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhws;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhws;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 8

    .line 1
    iget v0, p0, Lhws;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    move-object v4, p1

    .line 12
    check-cast v4, Lhvj;

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    sget p1, Liey;->a:I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget p1, Liey;->a:I

    .line 20
    .line 21
    :goto_0
    iget-object p1, p0, Lhws;->a:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v0, p0, Lhws;->b:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object p0, p0, Lhws;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lhvb;

    .line 28
    .line 29
    iget-boolean v7, v0, Lhvb;->e:Z

    .line 30
    .line 31
    iget-boolean v6, v0, Lhvb;->d:Z

    .line 32
    .line 33
    move-object v2, p0

    .line 34
    check-cast v2, Lhxj;

    .line 35
    .line 36
    move-object v3, p1

    .line 37
    check-cast v3, Lhvs;

    .line 38
    .line 39
    const/4 v5, 0x1

    .line 40
    invoke-virtual/range {v2 .. v7}, Lhxj;->m(Lhvs;Lhvj;ZZZ)Lman;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 46
    .line 47
    iget-object p1, p0, Lhws;->a:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lhxj;

    .line 50
    .line 51
    iget-object v0, p1, Lhxj;->h:Llzc;

    .line 52
    .line 53
    iget-object p1, p1, Lhxj;->d:Liba;

    .line 54
    .line 55
    iget-object v1, p0, Lhws;->c:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object p0, p0, Lhws;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lhvs;

    .line 60
    .line 61
    check-cast v1, Lkzi;

    .line 62
    .line 63
    invoke-virtual {p1, p0, v1, v0}, Liba;->c(Lhvs;Lkzi;Llzc;)Lman;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_2
    iget-object v0, p0, Lhws;->c:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Licm;

    .line 71
    .line 72
    iget-object v2, v0, Licm;->a:Lhvs;

    .line 73
    .line 74
    check-cast p1, Llgl;

    .line 75
    .line 76
    iget-boolean v4, v2, Lhvs;->f:Z

    .line 77
    .line 78
    iget-object v1, p0, Lhws;->a:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v3, v0, Licm;->b:Lhvj;

    .line 81
    .line 82
    iget-object p0, p0, Lhws;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Lhvd;

    .line 85
    .line 86
    iget-boolean v5, p0, Lhvd;->f:Z

    .line 87
    .line 88
    iget-boolean v6, p0, Lhvd;->g:Z

    .line 89
    .line 90
    move-object p0, v1

    .line 91
    check-cast p0, Lhxj;

    .line 92
    .line 93
    move-object v1, p0

    .line 94
    invoke-virtual/range {v1 .. v6}, Lhxj;->m(Lhvs;Lhvj;ZZZ)Lman;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Lhwq;

    .line 99
    .line 100
    const/4 v2, 0x3

    .line 101
    invoke-direct {v1, p1, v2}, Lhwq;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 105
    .line 106
    invoke-static {v0, v1, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_3
    check-cast p1, Ljava/lang/Void;

    .line 112
    .line 113
    iget-object p1, p0, Lhws;->a:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p1, Lhxj;

    .line 116
    .line 117
    iget-object v0, p1, Lhxj;->h:Llzc;

    .line 118
    .line 119
    iget-object p1, p1, Lhxj;->d:Liba;

    .line 120
    .line 121
    iget-object v1, p0, Lhws;->c:Ljava/lang/Object;

    .line 122
    .line 123
    iget-object p0, p0, Lhws;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p0, Lhvs;

    .line 126
    .line 127
    check-cast v1, Lkzi;

    .line 128
    .line 129
    invoke-virtual {p1, p0, v1, v0}, Liba;->c(Lhvs;Lkzi;Llzc;)Lman;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0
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
