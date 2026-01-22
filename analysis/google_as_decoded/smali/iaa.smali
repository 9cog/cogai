.class public final synthetic Liaa;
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
.method public synthetic constructor <init>(Liac;Lhvs;Lhvj;I)V
    .locals 0

    .line 1
    iput p4, p0, Liaa;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liaa;->a:Ljava/lang/Object;

    iput-object p2, p0, Liaa;->b:Ljava/lang/Object;

    iput-object p3, p0, Liaa;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Liac;Ligi;Ljava/util/Comparator;I)V
    .locals 0

    .line 2
    iput p4, p0, Liaa;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liaa;->c:Ljava/lang/Object;

    iput-object p2, p0, Liaa;->b:Ljava/lang/Object;

    iput-object p3, p0, Liaa;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    iget v0, p0, Liaa;->d:I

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
    check-cast p1, Ligi;

    .line 9
    .line 10
    iget-object v0, p0, Liaa;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v1, p0, Liaa;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object p0, p0, Liaa;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Liac;

    .line 17
    .line 18
    check-cast v1, Ligi;

    .line 19
    .line 20
    const/16 v2, 0x444

    .line 21
    .line 22
    invoke-virtual {p0, v1, p1, v0, v2}, Liac;->p(Ligi;Ligi;Ljava/util/Comparator;I)Lman;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    check-cast p1, Ligi;

    .line 28
    .line 29
    iget-object v0, p0, Liaa;->a:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v1, p0, Liaa;->b:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object p0, p0, Liaa;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Liac;

    .line 36
    .line 37
    check-cast v1, Ligi;

    .line 38
    .line 39
    const/16 v2, 0x445

    .line 40
    .line 41
    invoke-virtual {p0, v1, p1, v0, v2}, Liac;->p(Ligi;Ligi;Ljava/util/Comparator;I)Lman;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    iget-object v0, p0, Liaa;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Liac;

    .line 49
    .line 50
    iget-object v1, v0, Liac;->a:Libf;

    .line 51
    .line 52
    check-cast p1, Ligi;

    .line 53
    .line 54
    iget-object v2, p0, Liaa;->c:Ljava/lang/Object;

    .line 55
    .line 56
    iget-object p0, p0, Liaa;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lhvs;

    .line 59
    .line 60
    check-cast v2, Lhvj;

    .line 61
    .line 62
    invoke-virtual {v1, p0, v2}, Libf;->l(Lhvs;Lhvj;)Lman;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p0}, Liac;->n(Lman;)Lman;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance v1, Lhzx;

    .line 71
    .line 72
    const/4 v2, 0x7

    .line 73
    invoke-direct {v1, v0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 77
    .line 78
    invoke-static {p0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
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
