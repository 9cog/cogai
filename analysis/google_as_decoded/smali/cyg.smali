.class final Lcyg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcuh;


# instance fields
.field public volatile a:Z

.field final synthetic b:Lcyh;


# direct methods
.method public constructor <init>(Lcyh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcyg;->b:Lcyh;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcyg;->a:Z

    .line 8
    .line 9
    return-void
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
.end method


# virtual methods
.method public final a(Lchu;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcyg;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcyg;->b:Lcyh;

    .line 6
    .line 7
    iget-object v0, v0, Lcyh;->b:Ldhw;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ldhw;->c(Lchu;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcyg;->b:Lcyh;

    .line 13
    .line 14
    iget-boolean v0, p0, Lcyh;->e:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lchu;->j()Lchq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lchq;->a:Lchq;

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    check-cast p1, Lchp;

    .line 27
    .line 28
    iget-object p0, p0, Lcyh;->f:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcdj;

    .line 45
    .line 46
    iget-boolean v1, p1, Lchp;->c:Z

    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Lcdj;->b()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-interface {v0}, Lcdj;->a()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-void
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
.end method

.method public final b(Lcug;)V
    .locals 8

    .line 1
    sget-object v0, Lcyh;->a:Llph;

    .line 2
    .line 3
    iget v0, p1, Lcug;->a:I

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcyh;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v4, "onError"

    .line 19
    .line 20
    const/16 v5, 0x1b9

    .line 21
    .line 22
    const-string v2, "SessionManagerImpl::SessionCaptionsListener: Error in captions pipeline, shutting down"

    .line 23
    .line 24
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$SessionCaptionsListener"

    .line 25
    .line 26
    const-string v6, "SessionManagerImpl.java"

    .line 27
    .line 28
    move-object v7, p1

    .line 29
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcyg;->b:Lcyh;

    .line 33
    .line 34
    iget p1, p1, Lcug;->a:I

    .line 35
    .line 36
    iput p1, p0, Lcyh;->k:I

    .line 37
    .line 38
    iget-object p0, p0, Lcyh;->l:Lpac;

    .line 39
    .line 40
    if-eqz p0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0}, Lpac;->z()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_0
    sget-object v0, Lcyh;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v4, "onError"

    .line 53
    .line 54
    const/16 v5, 0x1b3

    .line 55
    .line 56
    const-string v2, "SessionManagerImpl::SessionCaptionsListener: Error in emotion recognition"

    .line 57
    .line 58
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$SessionCaptionsListener"

    .line 59
    .line 60
    const-string v6, "SessionManagerImpl.java"

    .line 61
    .line 62
    move-object v7, p1

    .line 63
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lcyg;->b:Lcyh;

    .line 67
    .line 68
    iget p1, p1, Lcug;->a:I

    .line 69
    .line 70
    iput p1, p0, Lcyh;->k:I

    .line 71
    .line 72
    :cond_0
    return-void

    .line 73
    :cond_1
    const/4 p0, 0x0

    .line 74
    throw p0

    .line 75
    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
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

.method public final synthetic c(Lcui;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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
.end method
