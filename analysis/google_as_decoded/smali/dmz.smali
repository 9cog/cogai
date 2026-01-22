.class public final synthetic Ldmz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldmz;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldmz;->a:Ljava/lang/Object;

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
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Ldmz;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Ldmz;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ldni;

    .line 14
    .line 15
    iget-object v0, p0, Ldni;->b:Ldnn;

    .line 16
    .line 17
    iget-object v0, v0, Ldnn;->j:Ldnm;

    .line 18
    .line 19
    invoke-virtual {v0}, Ldnm;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x5

    .line 24
    if-eq v0, v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x6

    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object v0, p0, Ldni;->b:Ldnn;

    .line 31
    .line 32
    iget-object p0, p0, Ldni;->a:Ldnl;

    .line 33
    .line 34
    iget-object p0, p0, Ldnl;->c:Ldkh;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ldnn;->T(Ldkh;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object p0, p0, Ldmz;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Ldnn;

    .line 43
    .line 44
    iget-object v0, p0, Ldnn;->f:Ldmq;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Ldmq;->g()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object v0, p0, Ldnn;->f:Ldmq;

    .line 55
    .line 56
    invoke-virtual {v0}, Ldmq;->c()V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Ldnn;->f:Ldmq;

    .line 60
    .line 61
    invoke-virtual {p0}, Ldmq;->a()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    invoke-virtual {p0, v1}, Ldnn;->N(Z)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void

    .line 69
    :cond_4
    iget-object p0, p0, Ldmz;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Ldiv;

    .line 72
    .line 73
    invoke-virtual {p0}, Ldiv;->a()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_5
    iget-object p0, p0, Ldmz;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Ldiv;

    .line 80
    .line 81
    invoke-virtual {p0}, Ldiv;->h()V

    .line 82
    .line 83
    .line 84
    return-void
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
