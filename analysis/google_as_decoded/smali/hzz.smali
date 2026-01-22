.class public final synthetic Lhzz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Liac;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Liac;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhzz;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhzz;->a:Liac;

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
    .locals 3

    .line 1
    iget v0, p0, Lhzz;->b:I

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
    iget-object p0, p0, Lhzz;->a:Liac;

    .line 9
    .line 10
    check-cast p1, Ligi;

    .line 11
    .line 12
    iget-object v0, p0, Liac;->a:Libf;

    .line 13
    .line 14
    invoke-virtual {v0}, Libf;->e()Lman;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Liac;->n(Lman;)Lman;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lhzx;

    .line 23
    .line 24
    const/4 v2, 0x6

    .line 25
    invoke-direct {v1, p0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 29
    .line 30
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    iget-object p0, p0, Lhzz;->a:Liac;

    .line 36
    .line 37
    check-cast p1, Ligi;

    .line 38
    .line 39
    iget-object v0, p0, Liac;->a:Libf;

    .line 40
    .line 41
    invoke-virtual {v0}, Libf;->b()Lman;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Liac;->n(Lman;)Lman;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lhzx;

    .line 50
    .line 51
    const/16 v2, 0xb

    .line 52
    .line 53
    invoke-direct {v1, p0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 57
    .line 58
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_1
    iget-object p0, p0, Lhzz;->a:Liac;

    .line 64
    .line 65
    check-cast p1, Ligi;

    .line 66
    .line 67
    iget-object v0, p0, Liac;->a:Libf;

    .line 68
    .line 69
    invoke-virtual {v0}, Libf;->k()Lman;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, v0}, Liac;->n(Lman;)Lman;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Lhzx;

    .line 78
    .line 79
    const/4 v2, 0x3

    .line 80
    invoke-direct {v1, p0, p1, v2}, Lhzx;-><init>(Liac;Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Liac;->b:Ljava/util/concurrent/Executor;

    .line 84
    .line 85
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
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
