.class final Lbkk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lneh;


# instance fields
.field private final a:I

.field private final synthetic b:I

.field private final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p3, p0, Lbkk;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbkk;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iput p2, p0, Lbkk;->a:I

    .line 9
    .line 10
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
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
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lbkk;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lbkk;->a:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lbkk;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lbkc;

    .line 12
    .line 13
    iget-object v0, v0, Lbkc;->gP:Lneh;

    .line 14
    .line 15
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Leis;

    .line 20
    .line 21
    iget-object p0, p0, Lbkk;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lbkc;

    .line 24
    .line 25
    iget-object p0, p0, Lbkc;->gR:Lneh;

    .line 26
    .line 27
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Leis;

    .line 32
    .line 33
    invoke-static {v0, p0}, Llhz;->J(Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p0, p0, Lbkk;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lbkc;

    .line 41
    .line 42
    iget-object p0, p0, Lbkc;->fB:Lneh;

    .line 43
    .line 44
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lfqf;

    .line 49
    .line 50
    const-string v0, "predictionServiceConnector"

    .line 51
    .line 52
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Logl;->V(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Llmy;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object p0, v0

    .line 64
    :goto_0
    return-object p0

    .line 65
    :cond_1
    iget v0, p0, Lbkk;->a:I

    .line 66
    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    iget-object p0, p0, Lbkk;->c:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {}, Ldxl;->b()Ljava/util/concurrent/ScheduledExecutorService;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, Lcyy;

    .line 76
    .line 77
    check-cast p0, Lbkd;

    .line 78
    .line 79
    iget-object p0, p0, Lbkd;->a:Labs;

    .line 80
    .line 81
    invoke-direct {v1, p0, v0}, Lcyy;-><init>(Labs;Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    sget-object p0, Ldwy;->a:Llph;

    .line 86
    .line 87
    sget-object p0, Ldvg;->a:Lmar;

    .line 88
    .line 89
    invoke-static {p0}, Logl;->V(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    new-instance v1, Lcyq;

    .line 93
    .line 94
    invoke-direct {v1, p0}, Lcyq;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 95
    .line 96
    .line 97
    :goto_1
    return-object v1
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
