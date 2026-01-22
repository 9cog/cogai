.class public final synthetic Lapl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lqq;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;Lofi;I)V
    .locals 0

    .line 1
    iput p3, p0, Lapl;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapl;->c:Ljava/lang/Object;

    const-string p1, "loadStatusFuture"

    iput-object p1, p0, Lapl;->a:Ljava/lang/Object;

    iput-object p2, p0, Lapl;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loeo;Loki;Lofx;I)V
    .locals 0

    .line 2
    iput p4, p0, Lapl;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapl;->a:Ljava/lang/Object;

    iput-object p2, p0, Lapl;->b:Ljava/lang/Object;

    iput-object p3, p0, Lapl;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lqo;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lapl;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lapn;

    .line 13
    .line 14
    invoke-direct {v2, v0, v1}, Lapn;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lapf;->a:Lapf;

    .line 18
    .line 19
    invoke-virtual {p1, v2, v1}, Lqo;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lapl;->b:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v2, Lapm;

    .line 25
    .line 26
    invoke-direct {v2, v0, p1, v1}, Lapm;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lqo;Lofi;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lapl;->c:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-interface {p1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lapl;->a:Ljava/lang/Object;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_0
    iget-object v0, p0, Lapl;->a:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v3, Lolm;->c:Loll;

    .line 40
    .line 41
    invoke-interface {v0, v3}, Loeo;->get(Loem;)Loel;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Lolm;

    .line 46
    .line 47
    new-instance v4, Lapn;

    .line 48
    .line 49
    invoke-direct {v4, v3, v2}, Lapn;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    sget-object v2, Lapf;->a:Lapf;

    .line 53
    .line 54
    invoke-virtual {p1, v4, v2}, Lqo;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v2, Lapo;

    .line 62
    .line 63
    iget-object v3, p0, Lapl;->c:Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    invoke-direct {v2, v3, p1, v4}, Lapo;-><init>(Lofx;Lqo;Loei;)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lapl;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Loki;

    .line 72
    .line 73
    invoke-static {v0, v4, p0, v2, v1}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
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
