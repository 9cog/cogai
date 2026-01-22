.class final Lcde;
.super Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;
.source "PG"


# instance fields
.field final synthetic a:Lcdi;


# direct methods
.method public constructor <init>(Lcdi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcde;->a:Lcdi;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final onEnabledChanged(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcde;->a:Lcdi;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcdi;->f()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcde;->a:Lcdi;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcdi;->h()V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object v0, p0, Lcde;->a:Lcdi;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcdi;->d()Lman;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcdd;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcdd;-><init>(Lcde;Z)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Llzj;->a:Llzj;

    .line 26
    .line 27
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 28
    .line 29
    .line 30
    return-void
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
.end method

.method public final onSystemAudioCaptioningChanged(Z)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcde;->a:Lcdi;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcdi;->g()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcde;->a:Lcdi;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcdi;->f()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lcde;->a:Lcdi;

    .line 15
    .line 16
    iget-object v0, p1, Lcdi;->b:Landroid/view/accessibility/CaptioningManager;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/accessibility/CaptioningManager;->isSystemAudioCaptioningEnabled()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p1, Lcdi;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcdi;->a:Llph;

    .line 34
    .line 35
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Llpe;

    .line 40
    .line 41
    const-string v1, "unregisterLocaleChangeListenerIfNeeded"

    .line 42
    .line 43
    const/16 v2, 0xc2

    .line 44
    .line 45
    const-string v3, "com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl"

    .line 46
    .line 47
    const-string v4, "ActivationManagerImpl.java"

    .line 48
    .line 49
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Llpe;

    .line 54
    .line 55
    const-string v1, "unregisterLocaleChangeListenerIfNeeded()"

    .line 56
    .line 57
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p1, Lcdi;->j:Lefv;

    .line 61
    .line 62
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p1, Lcdi;->f:Lefw;

    .line 66
    .line 67
    iget-object p1, p1, Lcdi;->j:Lefv;

    .line 68
    .line 69
    invoke-interface {v0, p1}, Lefw;->d(Lefv;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    iget-object p1, p0, Lcde;->a:Lcdi;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcdi;->h()V

    .line 75
    .line 76
    .line 77
    iget-object p0, p0, Lcde;->a:Lcdi;

    .line 78
    .line 79
    new-instance p1, Lcda;

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-direct {p1, p0, v0}, Lcda;-><init>(Lcdi;I)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 86
    .line 87
    .line 88
    return-void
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
