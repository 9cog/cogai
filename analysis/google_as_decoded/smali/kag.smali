.class public final synthetic Lkag;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Lkal;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lkal;I)V
    .locals 0

    .line 1
    iput p2, p0, Lkag;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lkag;->a:Lkal;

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
.method public final a()Lman;
    .locals 3

    .line 1
    iget v0, p0, Lkag;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lkae;

    .line 6
    .line 7
    iget-object p0, p0, Lkag;->a:Lkal;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-direct {v0, p0, v1}, Lkae;-><init>(Lkal;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lkwy;->c(Llzc;)Llzc;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lkal;->a:Lman;

    .line 18
    .line 19
    iget-object p0, p0, Lkal;->b:Ljava/util/concurrent/Executor;

    .line 20
    .line 21
    invoke-static {v1, v0, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lmgb;->J(Lman;)Lman;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    iget-object p0, p0, Lkag;->a:Lkal;

    .line 31
    .line 32
    iget-object v0, p0, Lkal;->a:Lman;

    .line 33
    .line 34
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/net/Uri;

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {p0, v0}, Lkal;->b(Landroid/net/Uri;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception v0

    .line 50
    new-instance v1, Lkak;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lkak;-><init>(Lkal;)V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lkal;->c:Lkzi;

    .line 56
    .line 57
    invoke-virtual {v2}, Lkzi;->e()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    instance-of v2, v0, Ljxr;

    .line 69
    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    instance-of v2, v2, Ljxr;

    .line 77
    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    iget-object v2, p0, Lkal;->c:Lkzi;

    .line 82
    .line 83
    invoke-virtual {v2}, Lkzi;->b()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lbdy;

    .line 88
    .line 89
    invoke-virtual {v2, v0, v1}, Lbdy;->y(Ljava/io/IOException;Ljzd;)Lman;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lkae;

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    invoke-direct {v1, p0, v2}, Lkae;-><init>(Lkal;I)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, Lkwy;->c(Llzc;)Llzc;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iget-object p0, p0, Lkal;->b:Ljava/util/concurrent/Executor;

    .line 104
    .line 105
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    :goto_0
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    :goto_1
    return-object p0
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
