.class public final synthetic Liem;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Liem;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Liem;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p2, p0, Liem;->b:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    iget v0, p0, Liem;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Void;

    .line 12
    .line 13
    iget-object p1, p0, Liem;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lmao;

    .line 16
    .line 17
    invoke-virtual {p1}, Lmao;->run()V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Liem;->b:Ljava/lang/Object;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    check-cast p1, Ljava/lang/Exception;

    .line 24
    .line 25
    instance-of v0, p1, Lhuu;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, Lhuu;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-static {}, Lhuu;->a()Lkob;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object p1, v0, Lkob;->b:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v1, Lhut;->c:Lhut;

    .line 40
    .line 41
    iput-object v1, v0, Lkob;->d:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {v0}, Lkob;->a()Lhuu;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    iget-object v1, p0, Liem;->b:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object p0, p0, Liem;->a:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-interface {v1, v0}, Liep;->b(Lhuu;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Liek;

    .line 56
    .line 57
    invoke-direct {v1, p1}, Liek;-><init>(Ljava/lang/Exception;)V

    .line 58
    .line 59
    .line 60
    check-cast p0, Lieq;

    .line 61
    .line 62
    iget-object p0, p0, Lieq;->f:Ljava/util/concurrent/Executor;

    .line 63
    .line 64
    invoke-static {v0, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_2
    check-cast p1, Lkzi;

    .line 70
    .line 71
    invoke-virtual {p1}, Lkzi;->e()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p0, Liem;->b:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object p0, p0, Liem;->a:Ljava/lang/Object;

    .line 80
    .line 81
    sget v2, Liey;->a:I

    .line 82
    .line 83
    invoke-virtual {p1}, Lkzi;->b()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lman;

    .line 88
    .line 89
    invoke-interface {p1, v1}, Lman;->cancel(Z)Z

    .line 90
    .line 91
    .line 92
    check-cast p0, Lieq;

    .line 93
    .line 94
    check-cast v0, Landroid/net/Uri;

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Lieq;->c(Landroid/net/Uri;)Lman;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    const-string p0, "%s: stopDownloading on non-existent download"

    .line 102
    .line 103
    const-string p1, "MddFileDownloader"

    .line 104
    .line 105
    invoke-static {p0, p1}, Liey;->h(Ljava/lang/String;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lmai;->a:Lman;

    .line 109
    .line 110
    :goto_1
    return-object p0

    .line 111
    :cond_4
    check-cast p1, Ljava/lang/Void;

    .line 112
    .line 113
    iget-object p1, p0, Liem;->b:Ljava/lang/Object;

    .line 114
    .line 115
    iget-object p0, p0, Liem;->a:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, Landroid/net/Uri;

    .line 118
    .line 119
    invoke-interface {p0, p1}, Liep;->a(Landroid/net/Uri;)Lman;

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
